import java.util.function.BooleanSupplier;

public class ProxyExample {
    interface Store { String read(String id); }

    static class ProtectedStore implements Store {
        private final Store delegate;
        private final BooleanSupplier permitted;

        ProtectedStore(Store delegate, BooleanSupplier permitted) {
            this.delegate = delegate;
            this.permitted = permitted;
        }

        public String read(String id) {
            if (!permitted.getAsBoolean()) throw new SecurityException("Read denied");
            return delegate.read(id);
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println(new ProtectedStore(id -> "Document " + id, () -> true).read("A"));
    }
}
