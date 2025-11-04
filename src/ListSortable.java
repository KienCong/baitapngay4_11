import java.util.ArrayList;
import java.util.Comparator;

public class ListSortable<E> {
    private final ArrayList<E> list;

    public ListSortable() {
        this.list = new ArrayList<>();
    }

    public void add(E element) {
        list.add(element);
    }

    public void sort(Comparator<E> comparator) {
        list.sort(comparator);
    }

    public void print() {
        for (E element : list) {
            System.out.println(element);
        }

    }
}
