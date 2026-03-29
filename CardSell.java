import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

public class CardSell {


      // requests to sell a card ID and set a price
    public static boolean sell(PrintWriter out, BufferedReader in, String cardId, int price) throws IOException {
        out.println("SELL " + cardId + " " + price);
        out.flush();

        //  reads response from server
        String response = in.readLine();

        if (response != null) {
            response = response.trim();

            // returns true if the server says "OK"
            if (response.equalsIgnoreCase("OK")) {
                return true;
            } else if (response.equalsIgnoreCase("ERROR")) {
                System.err.println("Sale failed: You need to own the card and the ID has to be correct."); //error message
                return false;
            }
        }

        return false;
    }
}
