package pl.wsb.gympass.shared.application;

/**
 * Złamana reguła biznesowa (np. nazwa karnetu już zajęta). Serwisy rzucają podklasy,
 * a ApiErrors zamienia je na odpowiedź 409 Conflict.
 */
public abstract class BusinessRuleException extends RuntimeException {

    protected BusinessRuleException(String message) {
        super(message);
    }
}
