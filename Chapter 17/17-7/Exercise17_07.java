/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author rmazorow
 */
import java.io.*;

public class Exercise17_07 {
    public static void main(String[] args) throws FileNotFoundException {
        Loan loan1 = new Loan();
        Loan loan2 = new Loan(1.8, 10, 10000);
       
        
        try (
                ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream("Exercise17_07.dat"));
        ) {
            output.writeObject(loan1);
            output.writeObject(loan2);
        } 
        catch (IOException ex) {
            System.out.println("File could not be opened");
        }
        outputData();
        
    }

    public static void outputData(){
        double total = 0;
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream("Exercise17_07.dat"))){
            while (true){
                Object object = input.readObject();
                if (object instanceof Loan){
                    total += ((Loan)object).getLoanAmount();
                }
            }
        }
        catch (EOFException ex){
            System.out.print("The total loan amount is: $" + total);
        }
        //here because it yells at me if they arent
        catch (IOException ex){

        }
        catch (ClassNotFoundException ex){

        }
    }
}
