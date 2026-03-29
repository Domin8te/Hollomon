import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class ReadyCards {

   //sends offers
    public static List<Card> requestOffers(PrintWriter out, BufferedReader in) throws IOException {

        out.println("OFFERS");
        out.flush();

        List<Card> offers = new ArrayList<>();
        String line;

        // reads lines until ok is found
        while ((line = in.readLine()) != null) {
            line = line.trim();

            if (line.equalsIgnoreCase("OK")) {
                break;
            }

            // if server requests for cards, details are sent
            if (line.equalsIgnoreCase("CARD")) {
                String id = in.readLine();
                String name = in.readLine();
                String rank = in.readLine();
                String priceStr = in.readLine();

                int price = 0;
                try {
                    if (priceStr != null) {
                        price = Integer.parseInt(priceStr.trim());
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Invalid price format: " + id);
                }

                // new card is made from card class
                offers.add(new Card(id, name, rank, price));
            }
        }

        return offers;
    }
}
