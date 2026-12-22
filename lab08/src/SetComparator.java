import java.util.*;

public class SetComparator<E> implements Comparator<Set<E>> {

    private final Comparator<E> cmp;

    public SetComparator(Comparator<E> cmp) {
        this.cmp = cmp;
    }

    @Override
    public int compare(Set<E> s1, Set<E> s2) {
        if (s1.size() != s2.size()) return Integer.compare(s1.size(),s2.size());

        List<E> list1 = new ArrayList<>(s1);
        List<E> list2 = new ArrayList<>(s2);

        list1.sort(this.cmp);
        list2.sort(this.cmp);

        int result = 0;
        for (int i = 0; i < list1.size(); i++){
            result = this.cmp.compare(list1.get(i),list2.get(i));
        }
        return result;
    }
}
