package org.lessons.java.collections;

public class Main {

    public static void main(String[] args) {

        Numeri arrayNumeri = new Numeri(new int[] { 10, 20, 30 });

        while (arrayNumeri.hasAncoraElementi()) {
            System.out.println(arrayNumeri.getElementoSuccessivo());
            System.out.println(arrayNumeri.hasAncoraElementi());
        }

        arrayNumeri.addElemento(40);
        arrayNumeri.addElemento(50);

        while (arrayNumeri.hasAncoraElementi()) {
            System.out.println(arrayNumeri.getElementoSuccessivo());
            System.out.println(arrayNumeri.hasAncoraElementi());
        }

        Numeri arraNumeri2 = new Numeri();

        arraNumeri2.addElemento(120);
        arraNumeri2.addElemento(121);
        arraNumeri2.addElemento(122);

        while (arraNumeri2.hasAncoraElementi()) {
            System.out.println(arraNumeri2.getElementoSuccessivo());
            System.out.println(arraNumeri2.hasAncoraElementi());
        }
    }

}
