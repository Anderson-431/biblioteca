package br.com.fuctura.biblioteca.exceptions;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ValidationError extends StandrError {

    private List<FieldMessege> errros = new ArrayList<>();

    public ValidationError(LocalDateTime timestamp, Integer status, String messege, String path) {
        super(timestamp, status, messege, path);
    }

    public List<FieldMessege> getErrros() {
        return errros;
    }

    public void addErros(String fieldName, String messege) {
        this.errros.add(new FieldMessege(fieldName, messege));
    }
}
