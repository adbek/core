package io.github.adbek;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;

public class Start
{
    public static void main(String[] args) throws Exception
    {
		String propertiesPath = "start.properties";
		Properties properties = new Properties();
		try {
            properties.load(new FileInputStream(propertiesPath));
        } catch (IOException e) {
            System.err.println("Error loading " + propertiesPath + ": " + e.getMessage());
            System.err.println("Make sure " + propertiesPath + " file exists in the current directory");
            System.exit(1);
        }
    	try {
			
			String projectId = properties.getProperty("firestore.project.id");
			String serviceAccountPath = properties.getProperty("firestore.service.account.key");
			InputStream serviceAccount = new FileInputStream(serviceAccountPath);
			GoogleCredentials credentials = GoogleCredentials.fromStream(serviceAccount);
			FirebaseOptions options = FirebaseOptions.builder()
			    .setCredentials(credentials)
			    .setProjectId(projectId)
			    .build();
			FirebaseApp.initializeApp(options);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
    	
    	Server server = new Server(8081);
    	ServletContextHandler handler = new ServletContextHandler(server, "/");
    	handler.addServlet(io.github.adbek.servlet.Endpoint.class, "/public");
    	handler.addServlet(io.github.adbek.servlet.SecureEndpoint.class, "/secure");
		server.start();
        server.join();
        
    }

}