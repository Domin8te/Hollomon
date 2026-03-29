import java.io.BufferedReader;
import java.io.PrintWriter;

public class CreditFetcher {

    public static int requestCredits(PrintWriter out, BufferedReader in) throws Exception {

        out.println("CREDITS");
        out.flush();

        String line;
        String creditsLine = null;

        // loop till OK
        while ((line = in.readLine()) != null) {
            line = line.trim(); // clear whitespace


            if (line.equalsIgnoreCase("OK")) {
                break;
            }

            if (creditsLine == null && !line.isEmpty()) {
                creditsLine = line;
            }
        }

        if (creditsLine == null) {
            System.err.println("No credits amount received before 'OK' or stream end.");
            return -1;
        }

        try {
            return Integer.parseInt(creditsLine);
        } catch (NumberFormatException e) {
            System.err.println("Invalid credit format: '" + creditsLine + "'.");
            return -1;
        }
    }
}