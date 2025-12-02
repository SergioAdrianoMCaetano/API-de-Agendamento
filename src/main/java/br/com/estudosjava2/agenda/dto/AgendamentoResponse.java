package br.com.estudosjava2.agenda.dto;

import java.time.LocalDateTime;

public class AgendamentoResponse {
	private Long id;
	private LocalDateTime dataHora;
	private String descricao;
	private Long clienteId;
	private String clienteNome;
	
	public AgendamentoResponse(Long id, LocalDateTime dataHora, String descricao, Long clienteId, String clienteNome) {
		this.id = id;
		this.dataHora = dataHora;
		this.descricao = descricao;
		this.clienteId = clienteId;
		this.clienteNome = clienteNome;
	}
	
	public Long getId() {
		return id;
	}
	
	public LocalDateTime getDataHora() {
		return dataHora;
	}
	
	public String getDescricao() {
		return descricao;
	}
	
	public Long getClienteId() {
		return clienteId;
	}
	
	public String getClienteNome() {
		return clienteNome;
	}

}
