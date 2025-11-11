package co.istad.sms;

public class Student {
    private Integer id;
    private String name;
    private String gender;
    private Double score;

    // ✅ Constructor for SearchStudent (with ID)
    public Student(Integer id, String name, String gender, double score) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.score = score;
    }

    // ✅ Constructor for SmsApp when adding new student (no ID yet)
    public Student(String name, String gender, double score) {
        this.name = name;
        this.gender = gender;
        this.score = score;
    }

    public Student() {

    }

    // ✅ Getters and setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    // ✅ toString() for displaying student info
    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Gender: %s | Score: %.2f",
                id, name, gender, score);
    }
}
