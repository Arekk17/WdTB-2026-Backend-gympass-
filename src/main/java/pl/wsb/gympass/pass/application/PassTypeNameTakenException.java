package pl.wsb.gympass.pass.application;

import pl.wsb.gympass.shared.application.BusinessRuleException;

/** Rodzaj karnetu o tej nazwie już jest w cenniku (409). */
public class PassTypeNameTakenException extends BusinessRuleException {

    public PassTypeNameTakenException(String name) {
        super("Rodzaj karnetu „" + name + "” już istnieje");
    }
}
