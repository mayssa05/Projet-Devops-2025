package tn.esprit.tpfoyer.exception;

public class BlocAssignmentException extends RuntimeException {
    public BlocAssignmentException(String message) {
        super(message);
    }

    public BlocAssignmentException(String message, Throwable cause) {
        super(message, cause);
    }
}
