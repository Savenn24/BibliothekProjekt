package interfaces;

// Interface zum Bewerten der Medien

public interface Bewertbar {
    // Methode zum Bewerten eines Medium (1 - 5)
    void bewerten(int sterne);
    // Methode zum Abrufen der aktuellen Bewertung
    double getBewertung();
}
