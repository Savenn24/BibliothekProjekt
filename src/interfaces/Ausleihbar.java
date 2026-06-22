package interfaces;
// Interface für Medien die ausgeliehen werden können

public interface Ausleihbar {
    // Methode zum Ausleihen eines Mediums
    void ausleihen(String ausleiher);

    // Methode zum Zurückgeben eines Mediums
    void zurueckgeben();

    // Methode, die true zurückgibt, wenn das Medium ausgeliehen ist
    boolean istAusgeliehen();
}

