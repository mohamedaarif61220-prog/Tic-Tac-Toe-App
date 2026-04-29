public class UC8 {

    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    public static void main(String[] args) {

        int turnCount = 0;

        while (!gameOver) {

            if (isHumanTurn) {

                System.out.println("Human Player Turn");

            } else {

                System.out.println("Computer Player Turn");
            }

            turnCount++;

            boolean win = false;
            boolean draw = false;

            if (turnCount == 6) {
                draw = true;
            }

            if (win || draw) {

                gameOver = true;

            } else {

                isHumanTurn = !isHumanTurn;
            }
        }

        System.out.println("Game Over");
    }
}