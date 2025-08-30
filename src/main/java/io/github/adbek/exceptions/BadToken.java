package io.github.adbek.exceptions;

public class BadToken extends HttpError {

	private static final long serialVersionUID = 1L;
	

	public BadToken(String message) {
		super(441, "BadToken", message);
	}
	
	public BadToken(String type, String message) {
		super(441, type, message);
	}
}
