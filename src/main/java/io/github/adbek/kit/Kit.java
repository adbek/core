package io.github.adbek.kit;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import jakarta.servlet.http.HttpServletRequest;

import org.json.JSONObject;
import com.google.cloud.Timestamp;


public class Kit {
	
	public final static double zero = 0.0;
	 
	public static String APIKey() {
		return UUID.randomUUID().toString().replaceAll("-", "").toUpperCase();
	}

	public static String UUID(){
		return UUID.randomUUID().toString();
	}
	public static String getDay() {
		int dn = (int) Math.floor(System.currentTimeMillis()/86400000);
		return ""+dn;
	}
	public static int toInt(String s, int i){
    	try{
    		return Integer.parseInt(s);
    	}catch(Exception e){
    		return i;
    	}
    }
	public static int toInt(Long l, int i){
    	try{
    		return l == null ? i : l.intValue();
    	}catch(Exception e){
    		return i;
    	}
    }
	public static int toInt(Object obj, int i) {
        if (obj == null) {
            return i;
        }

        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }

        if (obj instanceof String) {
            try {
                return (int) Double.parseDouble((String) obj);
            } catch (NumberFormatException e) {
                return i;
            }
        }

        return i;
    }
	public static int toInt(Object o){
    	return toInt(o,0);
    }
	public static int toInt(String s){
    	try{
    		return Integer.parseInt(s);
    	}catch(Exception e){
    		return -1;
    	}
    }
	public static Integer toInteger(Object obj) {
	    if (obj == null) return null;
	    if (obj instanceof Integer) return (Integer) obj;
	    try {
	        return Integer.valueOf(obj.toString());
	    } catch (NumberFormatException e) {
	        return null;
	    }
	}
	public static long toLong(String s){
    	try{
    		return Long.parseLong(s);
    	}catch(Exception e){
    		return 0;
    	}
    }
	public static float toFloat(String s){
    	try{
    		return Float.valueOf(s);
    	}catch(Exception e){
    		return 0;
    	}
    }
	public static BigDecimal toBigDecimal(String s, double d){
    	try{
    		return BigDecimal.valueOf(Double.valueOf(s));
    	}catch(Exception e){
    		return BigDecimal.valueOf(d);
    	}
    }
	
	public static boolean toBoolean(String b){
		return toBoolean(b,false);
    }
	
	public static boolean toBoolean(String b, boolean d){
		if(b == null) return d;
		else if("true".equals(b.toLowerCase())) return true;
		else if("false".equals(b.toLowerCase())) return false;
		else return d;
    }

	public static Double toDouble(String s){
    	try{
    		return Double.valueOf(s);
    	}catch(Exception e){
    		return zero;
    	}
    }
	public static double toDouble(Object o){
    	try{
    		return o == null ? zero : (double) o;
    	}catch(Exception e){
    		return zero;
    	}
    }
	public static Date toDate(String s, Date d){
    	try{
    		return new SimpleDateFormat("yyyy-MM-dd").parse(s);
    	}catch(Exception e){
    		return d;
    	}
    }
	public static Date toDate(String s){
    	try{
    		return new SimpleDateFormat("yyyy-MM-dd").parse(s);
    	}catch(Exception e){
    		return null;
    	}
    }
	
	public static java.sql.Date toSQLDate(String s, java.sql.Date d){
    	try{
    		Date date = new SimpleDateFormat("yyyy-MM-dd").parse(s);
    		return new java.sql.Date(date.getTime());
    	}catch(Exception e){
    		return d;
    	}
    }
	public static Timestamp toTimestamp(String s, Timestamp t){
    	try{
    		Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(s);
    		return Timestamp.of(date);
    	}catch(Exception e){
    		return t;
    	}
    }
	public static Timestamp toTimestamp(String s){
    	try{
    		Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(s);
    		return Timestamp.of(date);
    	}catch(Exception e){
    		return null;
    	}
    }
	
	public static Map<String,Object> toMap(Object...objects){
		Map<String,Object> map = new HashMap<String, Object>();
		String k = null;
		for(Object o : objects) {
			if(k == null) 
				k = o.toString();
			else {
				map.put(k,o);
				k = null;
			}
		}
		return map;
	}
	
	public static Map<String,String> toStringMap(String...strings){
		Map<String,String> map = new HashMap<String,String>();
		String k = null;
		for(String s : strings) {
			if(k == null) 
				k = s;
			else {
				map.put(k,s);
				k = null;
			}
		}
		return map;
	}
	public static List<String> toList(String...strings){
		List<String> list = new ArrayList<String>();
		for(String s : strings) {
			list.add(s);
		}
		return list;
	}
	public static List<Object> toList(Object...objects){
		List<Object> list = new ArrayList<Object>();
		for(Object o : objects) {
			list.add(o);
		}
		return list;
	}
	@SuppressWarnings("unchecked")
	public static List<String> toStringList(Object o){
		return (o != null && o instanceof java.util.List) ? (List<String>) o : null; 
	}
	@SuppressWarnings("unchecked")
	public static Map<String,String> toStringMap(Object o){
		return (o != null && o instanceof java.util.Map) ? (Map<String,String>) o : null; 
	}
	public static String toHex(String h) {
		String cl = h == null ? "" : "#"+h.replaceAll("[^0-9A-Fa-f]", "");
		return cl.length() > 7 ? cl.substring(0,7) : cl;
	}
	
	public static boolean isEmpty(String s){
		return (s == null || s.isBlank());
	}
	public static boolean isEmpty(int i){
		return ( i < 0 );
	}
	
	public static String digitize(String value, boolean dot){
    	
    	if(value == null || value.isEmpty()) return null;
    	
    	String digits = new String();
    	
    	for (int i=value.length()-1;i>=0;i--){
    		char c = value.charAt(i);
    		if(c >= '0' && c <= '9' ) digits = c+digits;
    		else if((c == '.' || c == ',') && dot){
    			digits = '.'+digits;
    			dot = false;
    		}
    	}
    	return digits;
    }
	
	public static Double round(Double d) {
		Double r = new BigDecimal(d).setScale(2,RoundingMode.HALF_DOWN).doubleValue();
		return Double.isNaN(r) ? 0D : r;
	}

	public static String toJSON(Map<?,?> map){
		if(map == null || map.isEmpty()) return "{}";
		
		String json = "{";
		
		for(Object key : map.keySet()){
			json += quote(key)+": ";
			Object obj = map.get(key);
			if(obj instanceof List){
				json += toJSON((List<?>)obj)+",";
			}else if(obj instanceof Map){
				json += toJSON((Map<?,?>)obj)+",";
			}else if(obj instanceof Date){
				json += "\""+(new SimpleDateFormat("yyyy-MM-dd").format(obj))+"\",";
			}else if(obj instanceof Number){
				json += String.valueOf(obj)+",";
			}else if(obj instanceof Boolean){
				json += String.valueOf(obj)+",";
			}else{
				json += quote(obj)+",";
			}
		}
		if(json.endsWith(",")) json = json.substring(0, json.length()-1);
		json += "}";
		return json;
	}
	public static String toJSON(List<?> list){
		
		if(list == null || list.isEmpty()) return "[]";
		String json = "[";
		Object obj = list.get(0);
		if(obj instanceof String){
			for(Object string : list){
				json += quote(string)+",";
			}
		}else if(obj instanceof Number){
			for(Object number : list){
				json += number+",";
			}
		}else if(obj instanceof Map){
			for(Object map : list){
				json += toJSON((Map<?,?>) map)+",";
			}
		}else if(obj instanceof List){
			for(Object innerlist : list){
				json += toJSON((List<?>) innerlist)+",";
			}
		}
		if(json.endsWith(",")) json = json.substring(0, json.length()-1);
		json += "]";
		return json;
		
	}
	public static String toJSON(String name, List<?> list){
		String json = "{"+quote(name)+":";
		json += toJSON(list); 
		json += "}";
		return json;
	}
	
	public static String toJSON(String key, String value){
		return "{"+quote(key)+":"+quote(value)+"}";
	}
	
	public static String quote(String string){
		return JSONObject.quote(string);
		//return string == null ? "\"\"" : "\""+string.replace("\\", "\\\\").replace("\"", "\\\"")+"\"";
	}
	public static String quote(Object object){
		return object == null ? "\"\"" : quote(object.toString());
	}
	
	public static String hash(String input){
        String result = input;
        if(input != null) {
			try {
				MessageDigest md = MessageDigest.getInstance("MD5");
				md.update(input.getBytes());
	            BigInteger hash = new BigInteger(1, md.digest());
	            result = hash.toString(16);
	            if ((result.length() % 2) != 0) {
	                result = "0" + result;
	            }
			} catch (NoSuchAlgorithmException e) {
			} 
            
        }
        return result;
    }

	public static String strlen(String s,int length){
		return strlen(s,length," ");
	}
	public static String strlen(String s,int length, String pad){
		if(s==null) s = "";
		if(s.length()>length)    s = s.substring(0, length);
		while(s.length()<length) s += pad;
		return s;
	}
	public static String maxlen(String s,int length){
		return (s != null && s.length() > length) ? s.substring(0, length) : s;
	}
	public static String varchar(String s,int length){
		if(s==null) return "";
		return s.length() > length ? s.substring(0, length) : s;
	}
	public static String string(Object obj){
		return obj == null ? "" : obj.toString();
	}
	public static String readFile(String path, String encoding) throws IOException {
	  byte[] encoded = Files.readAllBytes(Paths.get(path));
	  return new String(encoded, encoding);
	}
	
	public static double toPercentage(double value, int places) {
	    if (places < 0) places = 2;
	    BigDecimal bd = new BigDecimal(value*100);
	    return bd.setScale(places, RoundingMode.HALF_UP).doubleValue();
	}
	public static long random24h(int hours,int offset) {
		
		long hour = 3600000;
		if(hours == 0){
			hours = ThreadLocalRandom.current().nextInt(3,27);
		}
		long now = new Date().getTime();
		return now+(hours*hour);
	}
	public static String getDomain(String url){
		String dom = null;
		try {
			URI uri = new URI(url);
			dom = uri.getHost();
		} catch (Exception e) {
		}
		return dom == null ? "" : dom.toLowerCase();
	}
	public static void log(Exception e) {
		e.printStackTrace();
	}
	
	public static String getIPAddress(HttpServletRequest request, String parameter) {
		String ip = request.getParameter(parameter);
		if (ip == null) {
			ip = getIPAddress(request);
		}
		return ip;
	}
	public static String getIPAddress(HttpServletRequest request) {
		String ip = request.getHeader("X-Forwarded-For");  
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");  
        }  
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");  
        }  
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_CLIENT_IP");  
        }  
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_X_FORWARDED_FOR");  
        }
        
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();  
        }else if(ip.contains(",")) {
        	ip = ip.split(",")[0];
        }
        return ip;
	}
	public static long ipToLong(String ip) {
		if(ip == null) return 0;
		String[] longs = ip.split("\\.");
		if(longs.length != 4) return 0;
		long l0 = Long.parseLong(longs[0]) * 16777216L;
		long l1 = Long.parseLong(longs[1]) * 65536L;
		long l2 = Long.parseLong(longs[2]) * 256L;
		long l3 = Long.parseLong(longs[3]);
		long longIP = l0 + l1 + l2 + l3;
		return longIP;
	}
	public static int currentPeriod() {
		LocalDate date = LocalDate.now();
		int period = (date.getYear() * 100) + date.getMonthValue();
		return period;
	}
	
	public static String randomString(int len) {

	    return ThreadLocalRandom.current().ints(48, 123)
	      .filter(i -> (i <= 57 || i >= 65) && (i <= 90 || i >= 97))
	      .limit(len)
	      .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
	      .toString();

	}
	public static int random(int max) {

	    return ThreadLocalRandom.current().nextInt(max+1);

	}
	public static Object fromMap(String path, Map<String, Object> map) {
        String[] tokens = path.split("(?=\\[)|(?<=\\])|\\.");
        Object current = map;

        for (String token : tokens) {
            if (token.isEmpty()) continue;

            if (token.startsWith("[")) {
                if (!(current instanceof List)) return null;
                int index = Integer.parseInt(token.replaceAll("[\\[\\]]", ""));
                List<?> list = (List<?>) current;
                if (index >= list.size()) return null;
                current = list.get(index);
            } else {
                if (!(current instanceof Map)) return null;
                current = ((Map<?, ?>) current).get(token);
            }
        }

        return current;
    }
}
