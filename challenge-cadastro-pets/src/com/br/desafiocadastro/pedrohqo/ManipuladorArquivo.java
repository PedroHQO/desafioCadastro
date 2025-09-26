package com.br.desafiocadastro.pedrohqo;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ManipuladorArquivo {
    private Scanner scan;

    public ManipuladorArquivo(Scanner scan) {
        this.scan = scan;
    }

    public List<String> leitor(String path) throws IOException{
		List<String> perguntas = new ArrayList<>();
        try {
            BufferedReader bufRead = new BufferedReader(new FileReader(path));
            String linha;
            while((linha = bufRead.readLine()) != null) {
                //System.out.println(linha);
                perguntas.add(linha);
            }
            bufRead.close();
        }catch (Exception e){
            System.out.println("Error: " + e.getMessage());
        }
        return perguntas;
	}

    public Pet criarArquiResposta(List<String> perguntas){
        Pet pet = new Pet();
        try{
            for(int i=0; i<perguntas.size(); i++){
                switch (i){
                    case 0:
                        while(true){
                            System.out.println(perguntas.get(i));
                            pet.nome = scan.nextLine();
                            try{
                                String[] nomeSobrenome = pet.nome.split(" ", 2);
                                String reg = "/[a-zA-Z\u00C0-\u00FF ]+/i";
                                if(nomeSobrenome.length > 1){
                                    String nome = nomeSobrenome[0];
                                    String sobrenome = nomeSobrenome[1];
                                    break;
                                }
                                if(!pet.nome.matches(reg)){
                                    System.out.println("Nome e Sobrenome deverá conter apenas letras");
                                }
                                System.out.println("Nome e Sobrenome é obrigatório!");

                            }catch(Exception e){
                                System.out.println("Erro" + e.getMessage());
                            }
                        }
                        break;
                    case 1:
                        while(true){

                            System.out.println(perguntas.get(i));
                            String respostaTipo = scan.nextLine();
                            try{
                                Pet.TipoPet respoTipoPet = Pet.TipoPet.valueOf(respostaTipo.toUpperCase());
                                pet.setTipo(respoTipoPet);
                                break;

                            }catch(IllegalArgumentException e){
                                System.err.println("Opção inválida. Tente novamente");
                                System.out.println("Opções disponíveis:");
                                for(Pet.TipoPet tipo : Pet.TipoPet.values()){
                                    System.out.println(tipo + " ");
                                }
                            }
                        }

                        break;
                    case 2:
                        System.out.println(perguntas.get(i));
                        String respostaSexo = scan.nextLine();
                        while(true){
                            try{
                                Pet.SexoPet respoSexoPet = Pet.SexoPet.valueOf(respostaSexo.toUpperCase());
                                pet.setSexo(respoSexoPet);
                                break;
                            }catch(IllegalArgumentException e){
                                System.err.println("Opção inválida. Tente novamente");
                                System.out.println("Opções disponíveis:");
                                for(Pet.SexoPet sexoPet : Pet.SexoPet.values()){
                                    System.out.println(sexoPet + " ");
                                }
                            }
                        }
                        break;
                    case 3:
                        System.out.println(perguntas.get(i));
                        pet.endereco = scan.nextLine();
                        break;
                    case 4:
                        System.out.println(perguntas.get(i));
                        pet.idade = scan.nextInt();
                        scan.nextLine();
                        break;
                    case 5:
                        System.out.println(perguntas.get(i));
                        pet.peso = scan.nextDouble();
                        scan.nextLine();
                        break;
                    case 6:
                        System.out.println(perguntas.get(i));
                        pet.raca = scan.nextLine();
                        break;
                }
            }
        }catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
        return pet;
    }

    public void salvarRespostas(Pet pet, String path){
        String arquivoRespostas = pet.getNome();
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(arquivoRespostas))){
            writer.write(pet.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}