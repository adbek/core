package io.github.adbek.exceptions;

public class NotFound extends HttpError {

	private static final long serialVersionUID = 1L;
	

	public NotFound(String message) {
		super(404, "Not Found", message);
	}
	
	public NotFound(String type, String message) {
		super(404, type, message);
	}
}
