import java.io.*;
import java.util.*;

public class StudentCSVManager {

    static final String FILE_PATH = "students.csv";
    static final String HEADER = "studentId,name,branch,marks1,marks2,marks3,marks4,marks5,percentage";
    static final String SEPARATOR = "-".repeat(85);

    // Read all lines
    static List<String> readAllLines() throws IOException {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) lines.add(line);
            }
        }
        return lines;
    }

    // Write all lines
    static void writeAllLines(List<String> lines) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
        }
    }

    // Print row
    static void printRow(String line) {
        String[] f = line.split(",");
        System.out.printf("%-6s %-18s %-22s %-6s %-6s %-6s %-6s %-6s %-8s\n",
                f[0], f[1], f[2], f[3], f[4], f[5], f[6], f[7], f[8]);
    }

    // Display file
    static void displayFile(String title) throws IOException {
        System.out.println("\n" + SEPARATOR);
        System.out.println("[TABLE] " + title);
        System.out.println(SEPARATOR);

        System.out.printf("%-6s %-18s %-22s %-6s %-6s %-6s %-6s %-6s %-8s\n",
                "ID", "Name", "Branch", "M1", "M2", "M3", "M4", "M5", "%");

        List<String> lines = readAllLines();
        for (int i = 1; i < lines.size(); i++) {
            printRow(lines.get(i));
        }
        System.out.println(SEPARATOR);
    }

    // Calculate percentage
    static double calculatePercentage(String[] fields) {
        int total = 0;
        for (int i = 3; i <= 7; i++) {
            total += Integer.parseInt(fields[i].trim());
        }
        return Math.round((total / 5.0) * 100.0) / 100.0;
    }

    // Add new students
    static void addNewStudents() throws IOException {
        System.out.println("\n" + SEPARATOR);
        System.out.println("[ADD] CREATE - Adding students");
        System.out.println(SEPARATOR);

        String[] newStudents = {
                "103,Carol White,Mechanical,78,85,80,0,0,0.0",
                "104,David Lee,Civil,90,88,92,0,0,0.0",
                "105,Eva Brown,Information Technology,82,79,84,0,0,0.0"
        };

        List<String> lines = readAllLines();

        for (String student : newStudents) {
            lines.add(student);
            System.out.println("[OK] Inserted -> " + student);
        }

        writeAllLines(lines);
        System.out.println("Added successfully!");
    }

    // Update marks
    static void updateAllMarks() throws IOException {
        System.out.println("\n[UPDATE] Updating marks");

        Map<String, int[]> marksPatch = new HashMap<>();
        marksPatch.put("101", new int[]{88, 92, 85, 90, 87});
        marksPatch.put("102", new int[]{75, 80, 70, 78, 82});
        marksPatch.put("103", new int[]{78, 85, 80, 74, 77});
        marksPatch.put("104", new int[]{90, 88, 92, 95, 91});
        marksPatch.put("105", new int[]{82, 79, 84, 86, 80});

        List<String> lines = readAllLines();

        for (int i = 1; i < lines.size(); i++) {
            String[] f = lines.get(i).split(",");
            String id = f[0].trim();

            if (marksPatch.containsKey(id)) {
                int[] marks = marksPatch.get(id);

                for (int j = 0; j < 5; j++) {
                    f[j + 3] = String.valueOf(marks[j]);
                }

                lines.set(i, String.join(",", f));
            }
        }

        writeAllLines(lines);
        System.out.println("Marks updated successfully!");
    }

    // Update percentages
    static void updatePercentages() throws IOException {
        System.out.println("\n[CALC] Updating percentages");

        List<String> lines = readAllLines();

        for (int i = 1; i < lines.size(); i++) {
            String[] f = lines.get(i).split(",");
            double pct = calculatePercentage(f);
            f[8] = String.valueOf(pct);
            lines.set(i, String.join(",", f));
        }

        writeAllLines(lines);
        System.out.println("Percentages updated!");
    }

    // Delete student
    static void deleteStudent(String targetId) throws IOException {
        System.out.println("\n[DELETE] Removing ID: " + targetId);

        List<String> lines = readAllLines();
        Iterator<String> it = lines.iterator();

        while (it.hasNext()) {
            String line = it.next();
            if (line.startsWith(targetId + ",")) {
                System.out.println("[OK] Deleted -> " + line);
                it.remove();
                break;
            }
        }

        writeAllLines(lines);
    }

    // Exception demo
    static void demonstrateException() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("NonExistentFile.csv"));
            br.readLine();
            br.close();
        } catch (IOException e) {
            System.out.println("[ERROR] Exception caught: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        try {
            displayFile("Initial CSV");
            addNewStudents();
            displayFile("After Add");

            updateAllMarks();
            displayFile("After Marks Update");

            updatePercentages();
            displayFile("After Percentage Update");

            deleteStudent("103");
            displayFile("After Delete");

            demonstrateException();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nAll operations completed successfully!");
    }
}