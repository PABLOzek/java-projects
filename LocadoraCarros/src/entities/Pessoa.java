package entities;

public class Pessoa {
	
	private String name;
	private Integer cpf;
	private Integer number;
	
	public Pessoa() {
		
	}

	public Pessoa(String name, Integer cpf, Integer number) {
		super();
		this.name = name;
		this.cpf = cpf;
		this.number = number;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getCpf() {
		return cpf;
	}

	public void setCpf(Integer cpf) {
		this.cpf = cpf;
	}

	public Integer getNumber() {
		return number;
	}

	public void setNumber(Integer number) {
		this.number = number;
	}

}
