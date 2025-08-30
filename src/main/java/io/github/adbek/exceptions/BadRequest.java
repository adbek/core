package io.github.adbek.exceptions;

public class BadRequest extends HttpError {

	private static final long serialVersionUID = 1L;
	

	public BadRequest(String message) {
		super(400, "BadRequest", message);
	}
	
	public BadRequest(String type, String message) {
		super(400, type, message);
	}
}
