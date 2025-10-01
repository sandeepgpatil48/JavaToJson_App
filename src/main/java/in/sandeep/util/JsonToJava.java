package in.sandeep.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;

import in.sandeep.bindings.Passanger;


public class JsonToJava {

	 public static void main(String[] args) throws JsonSyntaxException, JsonIOException, FileNotFoundException {
		
			/*
			 * ObjectMapper mapper = new ObjectMapper(); Passanger pass =
			 * mapper.readValue(new File("Passanger.json"), Passanger.class);
			 * System.out.println(pass);
			 */
	
	 Gson gson = new Gson();
	 Passanger p = gson.fromJson(new FileReader("passanger.json"), Passanger.class);
	 System.out.println(p);
	 
	 
	 }
	
	
	}
