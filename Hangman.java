import java.util.Scanner;
import java.io.Console;     //maybe use consol for password privacy *** kind of thing
/*
Issues:

*/


public class Hangman {
    Scanner scan = new Scanner(System.in); 
    
    //what the word is
    boolean correct = false;
    int letters = 0;
    int limbs = 0;
    boolean valid = false;


    

    //User input
    public void charChecker(){
        
    }

    public void main(){
        System.out.println("What will the word be?");
        String word = scan.nextLine();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();

        boolean[] check = new boolean[word.length()];

        while (correct = true){
            String guess = scan.nextLine();

            if (guess == word){
                System.out.println("Congrats you got the word!");
                correct = false;
            } 
            
            //check each letters
            if (word.charAt(0) == guess.charAt(0)){
                System.out.println("WOW");
                letters = letters + 1;
            }

            //print 
            //loop to check each letter to make sure you get all of them no matter length of word
            for (int i = 0; i < word.length(); i++ ){
                if (word.charAt(i) == guess.charAt(0)){
                    check[i] = true;
                }
            }

            //print all the letter of the word
            for (int i = 0; i < word.length(); i++){
                if (check[i] == true){
                    System.out.print(word.charAt(i));
                }else {
                    System.out.print("_");

                }

            }

            if (limbs == 6){
                System.out.println("Game over. Good night...");
                break;
            }

            if ((1 - letters) == word.length()){
                correct = true;
                System.out.println("Congrats you got it!!");
            }
            System.out.println();
            System.out.println();
            System.out.println();

        }

        
    }









    

}




