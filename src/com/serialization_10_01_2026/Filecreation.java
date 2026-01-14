package com.serialization_10_01_2026;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class Filecreation {
	public static void main(String[] args) throws Exception {
		Studentfile s = new Studentfile(1000, "Sumedh Hajare", "hajaresumedh1000@gmail.com", 9130609707l);

		FileOutputStream file = new FileOutputStream("C:\\Workspace\\Java_Workspace\\Serialization\\src\\com\\serialization_10_01_2026\\studentinfo.txt");
		ObjectOutputStream oos = new ObjectOutputStream(file);

		oos.writeObject(s);
		
		
		
		file.close();
		oos.close();
		
	
		System.out.println("File created Successfuly");
		}
}