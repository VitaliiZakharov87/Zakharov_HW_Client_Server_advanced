import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;


public class Client {
    public static void main(String[] args) throws IOException {
        String host = "netology.homework";
        int port = 8080;
        Scanner scanner = new Scanner(System.in);


        try (Socket clientSocket = new Socket(host, port);
             PrintWriter out = new
                     PrintWriter(clientSocket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new
                     InputStreamReader(clientSocket.getInputStream()))) {
            String resp = in.readLine();
            System.out.println(resp);

            for (int i = 0; i < 2; i++) {
                out.println(scanner.nextLine());
                resp = in.readLine();
                System.out.println(resp);
            }
        }
    }

}
