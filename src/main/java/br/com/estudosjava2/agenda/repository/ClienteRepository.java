package br.com.estudosjava2.agenda.repository;

import br.com.estudosjava2.agenda.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
	boolean existsByEmail(String email);
}
