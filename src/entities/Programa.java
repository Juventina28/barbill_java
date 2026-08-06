package entities;

import java.util.Scanner;

public class Programa {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.printf("Sexo: ");
		char genero=sc.next().charAt(0);
		
		System.out.printf("Quantidade de cervejas: ");
		int cerveja = sc.nextInt();
		
		System.out.printf("Quantidade de refrigerantes: ");
		int refrigerante=sc.nextInt();
		
		System.out.printf("Quantidade de espetinhos: ");
		int espetinhos=sc.nextInt();
		
		Bill bill= new Bill(genero, cerveja, espetinhos, refrigerante);
		System.out.println("\n RELATÓRIO:");
		System.out.println("Consumo = R$ "+bill.feeding());
		System.out.println("Couvert = R$ "+bill.cover());
		
		System.out.println("Ingresso = R$ "+bill.ticket(genero));
		System.out.println("Valor a pagar = R$ "+bill.total());
		sc.close();
	}
}
