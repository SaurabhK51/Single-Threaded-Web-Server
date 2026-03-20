package SingleThreaded;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
    public void run() throws UnknownHostException, IOException{
        // code to connect to server and send/receive data
        int port = 8010; // port where server is listening
        InetAddress address = InetAddress.getByName("localhost"); // server address (localhost for testing)
        Socket socket = new Socket(address, port); // connect to server
        PrintWriter toServer = new PrintWriter(socket.getOutputStream()); // for sending data to server
        BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream())); // for reading data from server
        toServer.println("Hello from Client!"); // send message to server
        String line = fromServer.readLine(); // read response from server
        System.out.println("Received from server: " + line); // print response
        toServer.close();
        fromServer.close();
        socket.close();
    }

    public static void main(String[] args) {
        Client client = new Client();
        try{
            client.run();
        }
        catch(Exception ex){
            ex.printStackTrace();
        }
    }
}
