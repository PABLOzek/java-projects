package main;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

import entites.Join;
import entites.Login;
import entites.enums.Type;

public class Main {

	String version = "0.0.1";
	
	//Código do projeto integrativo ProMatch
	//Desenvolvido por Pablo Pereira Freitas
	//Acadêmico do curso de Engenharia de Software da Universidade Evangélica de Goiás (Unievangelica)
	
	public static void main(String[] args) {
		
		//Variaveis
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		Random random = new Random();
        int id = 10000000 + random.nextInt(90000000); 
		String email, name, password, profession; //para join
		String l_email, l_password; //para login
		Type type;
		
		//data e hora local
		LocalDateTime dt = LocalDateTime.now();
		DateTimeFormatter dateTime = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		DateTimeFormatter date = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		//System.out.println(dt.format(time));
		
		//arrays para armazenamento
		Join join;
		Login login;
		List<Join> listJoin = new ArrayList<Join>();
		List<Login> listLogin = new ArrayList<Login>();
		
		System.out.println("ProMatch - 0.0.1");
		System.out.println("Inovação em contratação e prestação de serviços!");
		System.out.println(" ");
		System.out.println("Seja bem-vindo(a)!");
		System.out.println("Para utilizar todo sistema, por favor, se cadastre para aprimorarmos sua experiência.");
		System.out.println();
		System.out.println("Para se cadastrar como usuário, digite 'u'.");
		System.out.println("Para se cadastrar como prestador de serviços, digite 'p'.");
		System.out.print("-> ");
		
		char resposta = sc.next().charAt(0);
		while(resposta != 'u' && resposta != 'p') {
			System.out.println("Digite 'u' ou 'p'.");
			resposta = sc.next().charAt(0);
		}
		
		if(resposta == 'u') {
			
			type = Type.USER;
			System.out.println("ProMatch - Cadastro(" + dt.format(date) + ")");
			System.out.println("Muito bem! Vamos realizar seu cadastro como usuário.");
			System.out.println("Você poderá usufruir de inúmeros tipos de serviços, podendo escolher através de seu preço e feedback.");
			System.out.println();
			System.out.print("Digite seu e-mail: ");
			sc.nextLine();
			email = sc.nextLine();
			while(!email.contains("@") || (!email.contains("gmail.") && !email.contains("hotmail.")) || !email.contains("com")) {
				System.out.println("E-mail com formato incorreto. Digite novamente.");
				System.out.print("-> ");
				email = sc.nextLine();
			}
			System.out.print("Digite seu nome completo: ");
			name = sc.nextLine();
			System.out.println("A senha deve conter 8 caracteres.");
			System.out.print("Digite um senha: ");
			password = sc.next();
			while(password.length() < 8) {
				System.out.println("A senha possui menos de 8 caracteres! Tente novamente.");
				System.out.print("-> ");
				password = sc.next();
			}
			
			join = new Join(email, name, password, type, id);
			listJoin.add(join);
			System.out.println();
			System.out.println("ProMatch - Cadastro(" + dt.format(date) + ")");
			System.out.println("Seu cadastro foi realizado com sucesso!");
			System.err.println();
			System.out.println("ID: " + id);
			System.err.println("E-mail: " + email);
			System.out.println("Nome: " + name);
			System.out.println("Senha: " + password);
			System.out.println();
			System.out.println("Data do Cadastro: " + dt.format(dateTime));
			System.out.println();
			
			//login
			System.out.println("Agora que o cadastro foi realizado, por favor, realize seu login.");
			System.out.println("ProMatch - Login(" + dt.format(date) + ")");
			System.out.println();
			sc.nextLine();
			System.out.print("Digite seu e-mail: ");
			l_email = sc.next();
			while(!l_email.equals(email)) {
				System.out.println("E-mail incorreto. Tente novamente!");
				System.out.print("->");
				l_email = sc.next();
			}
			System.out.print("Digite sua senha: ");
			l_password = sc.next();
			int cont = 0;
			while(!l_password.contains(password)  && cont < 3) {
				if(cont == 3) {
					System.out.println("Número de tentativas acabou. Tente novamente mais tarde.");
					break;
				}
				int tent = 3-cont;
				System.out.println("Senha incorreta. Você tem mais " + tent + " chance(s).");
				System.out.print("-> ");
				cont++;
				l_password = sc.next();
			}
			login = new Login(l_email, l_password, type);
			listLogin.add(login);
			System.out.println();
			System.out.println("ProMatch - Login(" + dt.format(date) + ")");
			System.out.println("Login realizado.");
			System.out.println();
			
		} else if(resposta == 'p') {
			
			type = Type.PROVIDER;
			System.out.println("ProMatch - Cadastro(" + dt.format(date) + ")");
			System.out.println("Muito bem! Vamos realizar seu cadastro como prestador de serviços.");
			System.out.println("Você poderá disponibilizar seus serviços, ganhando visibilidade, aumento de renda e praticidade em contratação do mesmo.");
			System.out.println();
			System.out.print("Digite seu e-mail: ");
			sc.nextLine();
			email = sc.nextLine();
			while(!email.contains("@") || (!email.contains("gmail.") && !email.contains("hotmail.")) || !email.contains("com")) {
				System.out.println("E-mail com formato incorreto. Digite novamente.");
				System.out.print("-> ");
				email = sc.nextLine();
			}
			System.out.print("Digite seu nome completo: ");
			name = sc.nextLine();
			System.out.print("Digite sua profissão: ");
			profession = sc.nextLine();
			System.out.println("A senha deve conter 8 caracteres.");
			System.out.print("Digite um senha: ");
			password = sc.next();
			while(password.length() < 8) {
				System.out.println("A senha possui menos de 8 caracteres! Tente novamente.");
				System.out.print("-> ");
				password = sc.next();
			}
			
			join = new Join(email, name, password, type, profession, id);
			listJoin.add(join);
			System.out.println();
			System.out.println("ProMatch - Cadastro(" + dt.format(date) + ")");
			System.out.println("Seu cadastro foi realizado com sucesso!");
			System.err.println();
			System.out.println("ID: " + id);
			System.err.println("E-mail: " + email);
			System.out.println("Nome: " + name);
			System.out.println("Profissão: " + profession);
			System.out.println("Senha: " + password);
			System.out.println();
			System.out.println("Data do Cadastro: " + dt.format(dateTime));
			System.out.println();
			
			//login
			System.out.println("Agora que o cadastro foi realizado, por favor, realize seu login.");
			System.out.println("ProMatch - Login(" + dt.format(date) + ")");
			System.out.println();
			sc.nextLine();
			System.out.print("Digite seu e-mail: ");
			l_email = sc.next();
			while(!l_email.equals(email)) {
				System.out.println("E-mail incorreto. Tente novamente!");
				System.out.print("->");
				l_email = sc.next();
			}
			System.out.print("Digite sua senha: ");
			l_password = sc.next();
			int cont = 0;
			while(!l_password.contains(password)  && cont < 3) {
				if(cont == 3) {
					System.out.println("Número de tentativas acabou. Tente novamente mais tarde.");
					break;
				}
				int tent = 3-cont;
				System.out.println("Senha incorreta. Você tem mais " + tent + " chance(s).");
				System.out.print("-> ");
				cont++;
				l_password = sc.next();
			}
			login = new Login(l_email, l_password, type);
			listLogin.add(login);
			System.out.println();
			System.out.println("ProMatch - Login(" + dt.format(date) + ")");
			System.out.println("Login realizado.");
			System.out.println();
		}
		
		System.out.println("Você deseja ver a lista de usuários/prestadores registrados?");
		System.out.println("Digite 's' para sim e qualquer outra tecla para não.");
		System.out.print("-> ");
		resposta = sc.next().charAt(0);
		if(resposta == 's') {	
			System.out.println("ProMatch - Usuários");
			System.out.println();
			for(Join xjoin : listJoin) {
				System.out.println(xjoin);
			}
		}
		
		System.out.println("Encerrando...");
		
		sc.close();
	}

}
