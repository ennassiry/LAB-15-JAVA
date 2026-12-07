
package Calculater;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class ReferencesMethodes {

    public static void main(String[] args) {

        List<String> noms = Arrays.asList("Alice", "Bob", "Charlie");

        // 1. Référence à une méthode d'instance d'un objet arbitraire
        Function<String, Integer> longueur = String::length;

        System.out.println("Longueur de Alice : " + longueur.apply("Alice"));

        // 2. Référence à une méthode d'instance d'un objet particulier
        String exemple = "Bonjour";

        Function<String, String> upper = String::toUpperCase;

        System.out.println("Uppercase : " + upper.apply(exemple));

        // 3. Référence à un constructeur
        Function<String, StringBuilder> stringBuilder = StringBuilder::new;

        System.out.println("SB : " + stringBuilder.apply(exemple));

    }
}
