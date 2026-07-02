import java.util.ArrayList;
import java.util.Scanner;

public class MenuHandler {

    public Scanner scanner = new Scanner(System.in);
    public String choice;



    public String showMenu(String prompt, ArrayList<String> options){

        boolean acceptableAnswer = false;


        while(!acceptableAnswer) {

            for (int i = 0; i < options.size(); i++) {
                System.out.println(options.get(i));
            }
            System.out.println("Enter the number of the option you want: ");

            try {
                int response = Integer.parseInt(scanner.nextLine());
                    if(response >= 1 && response <= options.size()) {
                        acceptableAnswer = true;
                        choice = Integer.toString(response);
                    }
                    else{
                        System.out.println("Please choose a number inside the options number range");
                    }

                break;
            }
            catch (NumberFormatException e){
                System.out.println("Error, please enter a number.");
            }
        }






        return choice;
    }
}
