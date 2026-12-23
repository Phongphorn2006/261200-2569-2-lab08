# AI Usage Log - Lab 08

## Tool Used
- **AI Assistant:** Gemini

## Summary of Interactions

### 1. Understanding `Set` Interface Contracts (`MySet`)
- **Prompt/Topic:** Clarified the necessity of `if (this == o) return true;` in `equals(Object o)` and reviewed the full `MySet<E>` implementation (`toArray`, `equals`, `hashCode`).
- **Outcome:**
    - Verified `toArray()` and `toArray(T[] a)` delegation via `hashMap.keySet()`.
    - Fixed `equals(Object o)` from reference equality (`this == o`) to proper `Set` equality (`hashMap.keySet().equals(o)` / `instanceof Set` + `size()` + `containsAll()`).
    - Implemented `hashCode()` to follow Java's `Set` contract (sum of element hash codes) so `MySet` is interoperable with `HashSet` and `TreeSet`.

### 2. Implementing `ShortlexComparator`
- **Prompt/Topic:** Requested implementation without using lambda syntax (`(x, y) ->`) and clarified whether Shortlex is Java's natural ordering.
- **Outcome:**
    - Created `ShortlexComparator implements Comparator<String>`.
    - Compared string lengths first (`Integer.compare(s1.length(), s2.length())`), falling back to `String.CASE_INSENSITIVE_ORDER.compare(s1, s2)` for equal-length strings.

### 3. Implementing `SetComparator<E>` and Generic Types
- **Prompt/Topic:** Asked how to structure `public class SetComparator<E> implements Comparator<Set<E>>`, where to place generic type `<E>`, and how `Collections.sort(list1, elementCmp)` works internally.
- **Outcome:**
    - Implemented `SetComparator<E>` accepting a delegate `Comparator<E>` via its constructor.
    - Ordered sets by `size()` first; for sets of equal size, copied elements into `ArrayList<E>`, sorted both lists using `Collections.sort(list, elementCmp)`, and compared elements sequentially.
    - Connected `SetComparator<E>` to the static factory method `setComparator(Comparator<E> cmp)`.

### 4. Writing Test Cases (`Lab08.java` / `Main.java`)
- **Prompt/Topic:** Requested simple test cases using `.add()` (without `Set.of()`) and expected console output.
- **Outcome:**
    - Created unit-style console tests covering `equals`, `hashCode`, `toArray`, `ShortlexComparator` sorting on `List<String>`, and `SetComparator` sorting on `List<Set<String>>`.