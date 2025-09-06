public class InitialGame {
	private String[][] initialGame;

	public String[][] initiateGame() {
		this.initialGame = new String[3][3];
		for( int r = 0; r<3; r++) {
			for( int c = 0; c<3; c++) {
				initialGame[r][c] = " ";
			}
		}
		return this.initialGame;
	}
	
}
