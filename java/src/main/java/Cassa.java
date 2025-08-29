import java.util.ArrayList;

public class Cassa {
    private final ArrayList<String> items = new ArrayList<>();

    public void scan(final String item) {
        items.add(item);
    }

    public int checkOut() {
        long mele = items.stream()
                         .filter(item -> item.equals("mela"))
                         .count();
        long pere = items.stream()
                         .filter(item -> item.equals("pera"))
                         .count();
        long banane = items.stream()
                           .filter(item -> item.equals("banana"))
                           .count();
        long pineapples = items.stream()
                               .filter(item -> item.equals("pineapple"))
                               .count();

        long arance = items.stream()
                           .filter(item -> item.equals("arancia"))
                           .count();

        Long totMele = Long.valueOf(mele / 3)
                           .intValue() * 130 + mele % 3 * 50;

        Long totPere = Long.valueOf(pere / 2)
                           .intValue() * 45L + pere % 2 * 30;

        Long totBanane = banane * 60;

        Long totPineapples = pineapples * 220;

        Long totArance = Long.valueOf(arance / 3)
                             .intValue() * 90L + arance % 3 * 45;

        return totMele.intValue() + totBanane.intValue() + totPere.intValue() + totPineapples.intValue() + totArance.intValue();
    }
}
