import java.io.*;
import java.net.*;
import java.util.Scanner;

public class StudentClient {
    private static final String SERVER_HOST = "localhost";
    private static final int PORT = 5000;

    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        System.out.println("=== Student Data Input Client ===");

        System.out.print("Enter Student ID: ");
        int id = inputScanner.nextInt();
        inputScanner.nextLine();

        System.out.print("Enter Student Name: ");
        String name = inputScanner.nextLine();

        System.out.print("Enter Marks for Subject 1: ");
        int sub1 = inputScanner.nextInt();
        System.out.print("Enter Marks for Subject 2: ");
        int sub2 = inputScanner.nextInt();
        System.out.print("Enter Marks for Subject 3: ");
        int sub3 = inputScanner.nextInt();

        try (Socket communicationSocket = new Socket(SERVER_HOST, PORT);
                DataOutputStream dataOutput = new DataOutputStream(communicationSocket.getOutputStream())) {

            // Pipe serialized primitive values down the output stream sequentially
            dataOutput.writeInt(id);
            dataOutput.writeUTF(name);
            dataOutput.writeInt(sub1);
            dataOutput.writeInt(sub2);
            dataOutput.writeInt(sub3);

            dataOutput.flush(); // Force transmission of any buffered data bytes
            System.out.println("Data successfully dispatched to server.");

        } catch (UnknownHostException e) {
            System.err.println("Target server address location untraceable: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("I/O transmission stream pipeline failure: " + e.getMessage());
        } finally {
            inputScanner.close();
        }
    }
}