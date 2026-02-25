package notThread;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("127.0.0.1",2222);

        ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());

        Scanner sc = new Scanner(System.in);

        String clientMsg = sc.nextLine();

        oos.writeObject(clientMsg);

        try {
            Object serverMsg = ois.readObject();
            System.out.println("From server "+serverMsg);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

    }
}
