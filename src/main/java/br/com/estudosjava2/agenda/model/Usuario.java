package br.com.estudosjava2.agenda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "usuario", uniqueConstraints = { @UniqueConstraint(name = "uk_usuario_username", columnNames = "username") 
})
public class Usuario {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank
	@Column(nullable = false, unique = true, length = 80)
	private String username;
	
	@NotBlank
	@Column(nullable = false)
	private String password; // EM PRODUÇÃO, ARMAZENAR hash (BCrypt)
	
	@NotBlank
	@Column(nullable = false)
	private String role; //EX: ROLE_ADMIN, ROLE_USER
	
	public Usuario() {}
	
	public Usuario(String username, String password, String role) {
		this.username = username;
		this.password = password;
		this.role = role;
	}
	
	//GETTERS E SETTERS
	public Long getId() { 
		return id; 
		}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getUsername() {
		return username;
	}
	
	public void setUsername(String username){
		this.username = username;
	}
	
	public String getPassword() {
		return password;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	public String getRole() {
		return role;
	}
	
	public void setRole(String role) {
		this.role = role;
	}	
}
