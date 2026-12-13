package pl.wsb.gympass.shared.application;

/**
 * Brak elementu o podanym id. Serwisy rzucają podklasy (np. MemberPassNotFoundException),
 * a ApiErrors zamienia je na odpowiedź 404 Not Found.
 */
public abstract class NotFoundException extends RuntimeException {

    protected NotFoundException(String message) {
        super(message);
    }
}
