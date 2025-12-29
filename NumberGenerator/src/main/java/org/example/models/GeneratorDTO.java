package org.example.models;


// Toto je DTO trieda pre zber dát zadaných užívateľom z formulára
public class GeneratorDTO {
    // ATRIBÚTY
    private int minNumber;
    private int maxNumber;

    // KONŠTRUKTORY
    public GeneratorDTO() {}

    public GeneratorDTO(int minNumber, int maxNumber) {
        this.minNumber = minNumber;
        this.maxNumber = maxNumber;
    }

    // GETTERY A SETTERY
    public int getMinNumber() {
        return minNumber;
    }

    public void setMinNumber(int minNumber) {
        this.minNumber = minNumber;
    }

    public int getMaxNumber() {
        return maxNumber;
    }

    public void setMaxNumber(int maxNumber) {
        this.maxNumber = maxNumber;
    }
}
