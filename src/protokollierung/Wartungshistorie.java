package protokollierung;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class Wartungshistorie {
	
	//Attribute
	private final List<Protokolleintrag> einträge;
	//Konstruktor
	public Wartungshistorie() {
		this.einträge = new ArrayList<>();
	}
	//Protokolleintrag hinzufügen
	public void eintragHinzufügen(Protokolleintrag eintrag) {
		if (eintrag == null) {
			throw new IllegalArgumentException(
					"Der Protokolleintrag darf nicht null sein.");
		}
		einträge.add(eintrag);
	}
	public int getAnzahlEinträge() {
		return einträge.size();
	}
	//Getter erstellen
	public List<Protokolleintrag> getEinträge() {
		return List.copyOf(einträge);
	}
	public List<Protokolleintrag> getChronologischeHistorie() {
		List<Protokolleintrag> sortierteEinträge = new ArrayList<>(einträge);
		
		sortierteEinträge.sort(Comparator.comparing(Protokolleintrag::getDatum));
		return List.copyOf(sortierteEinträge);
	}
	// Einträge nach Jahr filtern.
	public List<Protokolleintrag> getEinträgeNachJahr(int jahr) {
		List<Protokolleintrag> gefilterteEinträge = new ArrayList<>();
		
		for (Protokolleintrag p : einträge) {
			if (p.getDatum().getYear() == jahr) {
				gefilterteEinträge.add(p);
			}
		}
		return List.copyOf(gefilterteEinträge);
	}
	public List<Protokolleintrag> getEinträgeNachArt(ProtokollArt art) {
		if (art == null ) { 
			throw new IllegalArgumentException("Die Protokollart darf nicht null sein.");
		}
			List<Protokolleintrag> gefilterteEinträge = new ArrayList<>();
			for (Protokolleintrag p : einträge) {
				
			
			// ví dụ khi sử dụng lệnh getart =WARTUNG thì chương trình chỉ lấy các bản ghi có art là 
			if (p.getArt() ==art) {
				gefilterteEinträge.add(p);
			}
			}
		
		return List.copyOf(gefilterteEinträge);
	}
	//Jahresarbeitskosten berechnen
	public double berechneJahresarbeitskosten(int jahr) {
		// tao 1 bien de luu tong chi phi, ban dau bang 0
		double gesamtkosten = 0.0;
		
		for (Protokolleintrag p : getEinträgeNachJahr(jahr)) {
			// Wiederverwendbarkeit: kha nang tai su dung lai code. dau ! co nghia la phu dinh
			if (!p.isFehlerhaft()) {
				// tuong duong voi gesamtkosten = gesamtkosten + p.berechneArbeitskosten
				gesamtkosten += p.berechneArbeitskosten();
			}
		}
		return gesamtkosten;
	}
	}
