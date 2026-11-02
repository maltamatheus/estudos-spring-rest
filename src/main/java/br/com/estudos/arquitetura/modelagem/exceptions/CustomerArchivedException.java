package br.com.estudos.arquitetura.modelagem.exceptions;

import br.com.estudos.arquitetura.enums.EnumValidationErrorMessages;

public class CustomerArchivedException extends DomainException {
    public CustomerArchivedException() {
        super(EnumValidationErrorMessages.ERROR_CUSTOMER_ARCHIVED.getErrorMessage());
    }

    public CustomerArchivedException(Throwable cause) {
        super(EnumValidationErrorMessages.ERROR_CUSTOMER_ARCHIVED.getErrorMessage(), cause);
    }
}
