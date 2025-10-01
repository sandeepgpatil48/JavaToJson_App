package in.sandeep.util;

import java.io.File;
import java.io.IOException;

import com.google.gson.Gson;

import in.sandeep.bindings.Address;
import in.sandeep.bindings.Passanger;

public class JavaToJson {

	public static void main(String[] args) throws Exception {
		
		Address add = new Address();
		add.setCity("Surat");
		add.setState("Gujrat");
		add.setCountry("India");
		
		
		Passanger p = new Passanger();
		p.setName("sandeep");
		p.setFrom("surat");
		p.setTo("Kalyan");
		p.setGender("Male");
	
		p.setAdd(add);
		
		/*
		 * ObjectMapper mapper = new ObjectMapper(); mapper.writeValue(new
		 * File("Passanger.json"),p);
		 */
	
		Gson gson = new Gson();
		String json = gson.toJson(p);
		System.out.println(json);
		
	System.out.println("Done...");
	
	}
	
	
}
