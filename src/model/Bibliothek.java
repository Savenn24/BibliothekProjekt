package model;

public abstract class Bibliothek {
    protected String titel;
    protected String autorVerlag;
    protected int erscheinungsjahr;
    private boolean istAusgeliehen;

    public Bibliothek(String titel, String autorVerlag, int erscheinungsjahr){
        this.titel = titel;
        this.autorVerlag = autorVerlag;
        this.erscheinungsjahr = erscheinungsjahr;
        this.istAusgeliehen = false;
    }

    // Öffentliche Getter-Methode
    public String getTitel() {
        return titel;
    }

    public String getAutorVerlag(){
        return autorVerlag;
    }

    public int getErscheinungsjahr(){
        return erscheinungsjahr;
    }

    public boolean isIstAusgeliehen(){
        return istAusgeliehen;
    }

    // Öffentliche Setter-Methode
    public void setTitel(String titel){
        this.titel = titel;
    }

    public  void setAutorVerlag(String autorVerlag){
        this.autorVerlag = autorVerlag;
    }

    public void setErscheinungsjahr(int erscheinungsjahr){
        this.erscheinungsjahr = erscheinungsjahr;
    }

    public void anzeigen(){
        System.out.println(("Titel: " + titel));
        System.out.println("Autor/Verlag: " + autorVerlag);
        System.out.println("Erscheinungsjahr: " + erscheinungsjahr);
        System.out.println("Ausgeliehen: " + (istAusgeliehen ? "ja" : "Nein"));
    }
}
