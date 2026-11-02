import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[100];
        for (int i = 0; i < 100; i++) {
            numbers[i] = (int)(Math.random()*10);
        }
        try{
            System.out.print("Enter an index value: ");
            int index = scanner.nextInt();
            System.out.print(numbers[index]);
        }
        catch (ArrayIndexOutOfBoundsException ex){
            System.out.print("Out of Bounds");
        }
        scanner.close();
    }
}
