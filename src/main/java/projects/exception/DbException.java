package projects.exception;

// This class builds the exceptions that can be thrown.

@SuppressWarnings("serial")
public class DbException extends RuntimeException {

	public DbException(String message) {
		super(message);
	}
	
	public DbException(Throwable cause) {
		super(cause);
	}
	
	
	public DbException(String message, Throwable cause) {
		super(message,cause);
	}

}
