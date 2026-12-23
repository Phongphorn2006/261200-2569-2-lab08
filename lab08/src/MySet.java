import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class MySet<E> implements Set<E> {
    private final HashMap<E, Object> hashMap = new HashMap<>();
    private final Object obj = new Object();

    @Override
    public int size() {
        return hashMap.size();
    }

    @Override
    public boolean isEmpty() {
        return hashMap.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return hashMap.containsKey(o);
    }

    @Override
    public Iterator<E> iterator() {
        return hashMap.keySet().iterator();
    }

    @Override
    public boolean add(E e) {
        return hashMap.put(e,obj) == null;
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        boolean isAdd = false;
        for (E eachOfC : c) {
            if (add(eachOfC)) {
                isAdd = true;
            }
        }
        return isAdd;
    }

    @Override
    public boolean remove(Object o) {
        return hashMap.remove(o) == obj;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        return hashMap.keySet().containsAll(c);
    }

    /**
     * retainAll mean Intersection.
     * */
    @Override
    public boolean retainAll(Collection<?> c) {
        return hashMap.keySet().retainAll(c);
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        return hashMap.keySet().removeAll(c);
    }

    @Override
    public void clear() {
        hashMap.clear();
    }

    @Override
    public <T> T[] toArray(T[] a) {
        return hashMap.keySet().toArray(a);
    }

    @Override
    public String toString() {
        return hashMap.keySet().toString();
    }

    //lab08
    @Override
    public Object[] toArray() {
        return hashMap.keySet().toArray();
    }

    @Override
    public boolean equals(Object o){
        if (this == o)return true;
        if (!(o instanceof Set<?> s)) return false;
        return this.size() == s.size() && this.containsAll(s);
    }

    @Override
    public int hashCode(){
        int hash = 0;
        for (E e : this){
            if (e != null){
                hash += e.hashCode();
            }
        }
        return hash;
    }

}
