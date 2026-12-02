package com.estudo.agenda.entity;

import java.util.Date;

public class Paciente {

    public String nome;
    public String cpf;
    public String dataNascimento;

    public Paciente(String nome, String cpf, String dataNascimento){
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("nome vazio");
        }
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public String getNome(){
        return this.nome;
    }

    public String getCpf(){
        return this.cpf;
    }

    public String getDataNascimento(){
        return this.getDataNascimento();
    }

    @Override
    public String toString() {
        return "Nome = "
                + this.nome +
                " CPF = "
                + this.cpf +
                " Data de Nascimento = "
                + this.dataNascimento;
    }
}
