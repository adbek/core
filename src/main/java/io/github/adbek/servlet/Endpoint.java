package io.github.adbek.servlet;

import java.io.IOException;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;

import io.github.adbek.kit.Http;


public class Endpoint extends HttpServlet {

	private static final long serialVersionUID = 1L;
	protected Firestore db;
	
	@Override
	public void init() throws ServletException {

		try {
			
			db = FirestoreClient.getFirestore();
			
		} catch (Exception e) {
			
		}
		
		startup();
	}

	protected void startup(){
	}
	
	@Override
	protected void doOptions(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
  		String origin = request.getHeader("origin");
		if(origin == null || "".equals(origin)) origin = "*";
		response.setHeader("Access-Control-Allow-Origin", origin);
		response.setHeader("Access-Control-Allow-Credentials", "true");
		response.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
		response.setHeader("Access-Control-Allow-Headers", request.getHeader("Access-Control-Request-Headers"));
		response.setHeader("Access-Control-Max-Age", "600");
	}
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doNotOverride(request, response);
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doNotOverride(request, response);
	}

	protected void doNotOverride(HttpServletRequest request, HttpServletResponse response)  throws IOException{
		String origin = request.getHeader("origin");
		response.setHeader("Access-Control-Allow-Origin", origin);
		response.setHeader("Access-Control-Allow-Credentials", "true");
		
		try {
			
			Map<String,Object> map = doServe(request,response);
			
			Http.sendJSON(response, map);
			
		} catch (Exception e) {
			Http.sendERROR(response, e);
		}
	}


	protected Map<String,Object> doServe(HttpServletRequest request, HttpServletResponse response)  throws Exception{
	
		return process(request);
	}
	
	protected Map<String,Object> process(HttpServletRequest request) throws Exception{
		
		return null;
	}


}