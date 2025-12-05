import java.io.*;
import java.net.*;
import java.util.*;

public class SimpleServerAdvanced {
    private ServerSocket serverSocket;
    private Socket socket;
    private PrintWriter out;
    private Scanner in;
    
    public SimpleServerAdvanced(int port) throws IOException {
        serverSocket = new ServerSocket(port);
        System.out.println("Server started and listening on port " + port);
    }
    
    public void acceptClient() throws IOException {
        System.out.println("Waiting for client connection...");
        socket = serverSocket.accept();
        System.out.println("Client connected!");
        InputStream inputStream = socket.getInputStream();
        OutputStream outputStream = socket.getOutputStream();
        in = new Scanner(inputStream);
        out = new PrintWriter(outputStream, true);
    }
    
    public String receiveMessage() {
        if (in.hasNextLine()) {
            return in.nextLine();
        }
        return null;
    }
    
    public void sendMessage(String message) {
        out.println(message);
    }
    
    public void close() throws IOException {
        if (in != null) in.close();
        if (out != null) out.close();
        if (socket != null) socket.close();
        if (serverSocket != null) serverSocket.close();
    }
    
    public static void main(String[] args) throws IOException {
        SimpleServerAdvanced server = new SimpleServerAdvanced(8888);
        server.acceptClient();
        Scanner consoleInput = new Scanner(System.in);
        
        System.out.println("=== CHAT STARTED ===");
        System.out.println("Type your messages below (type 'exit' to end):");
        
        // Thread for receiving messages from client
        Thread receiveThread = new Thread(() -> {
            try {
                while (true) {
                    String message = server.receiveMessage();
                    if (message == null || message.equals("exit")) {
                        System.out.println("Client has disconnected.");
                        break;
                    }
                    System.out.println("CLIENT: " + message);
                }
            } catch (Exception e) {
                System.out.println("Connection error: " + e.getMessage());
            }
        });
        receiveThread.start();
        
        // Main thread for sending messages
        while (true) {
            System.out.print("SERVER: ");
            String message = consoleInput.nextLine();
            server.sendMessage(message);
            if (message.equals("exit")) {
                break;
            }
        }
        
        receiveThread.interrupt();
        server.close();
        consoleInput.close();
        System.out.println("Server finished");
    }
}