import java.util.*;
import java.io.*;

public class App {
    public static void main(String[] args) throws Exception {
        File file = new File("Exercise12_15.txt");
        if (file.exists()){
            System.out.println("File already exists");
            System.exit(1);
        }
        PrintWriter output = new PrintWriter(file);

        for (int i = 0; i < 100; i++){
            output.print((int)(Math.random()*10)+ " ");
        }
        output.close();

        Scanner scanner = new Scanner(file);
        ArrayList<Integer> list = new ArrayList<>();
        while (scanner.hasNext()){
            int number = scanner.nextInt();
            list.add(number);
        }
        java.util.Collections.sort(list);
        System.out.print(list);
        scanner.close();
    }
}
