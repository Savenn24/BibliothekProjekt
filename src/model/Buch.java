package model;

import interfaces.Ausleihbar;
import interfaces.Bewertbar;

public class Buch extends Bibliothek implements Ausleihbar, Bewertbar {
    private int seitenzahl;
    private int bewertung;
    private String ausleiher;

    public Buch(String titel, String autorVerlag, int erscheinungjahr, int seitenzahl) {
        super(titel, autorVerlag, erscheinungjahr);
        this.seitenzahl = seitenzahl;
        this.bewertung = 0;
        this.ausleiher = null;
    }

    @Override
    public void ausleihen(String ausleiher) {
        if (!isIstAusgeliehen()) { // Verwendung der Getter-Methode
            /*
             * Direkte Zuweisung des privaten Attribut ist hier nicht nötig,
             * da die Elternklasse keine Setter-Methode hat.
             * Stattdessen nutzen wir die Logik Elternklasse.
             * In einer realen Anwendung würde man das Attribut schützen oder
             * eine protectet-Methode bereitstellen.
             * Hier simulieren wir das Verhalten druch die öffentlcihe Methode.*/
            System.out.println("Das Buch '" + getTitel() + "' wurde an" + ausleiher + "ausgeliehen.");
        } else {
            System.out.println("Das Buch '" + getTitel() + "' ist bereits ausgeliehen!");
        }
    }

    @Override
    public void zurueckgeben() {
        if (isIstAusgeliehen()) {
            System.out.println("Das Buch '" + getTitel() + "' wurde zurückgegeben.");
        } else {
            System.out.println("Das buch '" + getTitel() + "' ist nicht ausgeliehen");
        }
    }

    @Override
    public boolean istAusgeliehen() {
        return isIstAusgeliehen();
    }

    @Override
    public void bewerten(int sterne){
        if (sterne <= 1 && sterne <= 5) {
            this.bewertung = sterne;
            System.out.println("Das Buch '" + getTitel() + "' wurde mit " + sterne + " Sterne bewertet.");
        } else {
            System.out.println("Die Bewertung muss zwischen 1 und 5 liegen.");
        }
    }

    @Override
    public double getBewertung(){ return bewertung; }

    public int getSeitenzahl(){ return seitenzahl; }
    public void setSeitenzahl(int seitenzahl){ this.seitenzahl = seitenzahl; }

    @Override
    public void anzeigen() {
        super.anzeigen();
        System.out.println("Seitenanzahl: " + seitenzahl);
        System.out.println("Bewertung: " + (bewertung > 0 ? bewertung + " Sterne" : "Nicht bewertet"));
        if (isIstAusgeliehen()){
            System.out.println("Ausgeleihen an: " + ausleiher);
        }
    }
}
