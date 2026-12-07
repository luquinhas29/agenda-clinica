package com.estudo.agenda.exceptions;

public class CpfDuplicadoException extends RuntimeException{
    public CpfDuplicadoException(String message){
        super(message);
    }
}
