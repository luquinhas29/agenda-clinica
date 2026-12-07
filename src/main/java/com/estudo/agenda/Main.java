package com.estudo.agenda;

import com.estudo.agenda.entity.Paciente;
import com.estudo.agenda.exceptions.CpfDuplicadoException;
import com.estudo.agenda.exceptions.PacienteInvalidoException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //System.out.println(System.getProperty("java.version"));

        Paciente ana = new Paciente("Ana", "111.111.111-11", "1990-01-10");
        Paciente bruno = new Paciente("Bruno", "222.222.222-22", "1988-05-02");
        Paciente caio = new Paciente("Caio", "333.333.333-33", "2001-12-20");

        System.out.println(ana.toString());
        System.out.println(bruno.toString());
        System.out.println(caio.toString());

        CadastroPacientes cadastro = new CadastroPacientes();
        cadastro.adicionar(ana);
        cadastro.adicionar(bruno);
        cadastro.adicionar(caio);

        System.out.println(cadastro.buscarPorCpf("111.111.111-11"));
        System.out.println(cadastro.buscarPorCpf("000.000.000-00"));

        try {
            new Paciente(" ", "444.444.444-44", "1995-01-01");
        } catch (PacienteInvalidoException e) {
            System.out.println(e.getMessage());
        }

        try {
            cadastro.adicionar(new Paciente("Ana 2", "111.111.111-11", "1992-02-02"));
        } catch (CpfDuplicadoException e) {
            System.out.println(e.getMessage());
        }
        }
    }