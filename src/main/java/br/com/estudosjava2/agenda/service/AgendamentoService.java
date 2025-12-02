package br.com.estudosjava2.agenda.service;

import br.com.estudosjava2.agenda.dto.AgendamentoRequest;
import br.com.estudosjava2.agenda.dto.AgendamentoResponse;
import br.com.estudosjava2.agenda.exception.BusinessException;
import br.com.estudosjava2.agenda.exception.NotFoundException;
import br.com.estudosjava2.agenda.model.Agendamento;
import br.com.estudosjava2.agenda.model.Cliente;
import br.com.estudosjava2.agenda.repository.AgendamentoRepository;
import br.com.estudosjava2.agenda.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AgendamentoService {
    
    private final AgendamentoRepository agRepo;
    private final ClienteRepository cliRepo;
    
    public AgendamentoService(AgendamentoRepository agRepo, ClienteRepository cliRepo) {
        this.agRepo = agRepo;
        this.cliRepo = cliRepo;
    }
    
    @Transactional
    public AgendamentoResponse criar(AgendamentoRequest request) {
        Cliente cliente = cliRepo.findById(request.getClienteId())
                .orElseThrow(() -> new NotFoundException("Cliente id " + request.getClienteId() + " não encontrado."));
        boolean conflito = agRepo.existsByCliente_IdAndDataHora(cliente.getId(), request.getDataHora());
        if (conflito) {
            throw new BusinessException("Já existe agendamento nesse horário para esse cliente");
        }
        
        Agendamento ag = new Agendamento(request.getDataHora(), request.getDescricao(), cliente);
        Agendamento salvo = agRepo.save(ag);
        return toResponse(salvo);
    }
    
    @Transactional(readOnly = true)
    public List<AgendamentoResponse> listarTodos() {
        return agRepo.findAll().stream().map(this::toResponse).toList();
    }

    // Corrigido: tipo de retorno agora é List<AgendamentoResponse>
    public List<AgendamentoResponse> listarPorCliente(Long clienteId) {
        return agRepo.findByCliente_Id(clienteId).stream().map(this::toResponse).toList();
    }
    
    @Transactional
    public void cancelar(Long id) {
        if (!agRepo.existsById(id)) {
            throw new NotFoundException("Agendamento id " + id + " não encontrado");
        }
        agRepo.deleteById(id);
    }
    
    private AgendamentoResponse toResponse(Agendamento ag) {
        return new AgendamentoResponse(
                ag.getId(), ag.getDataHora(), ag.getDescricao(),
                ag.getCliente().getId(), ag.getCliente().getNome()
        );
    }
}
