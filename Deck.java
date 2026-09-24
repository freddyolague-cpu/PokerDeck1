import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Deck {

    // Dos atributos pertenecientes al Collection Framework
    private List<Card> deck;
    private List<Card> cardsRemoved;

    public Deck() {
        deck = new ArrayList<>();
        cardsRemoved = new ArrayList<>();
        initializeDeck();
    }

    // Inicializa las 52 cartas del deck
    private void initializeDeck() {

        String[] palos = {
            "Treboles",
            "Corazones",
            "Picas",
            "Diamantes"
        };

        String[] valores = {
            "2", "3", "4", "5", "6", "7", "8", "9",
            "10", "A", "J", "Q", "K"
        };

        for (String palo : palos) {

            String color;

            if (palo.equals("Corazones") || palo.equals("Diamantes")) {
                color = "Rojo";
            } else {
                color = "Negro";
            }

            for (String valor : valores) {
                deck.add(new Card(palo, color, valor));
            }
        }
    }

    // Mezcla el deck
    public void shuffle() {
        Collections.shuffle(deck);
        System.out.println("Se mezcló el Deck.");
    }

    // Muestra y elimina la primera carta
    public void head() {

        if (deck.isEmpty()) {
            System.out.println("No quedan cartas en el deck.");
            return;
        }

        Card card = deck.remove(0);
        cardsRemoved.add(card);

        System.out.println(card);
        System.out.println("Quedan " + deck.size() + " cartas en deck");
    }

    // Selecciona y elimina una carta al azar
    public void pick() {

        if (deck.isEmpty()) {
            System.out.println("No quedan cartas en el deck.");
            return;
        }

        Random random = new Random();
        int index = random.nextInt(deck.size());

        Card card = deck.remove(index);
        cardsRemoved.add(card);

        System.out.println(card);
        System.out.println("Quedan " + deck.size() + " cartas en deck");
    }

    // Regresa una mano de cinco cartas
    public Card[] hand() {

        if (deck.size() < 5) {
            System.out.println("No hay suficientes cartas para repartir una mano.");
            return new Card[0];
        }

        Card[] hand = new Card[5];

        for (int i = 0; i < 5; i++) {
            Card card = deck.remove(0);
            cardsRemoved.add(card);
            hand[i] = card;

            System.out.println(card);
        }

        System.out.println("Quedan " + deck.size() + " cartas en deck");

        return hand;
    }
}
