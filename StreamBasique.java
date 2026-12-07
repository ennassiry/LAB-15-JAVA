package Calculater;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamBasique {
    public static void main(String[] args) {
        List<Integer> nombres = Arrays.asList(9,4,6,2,8,3,6,41,0,3,24);
        
        // Filtrer les pairs, les doubler, et collecter
        List<Integer> resultat = nombres.stream()
            .filter(n -> n % 2 == 0)
            .map(n -> n * 2)
            .collect(Collectors.toList());
        
        System.out.println("Résultat : " + resultat);
    }
}