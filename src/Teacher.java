public class Teacher {
    private String fullName;
    private int teacherID;
    private String teacherEmail;
    private String title;
    public Teacher(String fullName, int teacherID, String teacherEmail, String title) {
        this.fullName = fullName;
        this.teacherID = teacherID;
        this.teacherEmail = teacherEmail;
        this.title = title;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getTeacherID() {
        return teacherID;
    }

    public void setTeacherID(int teacherID) {
        this.teacherID = teacherID;
    }

    public String getTeacherEmail() {
        return teacherEmail;
    }

    public void setTeacherEmail(String teacherEmail) {
        this.teacherEmail = teacherEmail;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    @Override
    public String toString() {
        return "Teacher{" +
                "fullName=" + fullName  +
                ", teacherID=" + teacherID +
                ", teacherEmail=" + teacherEmail  +
                ", title='" + title +
                '}' +'\n';
    }
}
