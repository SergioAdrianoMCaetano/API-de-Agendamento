package br.com.estudosjava2.agenda.controller;

import br.com.estudosjava2.agenda.dto.ClienteRequest;
import br.com.estudosjava2.agenda.dto.ClienteResponse;
import br.com.estudosjava2.agenda.service.ClienteService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/clientes")
public class ClienteController {
	
	private final ClienteService service;
	
	public ClienteController(ClienteService service) {
		this.service = service;
	}
	    
		@PostMapping
	    public ResponseEntity<ClienteResponse> criar(@Valid @RequestBody ClienteRequest request) {
	        return ResponseEntity.ok(service.criar(request));
	    }
		
		@GetMapping
		public ResponseEntity<List<ClienteResponse>> listar() {
			return ResponseEntity.ok(service.listar());
		}
		
		@GetMapping("/{id}")
		public ResponseEntity<ClienteResponse> buscar(@PathVariable Long id) {
			return ResponseEntity.ok(service.buscar(id));
		}
}
