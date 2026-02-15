public class Aliment {
    private String nom;
    private int calories; // aux 100g
    private double prix; // aux 100g
    private String unite;
    private int proteine;

    public Aliment(String nom, int calories, double prix, String unite, int proteine) {
        this.nom = nom;
        this.calories = calories;
        this.prix = prix;
        this.unite = unite;
        this.proteine = proteine;

    }

    public String getNom() {
        return nom;
    }

    public int getCalories() {
        return calories;
    }

    public double getPrix() {
        return prix;
    }

    public String getUnite() {
        return unite;
    }

    public int getProteine() {
        return proteine;
    }
}