package io.github.adbek.servlet;

import java.util.Map;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseToken;
import com.google.firebase.auth.UserRecord;
import com.google.firebase.cloud.FirestoreClient;


public class SecureEndpoint extends Endpoint {

	private static final long serialVersionUID = 1L;

	protected FirebaseAuth fireAuth;
	
	@Override
	public void init() throws ServletException {
		
		try {
			
			db = FirestoreClient.getFirestore();
			
		} catch (Exception e) {
			
		}
		
		try {
			
			fireAuth = FirebaseAuth.getInstance();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		startup();
	}

	
	@Override
	public Map<String,Object> doServe(HttpServletRequest request, HttpServletResponse response) throws Exception {
	
		String token = getTokenFromRequest(request);
			
		FirebaseToken firebaseToken = fireAuth.verifyIdToken(token);
		String uid = firebaseToken.getUid();
		UserRecord user = fireAuth.getUser(uid);

		return process(user,request);
	}

	protected Map<String,Object> process(UserRecord user, HttpServletRequest request) throws Exception{
		
		return null;
	}

	@Override
	protected final Map<String,Object> process(HttpServletRequest request) throws Exception{
		
		return null;
	}

	private String getTokenFromRequest(HttpServletRequest request) {
		String token = request.getParameter("jwt");
		if (token != null && !token.trim().isEmpty()) return token;
		token = request.getParameter("token");
		if (token != null && !token.trim().isEmpty()) return token;
		
		String authHeader = request.getHeader("Authorization");
		if (authHeader != null && authHeader.startsWith("Bearer ")) {
			token = authHeader.substring(7); // Remove "Bearer " prefix
			if (token != null && !token.trim().isEmpty()) {
				return token;
			}
		}
		
		// 2. Check cookies
		Cookie[] cookies = request.getCookies();
		if (cookies != null) {
			for (Cookie cookie : cookies) {
				if ("token".equals(cookie.getName())) {
					token = cookie.getValue();
					if (token != null && !token.trim().isEmpty()) {
						return token;
					}
				}
			}
		}
		
		return "";
		
	}

}