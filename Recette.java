public class Recette {
    private String nom;
    private Aliment[] ingredients;
    private int[] nbIngredients;
    private String instructions;

    public Recette(String nom, Aliment[] ingredients, int[] nbIngredients, String instructions) {
        this.nom = nom;
        this.ingredients = ingredients;
        this.nbIngredients = nbIngredients;
        this.instructions = instructions;
    }

    public String getNom() {
        return nom;
    }

    public Aliment[] getIngredients() {
        return ingredients;
    }

    public int[] getNbIngredients() {
        return nbIngredients;
    }

    public String getInstructions() {
        return instructions;
    }

}

class entree extends Recette {
    public entree(String nom, Aliment[] ingredients, int[] nbIngredients, String instructions) {
        super(nom, ingredients, nbIngredients, instructions);
    }

    @Override
    public String getInstructions() {
        String n = super.getNom();
        String i = super.getInstructions();
        System.out.println("\nInstructions de l'entree " + n + " :");
        return i;
    }

}

class plat extends Recette {
    public plat(String nom, Aliment[] ingredients, int[] nbIngredients, String instructions) {
        super(nom, ingredients, nbIngredients, instructions);
    }

    @Override
    public String getInstructions() {
        String n = super.getNom();
        String i = super.getInstructions();
        System.out.println("\nInstructions du plat " + n + " :");
        return i;
    }
}

class dessert extends Recette {
    public dessert(String nom, Aliment[] ingredients, int[] nbIngredients, String instructions) {
        super(nom, ingredients, nbIngredients, instructions);
    }

    @Override
    public String getInstructions() {
        String n = super.getNom();
        String i = super.getInstructions();
        System.out.println("\nInstructions du dessert " + n + " :");
        return i;
    }
}
