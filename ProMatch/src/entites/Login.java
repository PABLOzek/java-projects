package entites;

import entites.enums.Type;

public class Login {
	
	private String email;
	private String password;
	private Type type;
	
	public Login(String email, String password, Type type) {
		this.email = email;
		this.password = password;
		this.type = type;
	}
	
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

	public Type getType() {
		return type;
	}

	public void setType(Type type) {
		this.type = type;
	}

	
}
