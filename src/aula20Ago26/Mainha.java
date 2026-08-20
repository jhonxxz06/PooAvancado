package aula20Ago26;

import java.util.ArrayList;

public class Mainha {

    public static void main(String[] args) {

        OrderController o = new OrderController();

        o.addItem("Batata", 10.00);
        o.addItem("Barata", 11.00);
        o.addItem("Banana", 12.00);
        o.addItem("Beringela",00.00);

        double tot = o.getTotal();

        System.out.println("O total de preços é: " + tot);

    }

};
