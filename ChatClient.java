import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ChatClient {
    public static void main(String[] args) {
        String hostname = "localhost";
        int port = 5000;

        try (Socket socket = new Socket(hostname, port)) {
            System.out.println("Connected to the CODTECH Chat Server!");

            // Thread to listen for incoming messages from the server
            new Thread(new IncomingReader(socket)).start();

            // Main thread handles sending messages
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner scanner = new Scanner(System.in);
            
            System.out.print("Enter your name to join: ");
            String name = scanner.nextLine();

            while (scanner.hasNextLine()) {
                String msg = scanner.nextLine();
                out.println(name + ": " + msg);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class IncomingReader implements Runnable {
    private BufferedReader in;

    public IncomingReader(Socket socket) {
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        } catch (IOException e) { e.printStackTrace(); }
    }

    @Override
    public void run() {
        try {
            String serverMessage;
            while ((serverMessage = in.readLine()) != null) {
                System.out.println("\n" + serverMessage);
            }
        } catch (IOException e) {
            System.out.println("Connection to server lost.");
        }
    }
}