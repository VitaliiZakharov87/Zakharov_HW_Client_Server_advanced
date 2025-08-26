import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Sever {
    public static void main(String[] args) throws IOException {
        System.out.println("Server started");
        int port = 8080;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {

                try (Socket clientSocket = serverSocket.accept(); // ждем подключения
                     PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                     BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))
                ) {
                    System.out.println("New connection accepted");

                    out.println("Как Вас зовут?");

                    final String name = in.readLine();

                    out.println("Сколько Вам лет?");

                    final Integer age = Integer.parseInt(in.readLine());

                    if (age >= 18) {
                        out.println(name + ", доступное для Вас барное меню: чай, кофе, молоко, Jameson, Jack Daniel's");
                    } else {
                        out.println(name + ", доступное для Вас барное меню: чай, кофе, молоко");
                    }
                }
            }
        }
    }
}
