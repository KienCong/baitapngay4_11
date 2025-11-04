
public class KLTN<T,V> {
    private String thesisName;
    private T student;
    private V advisor;
    public KLTN(String thesisName, T student, V advisor) {
        this.thesisName = thesisName;
        this.student = student;
        this.advisor = advisor;
    }

    public String getThesisName() {
        return thesisName;
    }

    @Override
    public String toString() {
        return "KLTN{" +
                "thesisName=" + thesisName + '\n' +
                student +
                advisor +
                '}';
    }
}
