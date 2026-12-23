import java.util.*;

public class SetComparator<E> implements Comparator<Set<E>> {

    private final Comparator<E> cmp;

    public SetComparator(Comparator<E> cmp) {
        this.cmp = cmp;
    }

    /**
     * The method returns:
     *      A negative value if the first object is less than the second object.
     *      if both objects are considered equal for comparison.
     *      A positive value if the first object is greater than the second object.
     *
     *      credit: Geeks-forGeeks How compare() method works in Java
     *
     * in this case, we have a total order
     * examples:
     * integers (with ≤, ≥)
     * strings (with dictionary position, i.e., lexicographic order)
     */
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
