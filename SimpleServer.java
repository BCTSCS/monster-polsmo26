import java.io.*;
import java.net.*;
import java.util.*;

public class SimpleServer {
    private ServerSocket serverSocket;
    private Socket socket;
    private PrintWriter out;
    private Scanner in;
    
    public SimpleServer(int port) throws IOException {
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
        SimpleServer server = new SimpleServer(8080);
        server.acceptClient();  // This will wait for a client connection
        String message = server.receiveMessage();
        System.out.println("Client: " + message);

        FileOperator file = new FileOperator("index.html");
        String user;
        int count = 0;

        server.sendMessage("HTTP/1.1 200 OK");
        server.sendMessage("Content-Type: server");
        server.sendMessage("");
        while (true) {

            user = file.readLine();
            System.out.println(user);
            server.sendMessage(user);
            if (user == null){
                break;
            }
            
        }
        
        server.close();
        System.out.println("Server finished");
    }
}