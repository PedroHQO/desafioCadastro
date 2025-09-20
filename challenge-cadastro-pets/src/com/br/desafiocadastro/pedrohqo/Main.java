package com.br.desafiocadastro.pedrohqo;

import java.io.IOException;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) throws IOException {
		Scanner menuTeclado = new Scanner(System.in);
		Menu menu = new Menu(menuTeclado);
		menu.exibirMenuPrincipal();
	}

}
