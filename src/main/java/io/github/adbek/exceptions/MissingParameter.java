package io.github.adbek.exceptions;

public class MissingParameter extends HttpError {

	private static final long serialVersionUID = 1L;
	

	public MissingParameter(String parameter) {
		
		super(400, "Missing Parameter", "Required parameter "+parameter+" is missing or empty");
	}
}
