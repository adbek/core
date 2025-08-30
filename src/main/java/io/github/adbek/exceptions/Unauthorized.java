package io.github.adbek.exceptions;

public class Unauthorized extends HttpError {

	private static final long serialVersionUID = 1L;
	

	public Unauthorized(String message) {
		super(401, "Unauthorized", message);
	}
	
	public Unauthorized(String type, String message) {
		super(401, type, message);
	}
}
