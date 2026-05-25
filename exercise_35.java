import java.io.*;
import java.net.*;

class TCPServer {
    static void start() {
        int port = 5000;
        System.out.println("Server started. Waiting for client on port " + port + "...");

        try (ServerSocket serverSocket = new ServerSocket(port);
             Socket clientSocket = serverSocket.accept()) {

            System.out.println("Client connected: " + clientSocket.getInetAddress());

            BufferedReader in      = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter    out     = new PrintWriter(new OutputStreamWriter(clientSocket.getOutputStream()), true);
            BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

            String clientMsg, serverMsg;
            while ((clientMsg = in.readLine()) != null) {
                System.out.println("Client: " + clientMsg);
                if (clientMsg.equalsIgnoreCase("bye")) {
                    System.out.println("Client disconnected.");
                    break;
                }
                System.out.print("Server: ");
                serverMsg = console.readLine();
                out.println(serverMsg);
                if (serverMsg.equalsIgnoreCase("bye")) break;
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
        System.out.println("Server closed.");
    }
}

class TCPClient {
    static void start() {
        String host = "localhost";
        int    port = 5000;

        try (Socket socket = new Socket(host, port)) {

            System.out.println("Connected to server. Start chatting (type 'bye' to exit):");

            BufferedReader in      = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter    out     = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true);
            BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

            String clientMsg, serverMsg;
            while (true) {
                System.out.print("Client: ");
                clientMsg = console.readLine();
                out.println(clientMsg);
                if (clientMsg.equalsIgnoreCase("bye")) break;

                serverMsg = in.readLine();
                System.out.println("Server: " + serverMsg);
                if (serverMsg.equalsIgnoreCase("bye")) break;
            }

        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
        System.out.println("Connection closed.");
    }
}

public class exercise_35 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java exercise_35 server");
            System.out.println("       java exercise_35 client");
            return;
        }

        if (args[0].equalsIgnoreCase("server")) {
            TCPServer.start();
        } else if (args[0].equalsIgnoreCase("client")) {
            TCPClient.start();
        } else {
            System.out.println("Invalid argument. Use 'server' or 'client'.");
        }
    }
}