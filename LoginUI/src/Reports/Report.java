package Reports;

public class Report {

    private String studentId;
    private String studentName;
    private String course;
    private String number;
    private String status;

    public Report(String studentId, String studentName, String course, String number, String status) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.course = course;
        this.number = number;
        this.status = status;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getCourse() {
        return course;
    }

    public String getNumber() {
        return number;
    }

    public String getStatus() {
        return status;
    }
}