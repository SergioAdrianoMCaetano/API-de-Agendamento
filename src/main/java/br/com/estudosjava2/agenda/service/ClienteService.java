package br.com.estudosjava2.agenda.service;

import br.com.estudosjava2.agenda.dto.ClienteRequest;
import br.com.estudosjava2.agenda.dto.ClienteResponse;
import br.com.estudosjava2.agenda.exception.BusinessException;
import br.com.estudosjava2.agenda.exception.NotFoundException;
import br.com.estudosjava2.agenda.model.Cliente;
import br.com.estudosjava2.agenda.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClienteService {
	
	private final ClienteRepository repo;
	
	public ClienteService(ClienteRepository repo) {
		this.repo = repo;
	}
	
	@Transactional
	public ClienteResponse criar(ClienteRequest request) {
		validarEmail(request.getEmail());
		if (repo.existsByEmail(request.getEmail())) {
			throw new BusinessException("E-mail já cadastrado.");
		}
		
		Cliente c = new Cliente(request.getNome(), request.getTelefone(), request.getEmail());
		Cliente salvo = repo.save(c);
		return toResponse(salvo);
	}
	
	@Transactional(readOnly = true)
	public List<ClienteResponse> listar() {
		return repo.findAll().stream().map(this::toResponse).toList();
	}
	
	@Transactional(readOnly = true)
	public ClienteResponse buscar(Long id) {
		Cliente c = repo.findById(id).orElseThrow(() -> new NotFoundException("Cliente id" + id + " não encontrado"));
		return toResponse(c);
	}
	
	private void validarEmail(String email) {
		if (email == null || !email.contains("@")) {
			throw new BusinessException("E-mail inválido: deve conter '@'");
		}
	}
	
	private ClienteResponse toResponse(Cliente c) {
		return new ClienteResponse(c.getId(), c.getNome(), c.getTelefone(), c.getEmail());
	}
}
