package pl.wsb.gympass.pass.application;

import pl.wsb.gympass.shared.application.NotFoundException;

/** Brak sprzedanego karnetu o podanym id (404). */
public class MemberPassNotFoundException extends NotFoundException {

    public MemberPassNotFoundException(Long id) {
        super("Karnet " + id + " nie istnieje");
    }
}
