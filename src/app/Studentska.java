package app;

import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Node;

import model.Studenti;

public class Studentska {

	private static DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
	
	public static void main(String[] args) {
		try {
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document document = builder.parse(new File("bin/data/student.xml"));
			Node root = document.getElementsByTagName("studenti").item(0);
			Studenti studenti = Studenti.loadFromDom(root);
			System.out.println(studenti);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
