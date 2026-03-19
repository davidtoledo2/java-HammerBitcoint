//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        boolean playAgain = true;

        while (playAgain) {
            BitcoinMiner game = new BitcoinMiner();
            game.play();
            playAgain = BitcoinMiner.getYesOrNo("Would you like to play again?");
        }

        System.out.println("Goodbye");
    }
}