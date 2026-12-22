import java.util.Comparator;

public class ShortlexComparator implements Comparator<String> {
    /**
     * The method returns:
     *      A negative value if the first object is less than the second object.
     *      if both objects are considered equal for comparison.
     *      A positive value if the first object is greater than the second object.
     *      credit: Geeks-forGeeks How compare() method works in Java
     */
    @Override
    public int compare(String s1, String s2) {
        //shorter strings first
        if (s1.length() != s2.length()){
            return Integer.compare(s1.length(),s2.length());
        }
        //then case-insensitive order
        else return String.CASE_INSENSITIVE_ORDER.compare(s1,s2);
    }
}
