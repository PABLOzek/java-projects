package entities;

import java.time.LocalDate;

public class AluguelCarro extends Pessoa{

	private Pessoa pessoa;
	private String nameCar;
	private String marca;
	private LocalDate dateFirst;
	private LocalDate dateFinal;
	
	public AluguelCarro() {
		
	}

	public AluguelCarro(Pessoa pessoa, String nameCar, String marca, LocalDate dateFirst, LocalDate dateFinal) {
		this.pessoa = pessoa;
		this.nameCar = nameCar;
		this.marca = marca;
		this.dateFirst = dateFirst;
		this.dateFinal = dateFinal;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public String getNameCar() {
		return nameCar;
	}

	public void setNameCar(String nameCar) {
		this.nameCar = nameCar;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public LocalDate getDateFirst() {
		return dateFirst;
	}

	public void setDateFirst(LocalDate dateFirst) {
		this.dateFirst = dateFirst;
	}

	public LocalDate getDateFinal() {
		return dateFinal;
	}

	public void setDateFinal(LocalDate dateFinal) {
		this.dateFinal = dateFinal;
	}

	@Override
	public String toString() {
		return "Marca: " + marca + " | Nome do Carro: " + nameCar + "\nData do Aluguel: " + dateFirst + " | Data de Entrega: " + dateFinal;
	}
	
}
