public class Advisor {
    private  String fullName;
    private  String advisorEmail;

    public Advisor(String fullName,  String advisorEmail) {
        this.fullName = fullName;
        this.advisorEmail = advisorEmail;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getAdvisorEmail() {
        return advisorEmail;
    }

    public void setAdvisorEmail(String advisorEmail) {
        this.advisorEmail = advisorEmail;
    }

    @Override
    public String toString() {
        return "Advisor{" +
                "fullName=" + fullName  +
                ", advisorEmail=" + advisorEmail  +
                '}'+'\n';
    }
}