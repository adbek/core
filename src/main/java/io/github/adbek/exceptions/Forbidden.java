package io.github.adbek.exceptions;

public class Forbidden extends HttpError {

	private static final long serialVersionUID = 1L;
	

	public Forbidden(String message) {
		super(403, "Forbidden", message);
	}
	
	public Forbidden(String type, String message) {
		super(403, type, message);
	}
}
