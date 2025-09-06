import java.util.List;
import java.util.Scanner;

public class App {
	static RLTieTacToe rl = new RLTieTacToe(500000); //training the agent over the specified number of trials
	static List<Node> policy = rl.trainAgent(); //this represents the list of optimal moves in each state
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initial game sequence
        System.out.println("\nFamiliarise yourself with the squares numbering.");
        System.out.println("Enter a square number to place your O.\n");

        int num = 1;
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                System.out.print(num + " | ");
                num++;
            }
            System.out.println("\n-----------");
        }

        System.out.println("\nPress Enter to begin...");
        scanner.nextLine(); // just wait for Enter once

        while (true) { // infinite loop until user quits
            gameplay(scanner);  // run the game

            System.out.println("\nLet's go again.");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("q")) {
                System.out.println("Thanks for playing!");
                break; // exit loop
            }
        }

        scanner.close();
    }
	private static void makeMove(int move, String[][] gameBoard) {
		//to make things easy for the player, they can just enter the block number they want to play
		switch (move) {
		case 1:
			if(gameBoard[0][0].equals(" ")) gameBoard[0][0] = "O"; break;
		case 2:
			if(gameBoard[0][1].equals(" ")) gameBoard[0][1] = "O"; break;
		case 3:
			if(gameBoard[0][2].equals(" ")) gameBoard[0][2] = "O"; break;
		case 4:
			if(gameBoard[1][0].equals(" ")) gameBoard[1][0] = "O"; break;
		case 5:
			if(gameBoard[1][1].equals(" ")) gameBoard[1][1] = "O"; break;
		case 6: 
			if(gameBoard[1][2].equals(" ")) gameBoard[1][2] = "O"; break;
		case 7:
			if(gameBoard[2][0].equals(" ")) gameBoard[2][0] = "O"; break;
		case 8:
			if(gameBoard[2][1].equals(" ")) gameBoard[2][1] = "O"; break;
		case 9:
			if(gameBoard[2][2].equals(" ")) gameBoard[2][2] = "O"; break;
		default:
			System.err.println("Invalid move" );
		}
	}
	
	private static void printBoard(String[][] gameBoard) {
		//prints the udated game.
		for(int r = 0; r<3; r++) {
			for(int c = 0; c<3; c++) {
				System.out.print(gameBoard[r][c] + " | ");
			}
			System.out.println("");
			System.out.print("-----------");
			System.out.println("");
		}
	}
	
	public static void gameplay(Scanner scan) {
		String[][] gameBoard = new String[3][3]; //the live gameBoard
		
		//initially set the game board to null or empty blocks
		for(int r= 0; r<3; r++) {
			for( int c = 0; c<3; c++) {
				gameBoard[r][c] = " ";
			}
		}
		
		printBoard(gameBoard);
		System.out.println("");
		String currentPlayer = "O";
		
		while(!rl.winLoseTerminal(gameBoard) && !rl.drawTerminal(gameBoard)) {
			//3 While the game is not in a terminal state do this...
			//3.1 Let the player place their O
			if(currentPlayer.equals("O")){
				System.out.println("make your move.");
				int move = scan.nextInt(); 
				makeMove(move, gameBoard); //3.2 Move to the selected board
				currentPlayer = "X";
				printBoard(gameBoard);//3.3 Print the updated game board with thE O player's move
			}
			//agent's move
			//3.4 Check from the list of nodes for the optimal action to take in this state
			else if(currentPlayer.equals("X")) {
				Boolean check;
				for(Node node : policy) {
					check = true;
					//if the state we are in matches one of the explored states...
					for(int r = 0; r<3; r++) {
						for(int c = 0; c<3; c++) {
							if(!gameBoard[r][c].equals(node.getState()[r][c])) {
								check = false;
								break;
							}
						}
					}
					//take the optimal action associated with that state 
					if(check) {
						int x = node.getAction()[0];
						int y = node.getAction()[1];
						gameBoard[x][y] = "X";
						break;
					}
				}
				System.out.println("");
				currentPlayer = "O";
				printBoard(gameBoard);
			}	
		}
		if(rl.winLoseTerminal(gameBoard)) {
			if(currentPlayer.equals("O")) {
				System.out.println("You lost");
			}
			else {
				System.out.println("You Win");
			}
		}
		else if(rl.drawTerminal(gameBoard)) {
			System.out.println("Draw");
		}
		
	}
}
