package com.estudo.agenda.entity;

import com.estudo.agenda.exceptions.PacienteInvalidoException;

public class Paciente {

    private String nome;
    private String cpf;
    private String dataNascimento;

    public Paciente(String nome, String cpf, String dataNascimento){
        if(nome == null || nome.isBlank()){
            throw new PacienteInvalidoException("nome vazio");
        }
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }


    public String getNome() {
        return nome;
    }

    public void alterarNome(String nome) {
        if(nome == null || nome.isBlank()){
            throw new PacienteInvalidoException("nome vazio");
        }
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getDataNascimento() {
        return dataNascimento;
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
