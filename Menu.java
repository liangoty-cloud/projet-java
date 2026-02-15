public class Menu {
    private Recette[] recettes;

    public Menu(Recette[] recettes) {
        this.recettes = recettes;
    }

    public int getRecettesNb() {
        return recettes.length;
    }

    public Recette[] getRecettes() {
        return this.recettes;
    }

    public String[] getRecettesNom() {
        String[] noms = new String[recettes.length];
        for (int i = 0; i < recettes.length; i++) {
            noms[i] = recettes[i].getNom();
        }
        return noms;
    }

    public void afficherRecettes() {
        for (int i = 0; i < this.recettes.length; i++) {
            System.out.println((i + 1) + ". " + recettes[i].getNom());
        }
    }

    public void precisionRecette(String nom) {
        for (Recette r : recettes) {
            if (r.getNom().equalsIgnoreCase(nom)) {
                System.out.println("\nRecette: " + r.getNom());
                System.out.println("\nIngredients:");
                Aliment[] ingredients = r.getIngredients();
                int[] nbIngredients = r.getNbIngredients();

                int calories = 0;
                int proteine = 0;
                double prix = 0.0;

                for (int i = 0; i < ingredients.length; i++) {
                    int doseInit = 1;
                    if (!(ingredients[i].getUnite().equalsIgnoreCase("u"))) {
                        doseInit = 100;
                    }
                    calories += ingredients[i].getCalories() * nbIngredients[i] / doseInit;
                    proteine += ingredients[i].getProteine() * nbIngredients[i] / doseInit;

                    double prixInit = 1.0;
                    if (!(ingredients[i].getUnite().equalsIgnoreCase("u"))) {
                        prixInit = 100.0;
                    }
                    prix += ingredients[i].getPrix() * nbIngredients[i] / prixInit;

                    System.out.println(
                            "- " + ingredients[i].getNom() + ": " + nbIngredients[i] + ingredients[i].getUnite());
                }
                System.out.println("\nCalories : " + calories);
                System.out.println("Proteines: " + proteine);
                System.out.println("Prix de la recette : " + String.format("%.2f", prix));
                System.out.println(r.getInstructions());
                return;
            }
        }
        System.out.println("Recette non trouvee.");
    }
}