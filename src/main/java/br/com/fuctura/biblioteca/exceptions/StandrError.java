package br.com.fuctura.biblioteca.exceptions;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public class StandrError {

    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime timestamp;
    private Integer status;
    private String messege;
    private String path;

    public StandrError(LocalDateTime timestamp, Integer status, String messege, String path) {
        this.timestamp = timestamp;
        this.status = status;
        this.messege = messege;
        this.path = path;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public Integer getStatus() {
        return status;
    }

    public String getMessege() {
        return messege;
    }

    public String getPath() {
        return path;
    }
}
