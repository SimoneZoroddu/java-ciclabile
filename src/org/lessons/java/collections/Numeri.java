package org.lessons.java.collections;

public class Numeri {

    private int[] elementi;
    private int indiceCorrente;

    public Numeri(int[] input) {
        this.elementi = new int[input.length];
        for (int i = 0; i < input.length; i++) {
            this.elementi[i] = input[i];
        }
        this.indiceCorrente = 0;
    }

    public Numeri() {
        this.elementi = new int[0];
        this.indiceCorrente = 0;
    }

    public int getElementoSuccessivo() {
        return elementi[indiceCorrente++];
    }

    public boolean hasAncoraElementi() {
        return indiceCorrente < elementi.length;
    }

    public void addElemento(int valore) {
        int[] nuovoArray = new int[elementi.length + 1];

        for (int i = 0; i < elementi.length; i++) {
            nuovoArray[i] = elementi[i];
        }

        nuovoArray[nuovoArray.length - 1] = valore;

        elementi = nuovoArray;
    }

}
