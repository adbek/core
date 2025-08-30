package io.github.adbek.exceptions;

public class HttpError extends Exception {

	private static final long serialVersionUID = 1L;
	
	public String type;
	public int code;
	

	public HttpError(int code, String type, String message) {
		super(message);
		this.code = code;
		this.type = type;
	}
}
