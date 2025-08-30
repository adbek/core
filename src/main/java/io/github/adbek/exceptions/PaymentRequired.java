package io.github.adbek.exceptions;

public class PaymentRequired extends HttpError {

	private static final long serialVersionUID = 1L;
	

	public PaymentRequired(String message) {
		super(402, "Payment Required", message);
	}
	
	public PaymentRequired(String type, String message) {
		super(402, type, message);
	}
}
