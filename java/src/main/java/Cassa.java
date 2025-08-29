import java.util.ArrayList;

public class Cassa {
    private final ArrayList<String> items = new ArrayList<>();

    public void scan(final String item) {
        items.add(item);
    }

    public int checkOut() {
        return items.stream()
                    .map(item ->
                            switch (item) {
                                case "mela" -> 50;
                                case "pera" -> 30;
                                case "pineapple" -> 220;
                                case "banana" -> 60;
                                default -> 0;
                            })
                    .reduce(0, Integer::sum);
    }
}
