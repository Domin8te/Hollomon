import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;
import java.util.Scanner;
import java.io.IOException;
import java.util.Collections;


public class main {
            //connect to server and login
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String serverAddress = "netsrv.cim.rhul.ac.uk"; //server conenction details
        int serverPort = 1812;

        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        if (username.isEmpty()) {
            System.err.println("Username cannot be empty. Exiting.");
            return;
        }

        System.out.print("Password: ");
        String password = scanner.nextLine().trim();
        if (password.isEmpty()) {
            System.err.println("Password cannot be empty. Exiting.");
            return;
        }
                    //sockets
        try (Socket socket = new Socket(serverAddress, serverPort);
             PrintWriter out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            // login creds sent to output
            out.println(username.toLowerCase());
            out.println(password);

            String responseLine;
            boolean loginSuccess = false;

            //authentication
            while ((responseLine = in.readLine()) != null) {
                System.out.println("Server: " + responseLine);
                String lowerResp = responseLine.toLowerCase();
                if (lowerResp.contains("welcome") || lowerResp.contains("success")) {
                    loginSuccess = true;
                    break;
                } else if (lowerResp.contains("fail") || lowerResp.contains("error") || lowerResp.contains("invalid")) {
                    System.err.println("Login failed: " + responseLine);
                    return;
                }
            }

            if (!loginSuccess) {
                System.err.println("Login failed: Try again");
                return;
            }

            System.out.println("Login successful!");

            boolean exit = false;
            while (!exit) {
                Thread.sleep(100);
                //flushing input buffer to ignore previous server messages
                while (in.ready()) {
                    in.readLine();
                }
                    //menu + choice
                System.out.println("\nUser Menu:");
                System.out.println("1. list my cards");
                System.out.println("2. show my credits");
                System.out.println("3. list available cards");
                System.out.println("4. buy card");
                System.out.println("5. sell card");
                System.out.println("6. auto-trading [optional]");
                System.out.println("7. exit");
                System.out.print("Please enter your choice: ");

                String choice = scanner.nextLine();

                switch (choice) {
                    case "1":
                        System.out.println("Opening your card inventory.");
                        List<Card> cards = CardList.requestCards(out, in);
                        if (cards != null) {
                            Collections.sort(cards); //card sorting
                            System.out.println("Your cards:");
                            for (Card c : cards) {
                                System.out.println(c);
                            }
                        }
                        break;
                    case "2":
                        System.out.println("Showing credits.");
                        int credits = CreditFetcher.requestCredits(out, in);
                        if (credits >= 0) {
                            System.out.println("Your current credits: " + credits);
                        } else {
                            System.out.println("Failed to retrieve credits.");
                        }
                        break;
                    case "3":
                        System.out.println("Fetching cards on sale.");
                        List<Card> marketCards = ReadyCards.requestOffers(out, in);
                        if (marketCards.isEmpty()) {
                            System.out.println("No cards available for sale at this time.");
                        } else {
                            Collections.sort(marketCards); //card sorting
                            System.out.println("Available cards to buy:");
                            for (Card c : marketCards) {
                                System.out.println(c);
                            }
                        }
                        break;
                    case "4":
                        System.out.print("Enter the ID of the card you want to purchase: ");
                        String idToBuy = scanner.nextLine().trim();

                        if (!idToBuy.isEmpty()) {
                            try {
                                boolean success = CardBuy.purchase(out, in, idToBuy);
                                if (success) {
                                    System.out.println("Card #" + idToBuy + " has been added to your inventory.");
                                } else {
                                    System.out.println("Could not buy card #" + idToBuy + ".");
                                }
                            } catch (IOException e) {
                                System.err.println("Communication error during purchase: " + e.getMessage());
                            }
                        } else {
                            System.out.println("Card ID cannot be empty.");
                        }
                        break;

                    case "5":
                        System.out.print("Enter the ID of the card you want to sell: ");
                        String idSell = scanner.nextLine().trim();

                        System.out.print("Enter the price you want to sell it at (credits): ");
                        String priceInput = scanner.nextLine().trim();

                        if (!idSell.isEmpty() && !priceInput.isEmpty()) {
                            try {
                                int price = Integer.parseInt(priceInput);
                                boolean success = CardSell.sell(out, in, idSell, price);

                                if (success) {
                                    System.out.println("Card #" + idSell + " is now for sale at " + price + " credits.");
                                } else {
                                    System.out.println("Card #" + idSell + " is not for sale.");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid price. Enter a whole number.");
                            } catch (IOException e) {
                                System.err.println("Error during sale: " + e.getMessage());
                            }
                        } else {
                            System.out.println("Card ID and Price cannot be empty.");
                        }
                        break;

                    case "6":
                        System.out.println("Auto-trading feature not available.");
                        break;
                    case "7":
                        System.out.println("Exiting.");
                        exit = true;
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
