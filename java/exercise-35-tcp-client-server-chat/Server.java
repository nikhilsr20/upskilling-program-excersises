import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) throws Exception {
        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println("Server waiting on port 5000...");
            try (Socket socket = serverSocket.accept();
                 BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 PrintWriter output = new PrintWriter(socket.getOutputStream(), true)) {

                output.println("Connected to server. Type a message.");
                String message;
                while ((message = input.readLine()) != null) {
                    System.out.println("Client: " + message);
                    output.println("Server received: " + message);
                    if ("bye".equalsIgnoreCase(message)) {
                        break;
                    }
                }
            }
        }
    }
}
