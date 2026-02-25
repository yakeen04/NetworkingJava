package notThread;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(2222);
        while(true) {
            Socket socket = serverSocket.accept();

            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());

            try {

                String clientMsg = ois.readObject().toString();
                System.out.println("From client " + clientMsg);
                String serverMsg = clientMsg.toUpperCase();

                oos.writeObject(serverMsg);

            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
