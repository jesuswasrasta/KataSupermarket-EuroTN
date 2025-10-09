public class CustomerDisplayImpl implements CustomerDisplay {
    @Override
    public void display(int totalone) {
        System.out.print("Totale: " + totalone);
    }
}
