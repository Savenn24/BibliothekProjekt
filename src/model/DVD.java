package model;

import interfaces.Ausleihbar;
import interfaces.Bewertbar;

public class DVD extends Bibliothek implements Ausleihbar, Bewertbar {
    private int spieldauer;
    private int bewertung;
    private String ausleiher;

    public DVD(String titel, String autorVerlag, int erscheinungsjahr, int spieldauer){
        super(titel,autorVerlag,erscheinungsjahr);
        this.spieldauer = spieldauer;
        this.bewertung = 0;
        this.ausleiher = null;
    }

    @Override
    public void ausleihen(String ausleiher){
        if (!isIstAusgeliehen()) {
            System.out.println("Die DVD '" + getTitel() + "' wurde an " + ausleiher + " ausgeliehen.");
        } else {
            System.out.println("Die DVD '" + getTitel() + "' ist bereits ausgeliehen!");
        }
    }

    @Override
    public void zurueckgeben(){
        if (isIstAusgeliehen()) {
            System.out.println("Die DVD '" + getTitel() + "' wurde zurückgegeben.");
        } else {
            System.out.println("Die DVD '" + getTitel() + "' ist nicht ausgeliehen!");
        }
    }

    @Override
    public boolean istAusgeliehen(){ return isIstAusgeliehen(); }

    @Override
    public void bewerten(int sterne){
        if (sterne >= 1 && sterne <= 5){
            this.bewertung = sterne;
            System.out.println("Die DVD '" + getTitel() + "' wurde mit " + sterne + " Sterne bewertet.");
        } else {
            System.out.println("Bewertung muss zwischen 1 und 5 liegen!");
        }
    }

    @Override
    public double getBewertung(){ return bewertung; }

    public int getSpieldauer(){ return spieldauer; }
    public void setSpieldauer(int spieldauer) { this.spieldauer = spieldauer; }

    @Override
    public void anzeigen(){
        super.anzeigen();
        System.out.println("Spieldauer: " + spieldauer + " Minuten.");
        System.out.println("Bewertung: " + (bewertung > 0 ? " Sterne" : "Nicht bewertet"));
        if (isIstAusgeliehen()){
            System.out.println("Ausgeliehen an: " + ausleiher);
        }
    }
}
