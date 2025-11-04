public class Student {
    private String fullName;
    private int studentID;
    private String studentEmail;

    public Student(String fullName, int studentID, String studentEmail) {
        this.fullName = fullName;
        this.studentID = studentID;
        this.studentEmail = studentEmail;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }

    @Override
    public String toString() {
        return "Student{" +
                "fullName=" + fullName +
                ", studentID=" + studentID +
                ", studentEmail=" + studentEmail +
                '}'+'\n';
    }
}
