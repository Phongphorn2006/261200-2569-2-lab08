void main() {
    Set<String> s1 = new MySet<>();
    Set<String> s2 = new HashSet<>();
    Set<String> s3 = new TreeSet<>();

    s1.add("hello");
    s1.add("world");

    s2.add("world");
    s2.add("hello");

    s3.add("hello");
    s3.add("world");
    s3.add("EZ");

    IO.println(s1);
    IO.println(s2);
    IO.println(s3);


    IO.println(s1.equals(s2));
    IO.println(s1.equals(s3));
    IO.println(s1.hashCode() == s2.hashCode());
    IO.println(s1.hashCode() == s3.hashCode());
    IO.println(Arrays.toString(s1.toArray()));

    Comparator<String> shortlex = new ShortlexComparator();

    List<String> words = new ArrayList<>(List.of("OOP", "course", "so", "EZ"));
    words.sort(shortlex);
    IO.println(words);

    Comparator<Set<String>> setCmp = new SetComparator<>(shortlex);

    Set<String> A = new MySet<>();
    A.add("banana");
    A.add("cat");

    Set<String> B = new MySet<>();
    B.add("a");

    Set<String> C = new MySet<>();
    C.add("apple");
    C.add("dog");

    List<Set<String>> listOfSets = new ArrayList<>();
    listOfSets.add(A);
    listOfSets.add(B);
    listOfSets.add(C);


    IO.println(setCmp.compare(A,B));
    listOfSets.sort(setCmp);
    IO.println(listOfSets);
}
