import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        // initialisation des listes liees aux aliments
        String[][] liste_A;

        // Lecture des fichiers
        Fichier fichier_aliments = new Fichier("aliments.txt");
        try {
            liste_A = fichier_aliments.splitString();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Erreur lors de la lecture du fichier aliments.txt");
            return;
        }

        // calories et prix pour 100g ou unite
        String[] nom_A = new String[liste_A.length];
        int[] calories_A = new int[liste_A.length];
        int[] proteines_A = new int[liste_A.length];
        double[] prix_A = new double[liste_A.length];
        String[] unite_A = new String[liste_A.length];

        for (int i = 0; i < liste_A.length; i++) {
            nom_A[i] = liste_A[i][0];
            unite_A[i] = liste_A[i][3];
            int temp1 = IntInput(liste_A[i][1], 0, 1000);
            if (temp1 != -1) {
                calories_A[i] = temp1;
            } else {
                System.out.println("Erreur dans le fichier aliments.txt (colonne calorie)");
                return;
            }

            int temp2 = IntInput(liste_A[i][4], 0, 1000);
            if (temp2 != -1) {
                proteines_A[i] = temp2;
            } else {
                System.out.println("Erreur dans le fichier aliments.txt (colonne proteine)");
                return;
            }

            double temp3 = DoInput(liste_A[i][2]);
            if (temp3 != -1.0) {
                prix_A[i] = temp3;
            } else {
                System.out.println("Erreur dans le fichier aliments.txt (colonne prix)");
                return;
            }
        }

        // Creation d'une liste d'aliments
        Aliment[] aliments = new Aliment[liste_A.length];
        for (int i = 0; i < liste_A.length; i++) {
            aliments[i] = new Aliment(nom_A[i], calories_A[i], prix_A[i], unite_A[i], proteines_A[i]);
        }

        String[][] lignes;

        Fichier fichier_recettes = new Fichier("recettes.txt");

        try {
            lignes = fichier_recettes.splitString();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Erreur lors de la lecture de recettes.txt");
            return;
        }

        // initialisation des listes liees aux aliments
        String[] nomsRecettes = new String[(lignes.length + 2) / 5];
        String[][] Ingredients = new String[(lignes.length + 2) / 5][];
        int[][] nbIngredients = new int[(lignes.length + 2) / 5][];
        String[] instructions = new String[(lignes.length + 2) / 5];
        String[] typeRecette = new String[(lignes.length + 2) / 5];

        int len_entree = 0;
        int len_dessert = 0;
        int len_plat = 0;

        int count = 0;
        for (int i = 0; i < lignes.length; i += 5) {

            nomsRecettes[count] = lignes[i][0];
            typeRecette[count] = lignes[i][1];
            instructions[count] = lignes[i][2];

            Ingredients[count] = lignes[i + 1];

            int[] pre_list = new int[lignes[i + 2].length];

            for (int j = 0; j < lignes[i + 2].length; j++) {
                int temp = IntInput(lignes[i + 2][j], 0, 1000);
                if (temp != -1) {
                    pre_list[j] = temp;
                } else {
                    System.out.println("Erreur de donnees (quantites)");
                    return;
                }
            }
            nbIngredients[count] = pre_list;

            if (typeRecette[count].equalsIgnoreCase("entree")) {
                len_entree += 1;
            } else if (typeRecette[count].equalsIgnoreCase("plat")) {
                len_plat += 1;
            } else {
                len_dessert += 1;
            }

            count += 1;
        }

        // Creation des types de menus
        Recette[] recettes = new Recette[nomsRecettes.length];
        entree[] entrees = new entree[len_entree];
        int countE = 0;
        plat[] plats = new plat[len_plat];
        int countP = 0;
        dessert[] desserts = new dessert[len_dessert];
        int countD = 0;

        for (int i = 0; i < nomsRecettes.length; i++) {
            // Creation de la liste des ingredients pour chaque recette
            Aliment[] ingredientsRecette = new Aliment[Ingredients[i].length];
            for (int j = 0; j < Ingredients[i].length; j++) {
                // Recherche de l'aliment correspondant a l'ingredient
                for (Aliment a : aliments) {
                    if (a.getNom().equals(Ingredients[i][j])) {
                        ingredientsRecette[j] = a;
                        break;
                    }
                }
            }

            // Creation de la recette
            if (typeRecette[i].equalsIgnoreCase("entree")) {
                recettes[i] = new entree(nomsRecettes[i], ingredientsRecette, nbIngredients[i], instructions[i]);
                entrees[countE] = new entree(nomsRecettes[i], ingredientsRecette, nbIngredients[i], instructions[i]);
                countE += 1;
            } else if (typeRecette[i].equalsIgnoreCase("plat")) {
                recettes[i] = new plat(nomsRecettes[i], ingredientsRecette, nbIngredients[i], instructions[i]);
                plats[countP] = new plat(nomsRecettes[i], ingredientsRecette, nbIngredients[i], instructions[i]);
                countP += 1;
            } else {
                recettes[i] = new dessert(nomsRecettes[i], ingredientsRecette, nbIngredients[i], instructions[i]);
                desserts[countD] = new dessert(nomsRecettes[i], ingredientsRecette, nbIngredients[i], instructions[i]);
                countD += 1;
            }
        }

        Screen.init();
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Presenter les options (entree, plat, dessert)
        int input;
        while (true) {
            System.out.println("Bienvenue dans le gestionnaire de recettes !\nVoici les options disponibles :");
            String[] choix = { "Quitter", "Entrees", "Plats", "Desserts" };
            input = UI.askForChoiceIndex("Que voulez vous regarder ?", choix);
            System.out.println(" >>> " + choix[input]);
            if (input == -1) {
                continue;
            } else if (input == 0) {
                System.out.println("\nAu revoir !");
                return;
            } else {
                break;
            }
        }

        String[] choix;
        // Afficher les recettes selon le choix de l'utilisateur
        switch (input) {
            case 1:
                // seulement entrees
                Menu menuEntree = new Menu(entrees);
                choix = new String[menuEntree.getRecettesNom().length + 1];
                choix[0] = "Quitter";
                for (int i = 0; i < menuEntree.getRecettesNom().length; i++) {
                    choix[i + 1] = menuEntree.getRecettesNom()[i];
                }
                while (true) {
                    String[] buttons = new String[choix.length];
                    for (int j = 0; j < choix.length; j++) {
                        System.out.println(j + " - " + choix[j]);
                        buttons[j] = Integer.toString(j);
                    }
                    input = UI.askForChoiceIndex("Recettes disponibles :", buttons);
                    if (input == -1) {
                        // mauvais input
                        continue;
                    } else if (input == 0) {
                        // quit
                        System.out.println(">>> " + choix[input]);
                        System.out.println("\nAu revoir !");
                        return;
                    } else {
                        System.out.println(">>> " + choix[input]);
                        Recette[] recettesMenu = menuEntree.getRecettes();
                        // afficher recette
                        menuEntree.precisionRecette(recettesMenu[input - 1].getNom());
                        break;
                    }
                }
                break;

            case 2:
                // seulement plats
                Menu menuPlat = new Menu(plats);
                choix = new String[menuPlat.getRecettesNom().length + 1];
                choix[0] = "Quitter";
                for (int i = 0; i < menuPlat.getRecettesNom().length; i++) {
                    choix[i + 1] = menuPlat.getRecettesNom()[i];
                }
                while (true) {
                    String[] buttons = new String[choix.length];
                    for (int j = 0; j < choix.length; j++) {
                        System.out.println(j + " - " + choix[j]);
                        buttons[j] = Integer.toString(j);
                    }
                    input = UI.askForChoiceIndex("Recettes disponibles :", buttons);
                    if (input == -1) {
                        // mauvais input
                        continue;
                    } else if (input == 0) {
                        // quit
                        System.out.println(">>> " + choix[input]);
                        System.out.println("\nAu revoir !");
                        return;
                    } else {
                        System.out.println(">>> " + choix[input]);
                        Recette[] recettesMenu = menuPlat.getRecettes();
                        // afficher recette
                        menuPlat.precisionRecette(recettesMenu[input - 1].getNom());
                        break;
                    }
                }
                break;

            case 3:
                // seulement desserts
                Menu menuDessert = new Menu(desserts);
                choix = new String[menuDessert.getRecettesNom().length + 1];
                choix[0] = "Quitter";
                for (int i = 0; i < menuDessert.getRecettesNom().length; i++) {
                    choix[i + 1] = menuDessert.getRecettesNom()[i];
                }
                while (true) {
                    String[] buttons = new String[choix.length];
                    for (int j = 0; j < choix.length; j++) {
                        System.out.println(j + " - " + choix[j]);
                        buttons[j] = Integer.toString(j);
                    }
                    input = UI.askForChoiceIndex("Recettes disponibles :", buttons);
                    if (input == -1) {
                        // mauvais input
                        continue;
                    } else if (input == 0) {
                        // quit
                        System.out.println(">>> " + choix[input]);
                        System.out.println("\nAu revoir !");
                        break;
                    } else {
                        System.out.println(">>> " + choix[input]);
                        Recette[] recettesMenu = menuDessert.getRecettes();
                        // afficher recette
                        menuDessert.precisionRecette(recettesMenu[input - 1].getNom());
                        break;
                    }
                }
                break;

            default:
                break;
        }

    }

    // fonction pour verifier si l'input utilisateur est un entier (renvoie -1
    // sinon) entre min et max (renvoie -1 sinon)
    public static int IntInput(String Sinput, int min, int max) {
        int input;
        try {
            input = Integer.parseInt(Sinput);
            if (input >= min && input <= max) {
                return input;
            } else if (input == 0) {
                return 0;
            } else {
                System.out.println("\nEntree invalide (l'id depasse le maximum autoriser pour cet input).");
                return -1;
            }
        } catch (NumberFormatException e) {
            System.out.println("\nEntree invalide (Ce n'est pas un id).");
            return -1;
        }

    }

    // fonction pour verifier si Sinput est un double (renvoie -1 sinon)
    public static double DoInput(String Sinput) {
        double input;
        try {
            input = Double.parseDouble(Sinput);
            return input;
        } catch (NumberFormatException e) {
            System.out.println("Mauvais format");
            return -1.0;
        }
    }
}
