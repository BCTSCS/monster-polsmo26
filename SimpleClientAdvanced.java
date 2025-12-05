import java.io.*;
import java.net.*;
import java.util.*;

public class SimpleClientAdvanced {
    private Socket socket;
    private PrintWriter out;
    private Scanner in;
    
    public SimpleClientAdvanced(String ip, int port) throws IOException {
        socket = new Socket(ip, port);
        System.out.println("Connected to server!");
        InputStream inputStream = socket.getInputStream();
        OutputStream outputStream = socket.getOutputStream();
        in = new Scanner(inputStream);
        out = new PrintWriter(outputStream, true);
    }
    
    public void sendMessage(String message) {
        out.println(message);
    }
    
    public String receiveMessage() {
        if (in.hasNextLine()) {
            return in.nextLine();
        }
        return null;
    }
    
    public void close() throws IOException {
        if (in != null) in.close();
        if (out != null) out.close();
        if (socket != null) socket.close();
    }
    
    public static void main(String[] args) throws IOException {
        SimpleClientAdvanced client = new SimpleClientAdvanced("127.0.0.1", 8888);
        Scanner consoleInput = new Scanner(System.in);
        
        System.out.println("=== CHAT STARTED ===");
        System.out.println("Type your messages below (type 'exit' to end):");
        
        // Thread for receiving messages from server
        Thread receiveThread = new Thread(() -> {
            try {
                while (true) {
                    String message = client.receiveMessage();
                    if (message == null || message.equals("exit")) {
                        System.out.println("Server has disconnected.");
                        break;
                    }
                    System.out.println("SERVER: " + message);
                }
            } catch (Exception e) {
                System.out.println("Connection error: " + e.getMessage());
            }
        });
        receiveThread.start();
        
        // Main thread for sending messages
        while (true) {
            System.out.print("CLIENT: ");
            String message = consoleInput.nextLine();
            client.sendMessage(message);
            if (message.equals("exit")) {
                break;
            }
        }
        
        receiveThread.interrupt();
        client.close();
        consoleInput.close();
        System.out.println("Client finished");
    }
}