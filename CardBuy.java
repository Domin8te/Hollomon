import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

public class CardBuy {

    // requests to buy a card ID
    public static boolean purchase(PrintWriter out, BufferedReader in, String cardId) throws IOException {
        out.println("BUY " + cardId);
        out.flush();

        // reads servers response
        String response = in.readLine();

        if (response != null) {
            response = response.trim(); //rids of whitespace

            // returns true if server says ok
            if (response.equalsIgnoreCase("OK")) {
                return true;
            } else if (response.equalsIgnoreCase("ERROR")) {
                System.err.println("Purchase failed: An error has occurred.");
                return false;
            }
        }

        return false;
    }
}
