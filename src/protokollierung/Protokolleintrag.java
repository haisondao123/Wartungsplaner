package protokollierung;

import java.time.LocalDate;

public class Protokolleintrag {
	
	//1. Attribute
	private ProtokollArt art;
	private LocalDate datum;
	private String techniker;
	private double dauerStunden;
	private double stundensatz;
	private String bemerkung;
	private boolean fehlerhaft;
	private String fehlergrund;
	
	//2. Konstruktor
	public Protokolleintrag(ProtokollArt art, LocalDate datum, String techniker, double dauerStunden, double stundensatz, String bemerkung) {
		//Validation
		if (dauerStunden <= 0) {
			throw new IllegalArgumentException(
					"Die Dauermuss größer als 0 sein.");
		}
		if (stundensatz < 0) {
			throw new IllegalArgumentException("Der Stundensatz darf nicht negavtiv sein");
		}
		if (techniker == null || techniker.isBlank()) {	
			throw new IllegalArgumentException(
					"Der Techniker darf nicht leer sein");
		}
		if (art == null) {
			throw new IllegalArgumentException(
					"Die Protokollart darf nicht null sein");
		}
		if (datum == null) {
			throw new IllegalArgumentException(
					"Das Datum darf nicht null sein");
		}
		this.art = art;
		this.datum = datum;
		this.techniker = techniker;
		this.dauerStunden = dauerStunden;
		this.stundensatz = stundensatz;
		this.bemerkung = bemerkung;
		this.fehlerhaft = false;
	}
		
	//3. Getter
		public ProtokollArt getArt() {
			return art;
		} LocalDate getDatum() {		
			return datum;
		}
		public String getTechniker() {
		    return techniker;
		}

		public double getDauerStunden() {
		    return dauerStunden;
		}

		public double getStundensatz() {
		    return stundensatz;
		}

		public String getBemerkung() {
		    return bemerkung;
		}

		public boolean isFehlerhaft() {
		    return fehlerhaft;
		}
		public String getFehlergrund() {
			return fehlergrund;
		}
		//4. Arbeitskosten
		public double berechneArbeitskosten() {
			return dauerStunden * stundensatz;
		}
		//5. Fehlerhafte Einträge
		public void alsFehlerhaftMarkieren(String grund) {
			this.fehlerhaft = true;
			this.fehlergrund = grund;
		}
}
