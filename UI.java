public class UI {
    public static int askForId(String prompt, int min, int max) {
        String[] options = new String[max - min + 1];
        for (int i = 0; i < options.length; i++) {
            options[i] = Integer.toString(min + i);
        }
        String res = Screen.askForSelection(prompt, options);
        if (res == null)
            return 0;
        try {
            int v = Integer.parseInt(res.trim());
            return v;
        } catch (NumberFormatException e) {
            System.out.println("Answer must be a number");
            return 0;
        }
    }

    public static int askForChoiceIndex(String prompt, String[] options) {
        if (options == null || options.length == 0)
            return 0;
        String res = Screen.askForSelection(prompt, options);
        if (res == null)
            return 0;
        // match exact option first
        for (int i = 0; i < options.length; i++) {
            if (options[i].equals(res))
                return i;
        }
        // fallback: try parse numeric input
        try {
            int v = Integer.parseInt(res.trim());
            if (v >= 1 && v <= options.length)
                return v;
        } catch (NumberFormatException e) {
            System.out.println("Answer must be a number or one of the provided options");
        }
        return 0;
    }
}
