package pl.wsb.gympass.pass.application;

import pl.wsb.gympass.shared.application.BusinessRuleException;

/** Karnet czasowy (TIME) wymaga liczby dni, a karnet na wejścia (ENTRIES) limitu wejść (409). */
public class InvalidPassTypeException extends BusinessRuleException {

    public InvalidPassTypeException(String message) {
        super(message);
    }
}
