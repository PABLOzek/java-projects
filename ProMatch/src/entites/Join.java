package entites;

import entites.enums.Type;

public class Join {
	
	private String email;
	private String name;
	private String password;
	private String profession;
	private Type type;
	private Integer id;
	
	public Join(String email, String name, String password, Type type, Integer id) {
		this.email = email;
		this.name = name;
		this.password = password;
		this.type = type;
		this.id = id;
	}
	
	public Join(String email, String name, String password, Type type, String profession, Integer id) {
		this.email = email;
		this.name = name;
		this.password = password;
		this.type = type;
		this.profession = profession;
		this.id = id;
	}
	
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	public String getProfession() {
		return profession;
	}

	public void setProfession(String profession) {
		this.profession = profession;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Type getType() {
		return type;
	}

	public void setType(Type type) {
		this.type = type;
	}

	@Override
	public String toString() {
		if(type == Type.USER) {
			return  "ID: " + id + ", E-mail: " + email + ", Nome: " + name + ", Tipo: " + type + ";";
		}
		return  "ID: " + id + ", E-mail: " + email + ", Nome: " + name + ", Tipo: " + type + ", Profissão: " + profession + ";";
	}
	
	
}
