package co.istad.sms;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

public class SmsApp {
    public static void main(String[] args) {

        StudentDatabase studentDb = new StudentDatabase();
        SearchStudent search = new SearchStudent(studentDb.getStudents());

        do {
//            System.out.println("------------------------");
            System.out.println(DisplayUtil.MENU);

            Integer menuNo = InputUtil.getInteger("Enter menu no: ");

            switch (menuNo) {
                case 1 -> {
                    DisplayUtil.print("[----------Student List-------------]");
                    Table table = new Table(4, BorderStyle.UNICODE_ROUND_BOX_WIDE);
                    table.addCell("ID");
                    table.addCell("NAME");
                    table.addCell("GENDER");
                    table.addCell("SCORE");
                    for (Student student : studentDb.getStudentsDesc()) {
                        table.addCell(student.getId().toString());
                        table.addCell(student.getName());
                        table.addCell(student.getGender());
                        table.addCell(student.getScore().toString());
                    }
                    DisplayUtil.print(table.render());
                }
                case 2 -> {
                    DisplayUtil.print("[---Search student by ID, NAME, GENDER, SCORE----]");
                    search.searchStudent();
                }
                case 3 -> {
                    DisplayUtil.print("[--------Add new student------]");
                    String name = InputUtil.getText("Enter name: ");
                    String gender = InputUtil.getText("Enter gender: ");
                    Double score = InputUtil.getDouble("Enter score: ");
                    Student newStudent = new Student(name, gender, score);
                    studentDb.addStudent(newStudent);
                    DisplayUtil.showSuccessMsg("✅ Student added ");
                }
                case 4 -> {
                    System.out.println("[--------Update student by ID--------]");
                    int id = InputUtil.getInteger("Enter student ID: ");
                    boolean found = false;

                    for (Student s : studentDb.getStudents()) {
                        if (s.getId() == id) {
                            String name = InputUtil.getText("Enter new name: ");
                            String gender = InputUtil.getText("Enter new gender: ");
                            double score = InputUtil.getDouble("Enter new score: ");
                            s.setName(name);
                            s.setGender(gender);
                            s.setScore(score);
                            System.out.println("✅ Student updated successfully!");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("⚠️ Student ID not found!");
                    }
                }
                case 5 -> {
                    System.out.println("[----------Delete student by ID--------]");
                    int id = InputUtil.getInteger("Enter student ID: ");
                    boolean found = false;
                    var iterator = studentDb.getStudents().iterator();

                    while (iterator.hasNext()) {
                        Student s = iterator.next();
                        if (s.getId() == id) {
                            iterator.remove();
                            System.out.println(" ✅ Student deleted successfully!");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("⚠️ Student ID not found!");
                    }
                }
                case 0 -> System.exit(0);
                default -> System.out.println("Invalid menu number!");
            }
        } while (true);
    }
}
