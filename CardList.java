import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

class Card implements Comparable<Card> {
    String id;
    String name;
    String rank;
    int lastPrice;

    //constructor
    public Card(String id, String name, String rank, int lastPrice) {
        this.id = id; //
        this.name = name;
        this.rank = rank; //com, uncom
        this.lastPrice = lastPrice;
    }
    private int getRankNum() {
        String r = rank.toUpperCase().trim();
        if (r.equals("UNIQUE")) return 4;
        if (r.equals("RARE")) return 3;
        if (r.equals("UNCOMMON")) return 2;
        return 1; // common
    }

    @Override
    public int compareTo(Card other) {

        int res = Integer.compare(other.getRankNum(), this.getRankNum());// Sort rank by largest number first
        if (res != 0) return res;

        res = this.name.compareToIgnoreCase(other.name);
        if (res != 0) return res; //rank by name

        return this.id.compareTo(other.id); // rank by id
    }

    public String toString() {
        return "Card ID: " + id + ", Name: " + name + ", Rank: " + rank + ", Price: " + lastPrice;
    }
}



public class CardList {

    public static List<Card> readCards(BufferedReader in) throws IOException {
        List<Card> cards = new ArrayList<>();
        String line;

        while ((line = in.readLine()) != null) {
            if (line.equals("OK")) {
                break;
            }

            if (line.equals("CARD")) {
                // card details
                String id = in.readLine();
                String name = in.readLine();
                String rank = in.readLine();
                String priceStr = in.readLine();
                int price = 0;
                try {
                    price = Integer.parseInt(priceStr);
                } catch (NumberFormatException e) {
                    System.err.println("Invalid price format for the card #" + id); // error handling for price
                }

                Card card = new Card(id, name, rank, price);
                cards.add(card);
            } else {
                // error handling for cards
                System.err.println("Unexpected line while reading cards: " + line);
            }
        }

        return cards;
    }

    public static List<Card> requestCards(PrintWriter out, BufferedReader in) throws IOException {
        out.println("CARDS");
        return readCards(in);
    }
}
