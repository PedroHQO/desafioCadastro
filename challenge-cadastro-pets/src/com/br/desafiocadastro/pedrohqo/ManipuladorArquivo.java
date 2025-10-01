package com.br.desafiocadastro.pedrohqo;

import java.io.*;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class ManipuladorArquivo {
    private Scanner scan;
    private static final String INFO_VAZIA= "NÃO INFORMADO";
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
            for(int i=0; i<perguntas.size(); i++) {
                switch (i) {
                    case 0:
                        while (true) {
                            System.out.println(perguntas.get(i));
                            String nomePet = scan.nextLine();
                            if (nomePet.isEmpty()) {
                                pet.setNome(INFO_VAZIA);
                                break;
                            }
                            String reg = "(?i)[a-zA-Z\u00C0-\u00FF ]+";
                            if (!nomePet.matches(reg)) {
                                System.out.println("Nome e Sobrenome deverá conter apenas letras");
                                continue;
                            }
                            pet.setNome(nomePet);
                            try {
                                String[] nomeSobrenome = nomePet.split(" ", 2);
                                if (nomeSobrenome.length < 2) {
                                    System.out.println("Nome e Sobrenome é obrigatório!");
                                    continue;
                                }

                                String nome = nomeSobrenome[0];
                                String sobrenome = nomeSobrenome[1];

                                if (nome.length() < 3) {
                                    System.out.println("Nome deve ter no mínimo 3 letras");
                                    continue;
                                }
                                if (sobrenome.length() < 3) {
                                    System.out.println("Sobrenome deve ter no mínimo 3 letras");
                                    continue;
                                }

                            } catch (Exception e) {
                                System.out.println("Erro" + e.getMessage());
                            }
                            break;
                        }
                        break;
                    case 1:
                        while (true) {
                            System.out.println(perguntas.get(i));
                            String respostaTipo = scan.nextLine();
                            try {
                                Pet.TipoPet respoTipoPet = Pet.TipoPet.valueOf(respostaTipo.toUpperCase());
                                pet.setTipo(respoTipoPet);
                                break;

                            } catch (IllegalArgumentException e) {
                                System.err.println("Opção inválida. Tente novamente");
                                System.out.println("Opções disponíveis:");
                                for (Pet.TipoPet tipo : Pet.TipoPet.values()) {
                                    System.out.println(tipo + " ");
                                }
                            }
                        }

                        break;
                    case 2:
                        while (true) {
                            System.out.println(perguntas.get(i));
                            String respostaSexo = scan.nextLine();
                            try {
                                Pet.SexoPet respoSexoPet = Pet.SexoPet.valueOf(respostaSexo.toUpperCase());
                                pet.setSexo(respoSexoPet);
                                break;
                            } catch (IllegalArgumentException e) {
                                System.err.println("Opção inválida. Tente novamente");
                                System.out.println("Opções disponíveis:");
                                for (Pet.SexoPet sexoPet : Pet.SexoPet.values()) {
                                    System.out.println(sexoPet + " ");
                                }
                            }
                        }
                        break;
                    case 3:
                        System.out.println(perguntas.get(i));
                        break;
                    case 4:
                        System.out.println(perguntas.get(i));
                        String numEndereco = scan.nextLine();
                        if(!numEndereco.isEmpty()){
                            pet.endereco[0] = numEndereco;
                            break;
                        }else{
                            pet.endereco[0] = INFO_VAZIA;
                        }
                        break;
                    case 5:
                        System.out.println(perguntas.get(i));
                        pet.endereco[1] = scan.nextLine();
                        break;
                    case 6:
                        System.out.println(perguntas.get(i));
                        pet.endereco[2] = scan.nextLine();
                        break;
                    case 7:
                        boolean flag = false;
                        while (!flag) {
                            System.out.println(perguntas.get(i));
                            String entradaUsuario = scan.nextLine();
                            if(entradaUsuario.isEmpty()){
                                pet.setIdade((double) -1);
                                flag = true;
                            }
                            String idadeCorrigida = entradaUsuario.replace(',', '.');
                            double novaIdade = Double.parseDouble(idadeCorrigida);
                            pet.setIdade(novaIdade);
                            if (novaIdade < 20) {
                                flag = true;
                            } else {
                                System.out.println("Valor de idade inserido é incompatível para o pet!");
                            }
                        }

                        break;
                    case 8:
                        boolean flag1 = false;
                        while (!flag1) {
                            System.out.println(perguntas.get(i));
                            String entradaUsuario = scan.nextLine();
                            String pesoCorrigido = entradaUsuario.replace(',', '.');
                            double novoPeso = Double.parseDouble(pesoCorrigido);
                            pet.setPeso(novoPeso);
                            if (novoPeso >= 0.5 && novoPeso <= 60) {
                                flag1 = true;
                            } else {
                                System.out.println("Valor de peso inserido é incompatível para o pet!");
                            }
                        }
                        break;
                    case 9:
                        String reg = "(?i)[a-zA-Z\u00C0-\u00FF ]+";
                        while (true) {
                            System.out.println(perguntas.get(i));
                            String racaPet = scan.nextLine();
                            if (!racaPet.isEmpty() && racaPet.matches(reg)) {
                                pet.setRaca(racaPet);
                                break;
                            }else{
                                System.out.println("Raça é Obrigatória. Deverá conter apenas letras!");
                            }
                        }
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