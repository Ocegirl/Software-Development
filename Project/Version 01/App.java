import java.util.Scanner;

public class App {
    public static Scanner input = new Scanner(System.in);
    public static String userInput = " ";
    public static void main(String[] args) throws Exception {
        String[][] options = {
            {"body type 1", "body type 2"},
            {"male", "female", "non-binary"},
            {"head shape 1", "head shape 2", "head shape 3", "head shape 4", "head shape 5"}
        };
        String[] selected = {
            "body type 1", "male", "head shape 1"
        };
        
        while(userInput.equalsIgnoreCase("done") == false){
            System.out.println("Current selections: ");
            for (String i : selected) {
                System.out.println(i);
            }
            System.out.print("Which section would you like to change? Type 'done' to exit: ");
            userInput = input.nextLine();
            switch (userInput) {
                case "done":
                    break;
                case "option 1", "1", "body type":
                    changeOption(0, options, selected);
                    break;
                case "option 2", "2", "gender":
                    changeOption(1, options, selected);
                    break;
                case "option 3", "3", "head shape":
                    changeOption(2, options, selected);
                    break;
                default:
                    System.out.println("Invalid option, please try again");
                    break;
            } 
        }
        System.out.println("Final selections: ");
            for (String i : selected) {
                System.out.println(i);
            }
        input.close();
    }

    public static void changeOption(int section, String[][] options, String[] selected){
        System.out.print("Which option would you like to select?\n");
        for (String i : options[section]) {
            System.out.println(i);
        }
        userInput = input.nextLine();
        for (int i = 0; i < options[section].length; i++){
            if (userInput.equalsIgnoreCase(options[section][i])){
                selected[section] = options[section][i];
                break;
            }
            
        }
    }
}
