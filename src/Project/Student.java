package Project;

public class Student {
    private String id;
    private String name;
    private String department;
    private int age;

    public Student(String id, String name, String department, int age) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.age = age;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public int getAge() { return age; }

    public void setName(String name) { this.name = name; }
    public void setDepartment(String department) { this.department = department; }
    public void setAge(int age) { this.age = age; }

    // Convert to CSV format
    public String toCSV() {
        return id + "," + name + "," + department + "," + age;
    }

    public static Student fromCSV(String line) {
        if (line == null || line.trim().isEmpty()) return null;

        String[] parts = line.split(",");
        if (parts.length < 4) return null;

        String id = parts[0];
        String name = parts[1];
        String dept = parts[2];
        int age = Integer.parseInt(parts[3]);

        return new Student(id, name, dept, age);
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Dept: " + department + " | Age: " + age;
    }
}
