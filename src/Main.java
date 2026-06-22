import model.Bibliothek;
import model.Buch;
import model.Zeitschrift;

import javax.xml.transform.Source;

public class Main {
    public static void main(String[] args) {

        // Medien erstellen
        System.out.println("\n====== Medien erstellen ======\n");

        model.Buch buch1 = new model.Buch("Der kleine Prinz", "Antoine de Saint-Exuperý",
                1943, 96);
        model.Buch buch2 = new model.Buch("1000 und ein Nacht", "Grimm", 1980, 500);


        model.Zeitschrift zeitS1 = new model.Zeitschrift("National Geographics", "National Geographics Society",
                2026,6);
        model.Zeitschrift zeitS2 = new model.Zeitschrift("Lucky Luke", "Keine Ahnung",
                1977,40);

        model.DVD dvd1 = new model.DVD("Matrix", "MGM", 1999, 190);
        model.DVD dvd2 = new model.DVD("Das Boot", "Münchner Filmstudios", 1981, 200);

        // Speicherung aller Medien in einem Array (Polymorphie: alle sind vom Typ 'Bibliothek')
        model.Bibliothek[] medien = {
                buch1,
                buch2,
                zeitS1,
                zeitS2,
                dvd1,
                dvd2
        };

        // Medien anzeigen
        System.out.println("\n====== Medien anzeigen ======\n");
        for (int i = 0; i < medien.length; i++){
            medien[i].anzeigen();
            System.out.println("--------------------------------");
        }

        // Medien ausleihen
        System.out.println("\n====== Medien ausleihen ======\n");
        for (int i = 0; i < medien.length; i++){
            /*instanceof ist ein Java-Operator (keine Methode), der zur Laufzeit überprüft,
             * ob ein Objekt eien Instanz einer bestimmten Klasse oder eines Interfaces ist.
             * Es ist ein Sprachfaeture von Java und gehört zu Java-Sprachspezifikation.
             * Es ist keine Methode aus einer Bibliothek, sondern ein eingebauter Operator.
             *
             * Sytax: 'opjekt instanceof KlasseOderInterfaces'
             * Rückgabewert: 'true' wenn Objekt eine Instanz der Klasse/des Interface ist,
             * 'false' sonst was anderes.
             *
             * Beispiel bei uns:
             * if (buch1 instanteof model.Buch){......}
             * Warum wird es hier verwendet?
             * In unserem Projekt implementieren NICHT ALLE Medien das 'Ausleihbar'- Interface.
             * instanteof prüft zur Laufzeit, ob ein Medium das 'Ausleihbar'-Interface implementiert.
             * Nur wenn das Medium ausleihbar ist, wird die 'ausleihbar()'-Methode aufgerufen.
             * Nach der Prüfung kann das Objekt sicher in den Interfacetyp gecastet werden:
             * interface.Ausleihbar ausleihbarMedium = (interface.Ausleihbar) medien[i];
             * */

            if (medien[i] instanceof interfaces.Ausleihbar){ // Prüfung
                // Sicheres Caten zum Interfacetyp
                interfaces.Ausleihbar ausleihbarMedium = (interfaces.Ausleihbar) medien[i];
                ausleihbarMedium.ausleihen("Fred-Anton Caramante");
            }
        }

        System.out.println("\n======= Medien nach ausleihen anzeigen ======\n");
        for (int i = 0; i < medien.length; i++){
            medien[i].anzeigen();
            System.out.println("----------------------------------------------");
        }

        // Bewertung
        System.out.println("\n======= Bewertung hinzufügen ======\n");
        if (buch1 instanceof interfaces.Bewertbar){
            interfaces.Bewertbar bewertbaresBuch = (interfaces.Bewertbar) buch1;
            bewertbaresBuch.bewerten(5);
        }

    }
}
