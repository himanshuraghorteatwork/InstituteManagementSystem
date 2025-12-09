package Project;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private final String filename;

    public FileManager(String filename) {
        this.filename = filename;
    }

    // Read all student records
    public List<Student> readAll() {
        List<Student> students = new ArrayList<>();
        File file = new File(filename);

        if (!file.exists()) return students;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                Student student = Student.fromCSV(line);
                if (student != null) students.add(student);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return students;
    }

    // Write full list to file (overwrite)
    public void saveAll(List<Student> students) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Student s : students) {
                bw.write(s.toCSV());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    // Append a new student to the file
    public void append(Student s) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename, true))) {
            bw.write(s.toCSV());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error appending to file: " + e.getMessage());
        }
    }
}
