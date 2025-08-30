package io.github.adbek.kit;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import io.github.adbek.exceptions.HttpError;

public class Http {
	public static final String charset = "UTF-8";
	public static final String JSON = "application/json";
	

	public static void sendERROR(HttpServletResponse response, int code, String type, String text) throws IOException{
		Map<String, Object> map = new LinkedHashMap<String, Object>();
		map.put("type", type);
		map.put("text", text);
		String json = Kit.toJSON(map);
		respond(response, code, json);
	}
	public static void sendERROR(HttpServletResponse response, Exception e) throws IOException{
		
		StackTraceElement s = e.getStackTrace()[0];
		int line = s.getLineNumber();
		String file = s.getFileName().replaceAll(".java","");
		String type = e instanceof HttpError ? ((HttpError)e).type : e.getClass().getSimpleName();
		int code = e instanceof HttpError ? ((HttpError)e).code : 500;
		Map<String, Object> map = new LinkedHashMap<String, Object>();
		map.put("type", type);
		map.put("text", e.getMessage());
		map.put("line", line);
		map.put("file", file); 
		String json = Kit.toJSON(map);
		respond(response, code, json);
	}
	public static void sendJSON(HttpServletResponse response, List<?> list) throws IOException{
		String json = Kit.toJSON(list);
		respond(response,200,json);
	}
	public static void sendJSON(HttpServletResponse response, Map<?,?> map) throws IOException{
		String json = Kit.toJSON(map);
		respond(response,200,json);
	}
	public static void sendJSON(HttpServletResponse response, String json) throws IOException{
		respond(response,200,json);
	}

	public static void respond(HttpServletResponse response, int code, String content) throws IOException{
		response.setContentType(JSON);
		response.setCharacterEncoding(charset);
		response.setStatus(code);
		PrintWriter out = response.getWriter();
		out.println(content);
		out.close();
	}
	public static void forward(HttpServletResponse response, String contentType, String url) throws IOException{
		response.setContentType(contentType);
		response.setCharacterEncoding(charset);
		PrintWriter out = response.getWriter();
		
		URL _url;
		try {
			_url = new URI(url).toURL();
		} catch (MalformedURLException | URISyntaxException e) {
			throw new IOException(e.getMessage());
		}		
        BufferedReader reader = new BufferedReader(new InputStreamReader(_url.openStream(),charset));
        
        String line = "";
        while(null != (line = reader.readLine())){
        	out.println(line);
        }
        out.close();
	}
	public static Map<String, Object> request(String url,String method,Map<String,String> data) throws IOException {
	   	 Map<String, Object> returndata = new LinkedHashMap<String, Object>();
	   	 
	   	 StringBuilder postData = makePostData(data);
	   	 
	   	 if(postData.length() > 0 && method.equals("GET")){
	   		url += "?" + postData.toString();
	   	 }
	   	 
	   	 URL obj;
		try {
			obj = new URI(url).toURL();
		} catch (MalformedURLException | URISyntaxException e) {
			throw new IOException(e.getMessage());
		}
	   	 HttpURLConnection con = (HttpURLConnection) obj.openConnection();
	   	 con.setRequestMethod(method);
	   	 
	   	 if(method.equals("POST")){
			con.setDoOutput(true);
			con.setDoInput(true);
			OutputStreamWriter wr = new OutputStreamWriter(con.getOutputStream());
		    wr.write(postData.toString());
			wr.flush();
			wr.close();
	   	 }
	   	 
	   	 InputStream inputStream = null;
		 try{
		    inputStream = con.getInputStream();
		 }
		 catch(IOException exception) {
		    inputStream = con.getErrorStream();
		 }
		 int responseCode = con.getResponseCode();
	   	 if(inputStream!=null){
	    	 BufferedReader in = new BufferedReader(new InputStreamReader(inputStream));
			 String inputLine;
			 StringBuffer response = new StringBuffer();
		     while ((inputLine = in.readLine()) != null) {
				response.append(inputLine);
			 }
		     in.close();
		     Object jo = null;
        	 try {
        		 jo =  new JSONObject(response.toString());
        	     } catch (JSONException ex) {
        	    	 try {
        	        	jo = new JSONArray(response.toString());
        	    	 } catch (JSONException ex1) {}
        	    }
             returndata.put("data",jo);
             returndata.put("code", responseCode);
    	 }
	   	 return returndata;
    }
	
