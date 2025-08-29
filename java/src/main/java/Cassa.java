import java.util.ArrayList;

public class Cassa {
    private final ArrayList<String> items = new ArrayList<>();

    public void scan(final String item) {
        items.add(item);
    }

    public int checkOut() {
        return 50 * items.size();
    }
}
