package SingleThreaded;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public void run() throws IOException {
        int port = 8010; // port where server listens to client connections
        ServerSocket serverSocket = new ServerSocket(port); // socket opened at this port
        serverSocket.setSoTimeout(10000);
        while(true){
            try{
                System.out.println("Server is listening on port " + port);
                Socket acceptedConnection = serverSocket.accept(); // wait for client connection
                System.out.println("Client connected: " + acceptedConnection.getRemoteSocketAddress());
                // handle client connection here (e.g., read/write data)
                PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream());
                BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptedConnection.getInputStream()));
                toClient.println("Hello from Server!");//take text and convet to bytes and send to client 
                toClient.close();
                fromClient.close();
                acceptedConnection.close();
            }
            catch(IOException ex){
                ex.printStackTrace();
                break;
            }

        }
        
    }
    public static void main(String[] args) {
        Server server = new Server();
        try{
            server.run();
        }
        catch(Exception ex){
            ex.printStackTrace();
        }
    }
}
