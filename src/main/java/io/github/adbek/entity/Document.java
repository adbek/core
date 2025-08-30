package io.github.adbek.entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.cloud.Timestamp;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;

public class Document {
	
	public DocumentSnapshot doc;
	public DocumentReference ref;
	public Document(Firestore db, String collection, String id) throws InterruptedException, ExecutionException {
		ref = db.collection(collection).document(id);
		doc = ref.get().get();
	}
	public Document(DocumentSnapshot ds) {
		doc = ds;
		ref = ds.getReference();
	}
	public Document(Firestore db, String collection) {
		ref = db.collection(collection).document();
		doc = null;
	}
	public Document() {
		doc = null;
		ref = null;
	}
	public boolean exists() {
		return doc.exists();
	}
	public boolean contains(String field) {
		return doc.contains(field);
	}
	public String getId() {
		return doc != null ? doc.getId() : ref != null ? ref.getId() : null;
	}
	public String getString(String f, String d) {
		String s = doc.contains(f) ? doc.getString(f) : d;
		return (s == null || s.isBlank()) ? d : s;
	}
	public String getString(String f) {
		return doc.contains(f) ? doc.getString(f) : null;
	}
	public boolean isStringEqual(String f, String v) {
		String s = getString(f);
		return s == null ? false : s.equals(v);
	}
	
	@SuppressWarnings("null")
	public boolean getBoolean(String f, boolean d) {
		Boolean b = doc.contains(f) ? doc.getBoolean(f) : d;
		return b == null ? d : b;
	}
	public boolean getBoolean(String f) {
		return getBoolean(f,false);
	}
	
	@SuppressWarnings("null")
	public Double getDouble(String f) {
		Double d = doc.contains(f) ? doc.getDouble(f) : 0D;
		return (d == null || Double.isNaN(d)) ? 0D : d;
	}
	@SuppressWarnings("null")
	public Long getLong(String f) {
		return doc.contains(f) ? doc.getLong(f) : 0L;
	}
	
	public void delete() throws InterruptedException, ExecutionException {
		ref.delete().get();
	}
	public void update(Map<String,Object> map) {
		ref.update(map);
	}
	
	@SuppressWarnings("unchecked")
	public static Map<String,Object> getMap(DocumentSnapshot doc, String key){
		
		return doc.contains(key) ? (Map<String,Object>) doc.get(key) : new HashMap<String,Object>();
		
	}
	public Map<String,Object> getMap(String key){
		
		return getMap(doc, key);
		
	}

	@SuppressWarnings("unchecked")
	public static List<String> getList(DocumentSnapshot doc, String key){
		
		return doc.contains(key) ? (List<String>) doc.get(key) : new ArrayList<String>();
		
	}
	public List<String> getList(String key){
		return getList(doc, key);
	}

	public Timestamp getTimestamp(String key){
		return doc.contains(key) ? doc.getTimestamp(key) : null;
	}

}
