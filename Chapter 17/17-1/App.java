import java.io.*;

public class App {
    public static void main(String[] args) throws Exception {
        PrintWriter output = new PrintWriter("Exercise17_01.txt");
        for (int i = 0; i < 100; i++){
            output.print((int)(Math.random()*10) + " ");
        }
        output.close();
    }
}
