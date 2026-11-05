public class App {
    public static void main(String[] args) throws Exception {
        Octagon octagon1 = new Octagon();
        Octagon octagon2 = (Octagon)octagon1.clone();
        System.out.print(octagon1.compareTo(octagon2));
    }
}
