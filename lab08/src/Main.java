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

    IO.println(s1);
    IO.println(s2);
    IO.println(s3);


    IO.println(s1.equals(s2));
    IO.println(s1.equals(s3));
    IO.println(s1.hashCode() == s2.hashCode());
    IO.println(s1.hashCode() == s3.hashCode());

    Comparator<String> shortlex = new ShortlexComparator();
    List<String> words = new ArrayList<>(List.of("OOP", "course", "so", "EZ"));
    Collections.sort(words, shortlex);
    IO.println(words);
}
