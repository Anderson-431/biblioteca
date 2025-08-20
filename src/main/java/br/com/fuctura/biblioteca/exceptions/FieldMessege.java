package br.com.fuctura.biblioteca.exceptions;

public class FieldMessege {

    private String fieldName;
    private String messege;

    public FieldMessege(String fieldName, String messege) {
        this.fieldName = fieldName;
        this.messege = messege;
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getMessege() {
        return messege;
    }

    public void setMessege(String messege) {
        this.messege = messege;
    }
}
