package model;

import interfaces.Ausleihbar;

public class Zeitschrift extends Bibliothek implements Ausleihbar{
    private int ausgabeNummer;
    private String ausleiher;

    public Zeitschrift(String titel, String autorVerlag, int erscheinumgsjahr, int ausgabenummer){
        super(titel,autorVerlag,erscheinumgsjahr);
        this.ausgabeNummer = ausgabenummer;
        this.ausleiher = null;
    }

    @Override
    public void ausleihen(String ausleiher){
        if(!isIstAusgeliehen()){
            System.out.println("Die Zeitschrift '" + getTitel() + "' wurde an " + ausleiher + " ausgeliehen.");
        } else {
            System.out.println("Die Zeitschrift '" + getTitel() + "' ist bereits ausgeliehen!");
        }
    }

    @Override
    public void zurueckgeben(){
        if (isIstAusgeliehen()){
            System.out.println("Die Zeitschrift '" + getTitel() + "' wurde zurückgegeben.");
        } else {
            System.out.println("Die Zeitschrift '" + getTitel() + "' ist nicht ausgeliehen!");
        }
    }

    @Override
    public boolean istAusgeliehen(){ return isIstAusgeliehen(); }

    public int getAusgabeNummer(){ return ausgabeNummer; }
    public void setAusgabeNummer(int ausgabeNummer){ this.ausgabeNummer = ausgabeNummer; }

    @Override
    public void anzeigen(){
        super.anzeigen();
        System.out.println("Ausgabe-Nummer: " + ausgabeNummer);
        if (isIstAusgeliehen()){
            System.out.println("Ausgeliehen an: " + ausleiher);
        }
    }
}
