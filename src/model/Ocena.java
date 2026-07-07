package model;

import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class Ocena {

	private String predmet;
	private int ocena;
	
	public Ocena() {}

	public String getPredmet() {
		return predmet;
	}

	public void setPredmet(String predmet) {
		this.predmet = predmet;
	}

	public int getOcena() {
		return ocena;
	}

	public void setOcena(int ocena) {
		this.ocena = ocena;
	}

	@Override
	public String toString() {
		return "Ocena [predmet=" + predmet + ", ocena=" + ocena + "]";
	}
	
	public static Ocena loadFromDom(Node node) {
		
		Element element = (Element) node;
		
		String predmet = element.getAttribute("predmet");
		String ocenaValue = element.getTextContent().trim();

		Ocena ocena = new Ocena();
		ocena.setPredmet(predmet);
		ocena.setOcena(Integer.parseInt(ocenaValue));
		
		return ocena;
		
	}
	
}
