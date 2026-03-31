package application;

import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Entre os dados do contrato:");
		System.out.print("Numero: ");
		System.out.println("Data (dd/MM/yyyy): ");
		System.out.print("Valor do contrato: ");
		System.out.print("Entre com o numero de parcelas: ");
		
		sc.close();
	}

}
