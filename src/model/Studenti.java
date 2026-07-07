package model;

import java.util.ArrayList;

import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class Studenti {

	private ArrayList<Student> listaStudenata = new ArrayList<>();
	
	public Studenti() {}

	public ArrayList<Student> getListaStudenata() {
		return listaStudenata;
	}

	public void setListaStudenata(ArrayList<Student> listaStudenata) {
		this.listaStudenata = listaStudenata;
	}

	@Override
	public String toString() {
		return "Studenti [listaStudenata=" + listaStudenata + "]";
	}
	
	public static Studenti loadFromDom(Node node) {
		
		Element element = (Element) node;
		
		Studenti studenti = new Studenti();
		
		NodeList listaStudenataNode = element.getElementsByTagName("student");
		for(int i = 0; i < listaStudenataNode.getLength(); i++ ) {
			Node nodeStudenta = listaStudenataNode.item(i);
			Student student = Student.loadFromDom(nodeStudenta);
			studenti.getListaStudenata().add(student);
		}
		return studenti;
	}
	
}
