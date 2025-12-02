package br.com.estudosjava2.agenda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity
@Table(name = "agendamento",
		uniqueConstraints = {
				@UniqueConstraint(name = "uk_agendamento_cliente_datahora",
						columnNames = {"cliente_id", "data_hora"})
		},
		indexes = {
				@Index(name = "idx_agendamento_cliente", columnList = "cliente_id"),
				@Index(name = "idx_agendamento_datahora", columnList = "data_hora")
		}
)
public class Agendamento {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotNull
	@Column(name = "data_hora", nullable = false)
	private LocalDateTime dataHora;
	
	@Size(max = 255)
	private String descricao;
	
	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "cliente_id", nullable = false,
			foreignKey = @ForeignKey(name = "fk_agendamento_cliente"))
	private Cliente cliente;
	
	public Agendamento() {}
	
	public Agendamento(LocalDateTime dataHora, String descricao, Cliente cliente) {
		this.dataHora = dataHora;
		this.descricao = descricao;
		this.cliente = cliente;
	}
	
	
	//GETTERS e SETTERS
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public LocalDateTime getDataHora() {
		return dataHora;
	}
	
	public void setDataHora(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}
	
	public String getDescricao() {
		return descricao;
	}
	
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	public Cliente getCliente() {
		return cliente;
	}
	
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
}
