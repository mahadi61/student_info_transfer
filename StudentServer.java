import java.io.*;
import java.net.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class StudentServer {
    private static final int PORT = 5000;
    private static final int TOTAL_STUDENTS = 3;

    public static void main(String[] args) {

        // Use an Array to store Student Names
        String[] studentNames = new String[TOTAL_STUDENTS];

        // Use HashMap<Integer, Integer[]> to store Student info
        Map<Integer, Integer[]> studentMarksMap = new LinkedHashMap<>();

        System.out.println("Server initialized. Awaiting incoming client payloads on port " + PORT + "...");

        // Open Server Socket
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            int activeIndex = 0;

            // Loop to accept data from separate client executions
            while (activeIndex < TOTAL_STUDENTS) {

                // Establish connection channel per incoming request
                try (Socket clientSocket = serverSocket.accept();
                        DataInputStream dataInput = new DataInputStream(clientSocket.getInputStream())) {

                    // Read sequential values streamed from your Client code
                    int id = dataInput.readInt();
                    String name = dataInput.readUTF();
                    int sub1 = dataInput.readInt();
                    int sub2 = dataInput.readInt();
                    int sub3 = dataInput.readInt();

                    // Save values directly into matching collection indexes
                    studentNames[activeIndex] = name;
                    studentMarksMap.put(id, new Integer[] { sub1, sub2, sub3 });

                    System.out.println("\nPayload received successfully for record [" + (activeIndex + 1) + "/"
                            + TOTAL_STUDENTS + "]");
                    activeIndex++;

                    // Display records on console immediately after processing
                    displayCollectedRecords(studentNames, studentMarksMap);

                } catch (IOException e) {
                    System.err.println("Error decoding individual data packet: " + e.getMessage());
                }
            }

            System.out
                    .println("\nAll " + TOTAL_STUDENTS + " student records have been received. Server loop completed.");

        } catch (IOException e) {
            System.err.println("Server exception: " + e.getMessage());
        }
    }

    /**
     * Iterates through the compiled collections structures to output the final
     * result
     */
    private static void displayCollectedRecords(String[] names, Map<Integer, Integer[]> marksMap) {
        System.out.println("=== Current Received Student Records ===");
        System.out.printf("%-5s | %-15s | %-5s | %-5s | %-5s\n", "ID", "Name", "Sub1", "Sub2", "Sub3");
        System.out.println("---------------------------------------------------");

        int index = 0;
        for (Map.Entry<Integer, Integer[]> entry : marksMap.entrySet()) {
            int id = entry.getKey();
            Integer[] marks = entry.getValue();
            String name = names[index];

            System.out.printf("%-5d | %-15s | %-5d | %-5d | %-5d\n", id, name, marks[0], marks[1], marks[2]);
            index++;
        }
        System.out.println("---------------------------------------------------\n");
    }
}