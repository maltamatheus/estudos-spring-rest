package br.com.estudos.arquitetura.enums;

public enum EnumValidationErrorMessages {
    INVALID_EMAIL("E-mail is invalid"),
    ERROR_CUSTOMER_ARCHIVED("Customer is already archived and cannot be changed");
    private final String errorMessage;
    EnumValidationErrorMessages(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getErrorMessage(){
        return this.errorMessage;
    }
}