	 private static StringBuilder makePostData(Map<String, String> data) throws UnsupportedEncodingException{
    	 StringBuilder postData = new StringBuilder();
    	 if(data!=null){
    		String k,v;
	        for (Entry<String,String> param : data.entrySet()) {
	            if (postData.length() != 0) postData.append('&');
	            k = Kit.string(param.getKey());
	            v = Kit.string(param.getValue());
	            postData.append(URLEncoder.encode(k, "UTF-8"));
	            postData.append('=');
	            postData.append(URLEncoder.encode(v, "UTF-8"));
	        }
    	 }
    	 return postData;
     }

	public static String getCookie(Cookie[] cookies,String name){
		if(cookies!=null && name!=null){
			for (int i = 0; i < cookies.length; i++) {
			  if(name.equals(cookies[i].getName()))
			  	return cookies[i].getValue();
			}
		}
		return null;
	}
	public static void setCookie(HttpServletResponse response, String name, String value){
		long validity = 10368000;
		Cookie cookie = new Cookie(name, value);
		cookie.setMaxAge((int)validity);
		cookie.setPath("/");
		response.addCookie(cookie);
	}
	public static void removeCookie(HttpServletResponse response, String name){
		Cookie cookie = new Cookie(name, "");
		cookie.setMaxAge(0);
		cookie.setPath("/");
		response.addCookie(cookie);
	}
	
	public static String getClientIpAddr(HttpServletRequest request) {  
        String ip = request.getHeader("X-Forwarded-For");  
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
            ip = request.getHeader("Proxy-Client-IP");  
        }  
        /*
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
            ip = request.getHeader("WL-Proxy-Client-IP");  
        }  
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
            ip = request.getHeader("HTTP_CLIENT_IP");  
        }  
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
            ip = request.getHeader("HTTP_X_FORWARDED_FOR");  
        }
        */
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
            ip = request.getRemoteAddr();  
        }  
        return ip;  
    }  
	public static String postJson(String url, String json) throws ClientProtocolException, IOException {
		StringEntity entity = new StringEntity(json,ContentType.APPLICATION_JSON);
		return post(url,entity);
	}
	public static String postJson(String url, String json, Map<String,String> headers) throws ClientProtocolException, IOException {
		StringEntity entity = new StringEntity(json,ContentType.APPLICATION_JSON);
		return post(url,entity,headers);
	}
	public static String postNameValuePair(String url, Map<String,String> data) throws ClientProtocolException, IOException {
		
		List<NameValuePair> pairs = new ArrayList<NameValuePair>();
		
		for(Entry<String,String> entry: data.entrySet()) {
			NameValuePair pair = new BasicNameValuePair(entry.getKey(),entry.getValue());
			pairs.add(pair);
		}
		HttpEntity entity = new UrlEncodedFormEntity(pairs, "UTF-8");
		
		return post(url,entity);
	}
	public static String post(String url, HttpEntity data) throws ClientProtocolException, IOException {
		Map<String,String> headers = new LinkedHashMap<String, String>();
		return post(url,data,headers);
	}
	public static String post(String url, HttpEntity data, Map<String,String> headers) throws ClientProtocolException, IOException {
		
		HttpPost httppost = new HttpPost(url);
		httppost.setEntity(data);
		for(Entry<String,String> header : headers.entrySet()) {
			httppost.setHeader(header.getKey(), header.getValue());
		}
		
		//Execute and get the response.
		CloseableHttpClient client = HttpClients.createDefault();
		CloseableHttpResponse response = client.execute(httppost);
		HttpEntity entity = response.getEntity();
		

		if (entity != null) {
		    try (InputStream inputStream = entity.getContent()) {
		    	BufferedReader in = new BufferedReader(new InputStreamReader(inputStream));
				String line;
				StringBuffer buffer = new StringBuffer();
				while ((line = in.readLine()) != null) {
					buffer.append(line);
				}
				in.close();
				
				//JSONObject json =  new JSONObject(buffer.toString());
				return buffer.toString();
		    }
		}else {
			return null;
		}
	}
	
}
