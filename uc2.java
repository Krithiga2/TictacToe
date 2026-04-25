import java.util.Random;

public class uc2 {

    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;

    public static void main(String[] args) {
        tossAndAssignSymbols();
        displayTossResult();
    }

    
    static void tossAndAssignSymbols() {
        Random rand = new Random();
        int toss = rand.nextInt(2); 

        if (toss == 0) {
            isHumanTurn = true;
            humanSymbol = 'X';
            computerSymbol = 'O';
        } else {
            isHumanTurn = false;
            humanSymbol = 'O';
            computerSymbol = 'X'; 
        }
    }

    
    static void displayTossResult() {
        if (isHumanTurn) {
            System.out.println("Human won and will play first.");
        } else {
            System.out.println("Computer won and will play first.");
        }
        System.out.println("Human Symbol: " + humanSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
    }
}