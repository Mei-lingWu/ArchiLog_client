import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class AppClient {
    public static void main(String[] args) throws IOException {
        //int PORT = Integer.parseInt(args[0]);
        Socket socketClient = new Socket("127.0.0.1", 2000);
        BufferedReader in = new BufferedReader(new InputStreamReader(socketClient.getInputStream()));
        PrintWriter out = new PrintWriter(socketClient.getOutputStream(), true);
        Scanner sc = new Scanner(System.in);
        while(true){
            try{
                System.out.println(Codage.decoder(in.readLine()));
                out.println(sc.nextLine());
            }
            catch (Exception e){
                break;

            }

        }
        System.out.println("Session terminée");

    }
}