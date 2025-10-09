public class Banana implements Articolo {
    @Override
    public String nome() {
        return "Banana";
    }

    @Override
    public int prezzo() {
        return 60;
    }
}
