package io.github.adbek.exceptions;

public class InternalServerError extends HttpError {

	private static final long serialVersionUID = 1L;
	

	public InternalServerError(String message) {
		super(500, "Internal Server Error", message);
	}
	
	public InternalServerError(String type, String message) {
		super(500, type, message);
	}
}
