public class PatternTest extends ProxyExample {
    public static void main(String[] args) throws Exception {
        assert new ProtectedStore(id -> id, () -> true).read("A").equals("A");
        try {
            new ProtectedStore(id -> { throw new AssertionError(); }, () -> false).read("A");
            throw new AssertionError();
        } catch (SecurityException expected) {}
        System.out.println("Tests passed");
    }
}
