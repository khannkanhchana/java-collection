package co.istad.sms;

import java.util.List;
import java.util.Scanner;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

public class SearchStudent {

    private List<Student> students;

    public SearchStudent(List<Student> students) {
        this.students = students;
    }

    public void searchStudent() {
        Scanner sc = new Scanner(System.in);
        System.out.println("""
                Search by:
                1. ID
                2. Name
                3. Gender
                4. Score
                """);
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        List<Student> results;

        switch (choice) {
            case 1 -> {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                results = students.stream()
                        .filter(s -> s.getId() == id)
                        .toList();
                printTable(results);
            }
            case 2 -> {
                System.out.print("Enter name or letter : ");
                String name = sc.nextLine().toLowerCase();
                results = students.stream()
                        .filter(s -> s.getName().toLowerCase().contains(name))
                        .toList();
                printTable(results);
            }
            case 3 -> {
                System.out.print("Enter 1 for Female or 2 for Male: ");
                int g = sc.nextInt();
                sc.nextLine();
                String gender = g == 1 ? "Female" : "Male";
                results = students.stream()
                        .filter(s -> s.getGender().equalsIgnoreCase(gender))
                        .toList();
                printTable(results);
            }
            case 4 -> {
                System.out.print("Enter operator (> , < , = ): ");
                String op = sc.next();
                System.out.print("Enter score: ");
                double score = sc.nextDouble();
                sc.nextLine();
                results = students.stream().filter(s -> switch (op) {
                    case ">" -> s.getScore() > score;
                    case "<" -> s.getScore() < score;
                    case "=" -> s.getScore() == score;
                    default -> false;
                }).toList();
                printTable(results);
            }
            default -> System.out.println("Invalid option!");
        }
    }


    private void printTable(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("⚠️ No student found!");
            return;
        }

        Table table = new Table(4, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.addCell("ID");
        table.addCell("NAME");
        table.addCell("GENDER");
        table.addCell("SCORE");

        for (Student s : students) {
            table.addCell(String.valueOf(s.getId()));
            table.addCell(s.getName());
            table.addCell(s.getGender());
            table.addCell(String.valueOf(s.getScore()));
        }

        System.out.println(table.render());
    }
}
