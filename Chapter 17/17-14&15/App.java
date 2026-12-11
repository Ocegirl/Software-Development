import java.io.*;
import java.util.Scanner;

public class App {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        while (true){
            System.out.print("Would you like to encrypt or decrypt a file? ");
            String answer = scanner.next();
            if (answer.equalsIgnoreCase("encrypt")){
                encrypt();
            }
            else if (answer.equalsIgnoreCase("decrypt")){
                decrypt();
            }
            else if (answer.equalsIgnoreCase("done")){
                break;
            }
            else {
                System.out.println("invaild responce, try again");
            }
        }
    }
    static void encrypt(){
        System.out.print("Enter source file: ");
        String inputFile = scanner.next();
        System.out.print("Enter encrypted file name: ");
        String outputFile = scanner.next();
        try(DataInputStream input = new DataInputStream(new FileInputStream(inputFile)); DataOutputStream output = new DataOutputStream(new FileOutputStream(outputFile))){
            while (true){
                output.writeByte(input.readByte()+5);
            }
            
        } catch (EOFException ex) {
            
        }
        catch (IOException ex){

        }
    }
    static void decrypt(){
        System.out.print("Enter source file: ");
        String inputFile = scanner.next();
        System.out.print("Enter decrypted file name: ");
        String outputFile = scanner.next();
        try(DataInputStream input = new DataInputStream(new FileInputStream(inputFile)); DataOutputStream output = new DataOutputStream(new FileOutputStream(outputFile))){
            while (true){
                output.writeByte(input.readByte()-5);
            }
            
        } catch (EOFException ex) {
            
        }
        catch (IOException ex){

        }
    }
}
