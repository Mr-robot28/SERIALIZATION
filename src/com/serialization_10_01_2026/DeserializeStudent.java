package com.serialization_10_01_2026;


import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class DeserializeStudent {
	public static void main(String[] args) throws Exception {
		FileInputStream fs = new FileInputStream("C:\\Workspace\\Java_Workspace\\Serialization\\src\\com\\serialization_10_01_2026\\studentinfo.txt");
		ObjectInputStream ois = new ObjectInputStream(fs);

		Studentfile s = (Studentfile) ois.readObject();

		System.out.println(s.id + " " + s.name + " " + s.email + " " + s.mobno + " ");

		fs.close();
		ois.close();
	}
}