package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.AluguelCarro;
import entities.Pessoa;

public class Main {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		List<AluguelCarro> list = new ArrayList<AluguelCarro>();
		
		Pessoa pessoa;
		AluguelCarro ac;
		
		System.out.println("Qual seu nome?");
		System.out.print("-> ");
		String name = sc.nextLine();
		System.out.print("Digite seu número: ");		
		int number = (int) sc.nextLong();
		System.out.print("Digite seu CPF: ");
		int cpf = (int) sc.nextLong();
		pessoa = new Pessoa(name, cpf, number);
		
		char r;
		do {
			System.out.println("Qual a marca do veículo?");
			System.out.print("-> ");
			String marca = sc.next();
			System.out.println("Qual o nome do veículo?");
			System.out.print("-> ");
			String nameCar = sc.next();
			System.out.print("Data do Aluguel: ");
			LocalDate dateFirst = LocalDate.parse(sc.next(), fmt);
			System.out.print("Data de Devolução: ");
			LocalDate dateFinal = LocalDate.parse(sc.next(), fmt);
			ac = new AluguelCarro(pessoa, nameCar, marca, dateFirst, dateFinal);
			list.add(ac);
			
			System.out.println("Você deseja alugar outro veículo?");
			System.out.println("Digite 's' para sim e 'n' para não.");
			System.out.print("-> ");
			r = sc.next().charAt(0);
		} while(r == 's');
		
		
		for(AluguelCarro a : list) {
			System.out.println(a);
		}
		
		
		sc.close();
	}

}
