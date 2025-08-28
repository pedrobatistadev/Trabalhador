package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import entities.ContratoHora;
import entities.Departamento;
import entities.Trabalhador;
import entities.enums.NivelTrabalho;

public class Program {

	public static void main(String[] args) throws ParseException {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1 = new SimpleDateFormat("MM/yyyy");

		
		System.out.print("Entre com o nome do departamento: ");
		String nomeDepartamento = sc.next();
		
		Departamento departamento = new Departamento(nomeDepartamento);
		
		System.out.println("Entre com os dados do trabalhador: ");
		System.out.print("Nome: ");
		sc.nextLine();
		String nome = sc.nextLine();
		System.out.print("Nível: ");
		NivelTrabalho nivel = NivelTrabalho.valueOf(sc.next());
		System.out.print("Salário base: ");
		Double salarioBase = sc.nextDouble();
		
		Trabalhador trabalhador = new Trabalhador(nome,nivel,salarioBase,departamento);
		
		System.out.print("Quantos contratos para este trabalhador: ");
		int quantContrato = sc.nextInt();
		
		for (int i = 0; i < quantContrato; i++) {
			System.out.println("Entre com os dados do contrato #" + (i+1) + ":");
			System.out.print("Data (DD/MM/YYYY): ");
			String date = sc.next();
			Date data = sdf.parse(date);
			System.out.print("Valor por hora: ");
			Double valorHora = sc.nextDouble();
			System.out.print("Duração (horas): ");
			Integer duracao = sc.nextInt();
			
			ContratoHora contrato = new ContratoHora(data,valorHora,duracao);
			trabalhador.addContrato(contrato);
			
			System.out.println();
		}
		
		System.out.print("Entre com um mês e ano para calcular a receita (MM/YYYY): ");
		String month_year = sc.next();
		Date mesAno = sdf1.parse(month_year);
		Calendar cal = Calendar.getInstance();
		cal.setTime(mesAno);
		int ano = cal.get(Calendar.YEAR);
		int mes = cal.get(Calendar.MONTH);
		System.out.println(trabalhador);
		System.out.println("Receita para " + sdf1.format(mesAno) + ": " + String.format("%.2f", trabalhador.receita(ano, mes)));
		
		
		
		sc.close();
	}

}
