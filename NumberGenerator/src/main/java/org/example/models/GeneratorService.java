package org.example.models;

import org.springframework.stereotype.Service;

import java.util.Random;

// Táto trieda obsahuje logiku aplikácie
// V Springu ju označíme anotáciou @Service
@Service
public class GeneratorService {

    // ATRIBÚTY
    private Random random = new Random();

    public GeneratorService() {}

    // METÓDY
    public int generateNumber(GeneratorDTO generatorDTO) {
        // Najprv si získame z formulára minimálne a maximálne číslo
        int minNumber = generatorDTO.getMinNumber();
        int maxNumber = generatorDTO.getMaxNumber();

        // Zistíme, či prvé číslo nie je väčšie ako druhé
        if (minNumber > maxNumber) {
            throw new IllegalArgumentException("The first number cannot be " +
                    "greater than second number!!! Please, try again!");
        }
        // Ak je všetko ok, tak do premennej generatedNumber uložíme vygenerované číslo z užívateľom zadaného rozsahu
        // V zátvorke musíme pripočítať +1, inak nikdy nedosiahneme maximálne číslo
        // Na konci ešte musíme pripočítať minNumber, aby sme posunuli celý rozsah, kedže nextInt() defaultne generuje od 0 do čísla n v parametri

        int generatedNumber = random.nextInt(maxNumber - minNumber + 1) + minNumber;
        return generatedNumber;
    }
}
