package pl.wsb.gympass.pass.application;

import pl.wsb.gympass.shared.application.NotFoundException;

/** Brak rodzaju karnetu o podanym id (404). */
public class PassTypeNotFoundException extends NotFoundException {

    public PassTypeNotFoundException(Long id) {
        super("Rodzaj karnetu " + id + " nie istnieje");
    }
}
