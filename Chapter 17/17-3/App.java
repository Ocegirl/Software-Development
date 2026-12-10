import java.io.*;

public class App {
    public static void main(String[] args) throws Exception {
        DataOutputStream output = new DataOutputStream(new FileOutputStream("Exercise17_03.dat"));
        for (int i = 0; i < 100; i++){
            output.writeInt((int)(Math.random()*10));
        }
        output.close();
        int sum = 0;
        try(DataInputStream input = new DataInputStream(new FileInputStream("Exercise17_03.dat"))){
            while (true){
                System.out.print(input.readInt());
                System.out.print(" ");
                sum += input.readInt();
            }
            
        } catch (EOFException ex) {
            System.out.print("\nThe sum of the integers is: " + sum);
        }
    }
}
