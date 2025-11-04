import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Nguyen Van A", 001, "a@gmail.com");
        Student s2 = new Student("Nguyen Van B", 002, "b@gmail.com");
        Student s3 = new Student("Nguyen Van C", 003, "c@gmail.com");

        Teacher t1 = new Teacher("Tran Thi X", 101, "x@gmail.com","Professor");
        Advisor a1 = new Advisor("Le Thi Y", "Y@gmail.com");

        ListSortable<KLTN<?,?>> list = new ListSortable<>();
        list.add(new KLTN<>("AIoT for smart home",s1,t1));
        list.add(new KLTN<>("Deep learning ",s2,a1));
        list.add(new KLTN<>("Blockchain",s3,a1));

        list.sort(Comparator.comparing(
                o->((KLTN<?,?>) o).getThesisName().toLowerCase()
        ));

        list.print();

    }
}