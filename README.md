package lager;
// Repräsentiert ein Ersatzteil oder Verbrauchsmaterial im Lager

public class Material {
	
private String artikelnummer;
private String bezeichnung;
private String einheit;
private int bestand;
private int mindestbestand;
private int bestellmenge;
private double preis;
private String lieferant;

// artikelnummer bsp. EN15263637
// bezeichnung bsp. Getriebeöl 112
//einheit bsp. Liter oder Stück
// bestand bsp 50, ergänzt sich mit einheit dann zu bsp 50L
// mindestbestand ist der Wert an dem uns das System auffordert nachzubestellen
// bestellmenge ist die vorgeschlagene Bestellmenge bsp. 70
// preis pro Stück oder Liter in Euro
// lieferant bsp. Elektro Klein GmbH

public Material(String artikelnummer, String bezeichnung, String einheit, int bestand, int mindestbestand, int bestellmenge, double preis, String lieferant ) {
	this.artikelnummer = artikelnummer ;
	this.bezeichnung = bezeichnung ;
	this.einheit = einheit ;
	this.bestand = bestand ;
	this.mindestbestand = mindestbestand ;
	this.bestellmenge = bestellmenge ;
	this.preis = preis ;
	this.lieferant = lieferant ;
}
	
// Zieht ein oder mehrere verbrauchte Materialien vom Bestand ab
// Bestand darf micht negativ werden, sonst Fehler

public boolean reduziereBestand(int menge) {
	if (menge <= 0 || menge > this.bestand ) {
		this.bestand -= menge ;
		return true ;
	}
}
	
// Erhöht den Bestand
public void erhöheBestand(int menge) {
	if (menge > 0 ) {
		this.bestand += menge ;
	}
}

// Prüft ob Bestand unter Mindestbestand ist
// Positive Rückgabe falls es so ist, sonst Fehler

public boolean istUnterMindestbestand() {
	return this.bestand < this.mindestbestand ;
}

// Kurzer Hinweistext zum Materialtyp ( wird in Unterklassen überschrieben)

public String getTypInfo() {
	return "Allgemeines Material" ;
}

public String getArtikelnummer() {
	return artikelnummer ;
}

public String getBezeichnung() {
	return bezeichnung;
}

public String getEinheit() {
	return einheit ;
}

public int getBestand() {
	return bestand ;
}
	
public double getPreis() {
	return preis ;
}
	
	public String getLieferant() {
		return lieferant ;
	}
	}
	
	
	
	
	
