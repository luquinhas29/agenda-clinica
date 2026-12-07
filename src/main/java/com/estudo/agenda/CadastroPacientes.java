package com.estudo.agenda;

import com.estudo.agenda.entity.Paciente;

import java.util.ArrayList;
import java.util.List;

public class CadastroPacientes{

    private final List<Paciente> pacientes =  new ArrayList<>();

    public void adicionar(Paciente paciente){
        if(buscarPorCpf(paciente.getCpf()) != null){
            throw new IllegalArgumentException("CPF duplicado");
        }
        pacientes.add(paciente);
    }

    public List<Paciente> listar(){
        return pacientes;
    }

    public Paciente buscarPorCpf(String cpf){
        for(Paciente paciente : pacientes){
            if(paciente.getCpf().equals(cpf)){
                return paciente;
            }
        }
        return null;
    }
}
