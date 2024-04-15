package br.edu.ifrs.publicationsapi.domain.Exception;

public class FileProcessingException extends RuntimeException{
    public FileProcessingException(String message){
        super(message);
    }

}
