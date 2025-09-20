package com.br.desafiocadastro.pedrohqo;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Menu {
	private final String path = "/home/pedrohqo/ProjectsPersonal/desafio-Do0-a-Vaga/challenge-cadastro-pets/formulario.txt";
    private final String arquivoRespostas = "/home/pedrohqo/ProjectsPersonal/desafio-Do0-a-Vaga/challenge-cadastro-pets/petCriado.txt";
	private Scanner scan;
    private ManipuladorArquivo manipuladorArquivo;

    public Menu(Scanner scan) {
        this.scan = scan;
    }

    public void exibirMenuPrincipal() {
		int opcao = 0;
		do {
			exibirOpcoes();
			System.out.println("Escolha uma opção:");
            if(scan.hasNextInt()) {
                opcao = scan.nextInt();
                scan.nextLine();
                processarOpcao(opcao);
            }else{
                System.out.println("Número inválido. Por favor digite apenas números!");
                //scan.next();
            }

		}while(opcao != 6);

	}
	
	public void exibirOpcoes() {
		String menuInicial = """
				-------------------------------------------------------
				 1. Cadastrar um novo pet
				 2. Alterar os dados do pet cadastrado
				 3. Deletar um pet cadastrado
				 4. Listar todos os pets cadastrados
				 5. Listar pets por algum critério (idade, nome, raça)
				 6. Sair
				-------------------------------------------------------
				""";
		System.out.println(menuInicial);	
	}
	
	private void processarOpcao(int opcao) {
		try {
			switch (opcao) {
                case 1 -> cadastrarNovoPet();
                case 6 -> System.out.println("SAINDO...");
                default -> System.out.println("Opção inválida!");
            }
			
		}catch(IOException e) {
			System.out.println("Falha ao exibir menu. Erro: " + e.getMessage());
		}
	}

	private void cadastrarNovoPet() throws IOException {
        ManipuladorArquivo createFile = new ManipuladorArquivo(this.scan);
        String arquivoPerguntas = path;

        try {
            List<String> perguntas = createFile.leitor(arquivoPerguntas);


            Pet novoPet = createFile.criarArquiResposta(perguntas);


            createFile.salvarRespostas(novoPet, arquivoRespostas);

            System.out.println("\nCadastro do pet '" + novoPet.nome + "' salvo com sucesso!");

        } catch (IOException e) {
            System.err.println("Ocorreu um erro de arquivo: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Erro: A idade informada nao e um numero valido.");
        }
    }

    public Scanner getScan() {
        return scan;
    }

    public void setScan(Scanner scan) {
        this.scan = scan;
    }
}

