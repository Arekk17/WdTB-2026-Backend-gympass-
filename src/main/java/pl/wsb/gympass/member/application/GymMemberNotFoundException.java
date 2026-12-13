package pl.wsb.gympass.member.application;

import pl.wsb.gympass.shared.application.NotFoundException;

/** Brak klubowicza o podanym id (404). */
public class GymMemberNotFoundException extends NotFoundException {

    public GymMemberNotFoundException(Long id) {
        super("Klubowicz " + id + " nie istnieje");
    }
}
