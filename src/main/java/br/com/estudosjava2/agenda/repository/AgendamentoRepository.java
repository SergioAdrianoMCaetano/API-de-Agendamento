package br.com.estudosjava2.agenda.repository;

import br.com.estudosjava2.agenda.model.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
	boolean existsByCliente_IdAndDataHora(Long clienteId, LocalDateTime dataHora);
	List<Agendamento> findByCliente_Id(Long clienteId);
}
