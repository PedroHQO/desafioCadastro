package com.br.desafiocadastro.pedrohqo;

public class Pet {
    String nome;
    String endereco;
    int idade;
    Double peso;
    String raca;
    TipoPet tipo;
    SexoPet sexo;


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public TipoPet getTipo() {
        return tipo;
    }

    public void setTipo(TipoPet tipo) {
        this.tipo = tipo;
    }

    public SexoPet getSexo() {
        return sexo;
    }

    public void setSexo(SexoPet sexo) {
        this.sexo = sexo;
    }

    public enum TipoPet{
        CAO, CACHORRO, GATO;
   }

   public enum SexoPet{
        MACHO, FEMEA;
   }

    @Override
    public String toString() {
        return
                "1." + nome + "\n"  +
                "2.'" + tipo + "\n" +
                "3." + sexo + "\n" +
                "4." + endereco + "\n" +
                "5.'" + idade + "\n" +
                "6." + peso + "\n" +
                "7." + raca;
    }
}
