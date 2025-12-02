package br.com.estudosjava2.agenda.dto;

public class AuthRequest {
	private String username;
	private String password;
	private String role;
	
	public String getUsername() {
		return username;
	}
	public String getPassword() {
		return password;
	}
	
	public void setUserName(String username) {
		this.username = username;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	public Object getRole() {
		return role;
	}
	
	public void setRole(String role) {
		this.role = role;
	}

}
