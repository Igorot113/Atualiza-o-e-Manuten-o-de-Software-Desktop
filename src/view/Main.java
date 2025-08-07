package view;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		boolean prox = true;
		double valor = 0;
		System.out.println("Software de Conversor de Temperatura");
		System.out.println("Celsius para Fahrenheit(1)");
		System.out.println("Celsius para Kelvin(2)");
		System.out.println("Kelvin para Fahrenheit(3)");
		System.out.print("Escolha uma opção: ");
		int opcao = leia.nextInt();
		while (prox) {
			switch (opcao) {
			case 1:
				System.out.print("Digite a temperatura em Celsius: ");
				double celsius1 = leia.nextInt();
				valor = (celsius1 * 9 / 5) + 32;
			case 2:
				System.out.print("Digite a temperatura em Celsius: ");
				double celsius2 = leia.nextInt();
				valor = celsius2 + 273.15;
				continue;
			case 3:
				System.out.print("Digite a temperatura Kelvin: ");
				double kelvin = leia.nextInt();
				valor = (kelvin - 273.15) * 9 / 5 + 32;
				break;
			}
		}
		if (opcao == 4) {
			System.out.printf("Celsius para Fahrenheit = " + String.format("%.2f", valor) + " °F");
		} else if (opcao == 5) {
			System.out.printf("Celsius para Kelvin = " + String.format("%.2f", valor) + " °K");
		} else if (opcao == 6) {
			System.out.printf("Kelvin para Fahrenheit = " + String.format("%.2f", valor) + " °F");
		}else {
			System.err.println("Erro!");
		}
		leia.close();
	}
}