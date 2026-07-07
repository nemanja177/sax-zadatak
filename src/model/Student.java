package model;

import java.util.ArrayList;

import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class Student {

	private String ime;
	private String prezime;
	private String brojIndeksa;
	private ArrayList<Ocena> ocene = new ArrayList<>();
	
	public Student() {}

	
	
	public String getIme() {
		return ime;
	}



	public void setIme(String ime) {
		this.ime = ime;
	}



	public String getPrezime() {
		return prezime;
	}



	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}



	public String getBrojIndeksa() {
		return brojIndeksa;
	}



	public void setBrojIndeksa(String brojIndeksa) {
		this.brojIndeksa = brojIndeksa;
	}



	public ArrayList<Ocena> getOcene() {
		return ocene;
	}



	public void setOcene(ArrayList<Ocena> ocene) {
		this.ocene = ocene;
	}


	public static Student loadFromDom(Node node) {
		Element element = (Element) node;
		Student student = new Student();
		
		String imeStudenta = element.getElementsByTagName("ime").item(0).getTextContent().trim();
		String prezimeStudenta = element.getElementsByTagName("prezime").item(0).getTextContent().trim();
		String indeks = element.getAttribute("indeks");
		
		student.setBrojIndeksa(indeks);
		student.setIme(imeStudenta);
		student.setPrezime(prezimeStudenta);
		
		Node nodeListaOcena = element.getElementsByTagName("ocene").item(0);
		if (nodeListaOcena != null) {
			Element elementOcena = (Element) nodeListaOcena;
			NodeList listaOcena = elementOcena.getElementsByTagName("ocena");
			for(int i = 0; i < listaOcena.getLength(); i++ ) {
				Node ocenaNode = listaOcena.item(i);
				Ocena ocena = Ocena.loadFromDom(ocenaNode);
				student.getOcene().add(ocena);	
			}
		}
		return student;
		
	}

	@Override
	public String toString() {
		return "Student [ime=" + ime + ", prezime=" + prezime + ", brojIndeksa=" + brojIndeksa + ", ocene=" + ocene
				+ "]";
	}
	
	
	
}
