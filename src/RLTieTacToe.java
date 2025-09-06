import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RLTieTacToe {
	private int numTrials;
	private InitialGame initialGame;
	private List<Node> nodes= new ArrayList<>();
	private List<Node> policy= new ArrayList<>();
	
	public RLTieTacToe(int numTrials) {
		this.numTrials = numTrials;
		initialGame = new InitialGame();
	}
	
	public Boolean winLoseTerminal(String[][] gameBoard) {
		//checks winning states
		Boolean check = false;
		for(int r = 0; r<3; r++) {
			if(gameBoard[r][0].equals(gameBoard[r][1]) && 
			   gameBoard[r][0].equals(gameBoard[r][2]) && 
			   gameBoard[r][1].equals(gameBoard[r][2]) &&
			   !gameBoard[r][0].equals(" "))
			{
				check = true;
			}
			else if(gameBoard[0][r].equals(gameBoard[1][r])&& 
					gameBoard[0][r].equals(gameBoard[2][r]) && 
					gameBoard[1][r].equals(gameBoard[2][r]) &&
					!gameBoard[0][r].equals(" "))
			{
				check = true;
			}
		}
		if(gameBoard[0][0].equals(gameBoard[1][1]) && 
		   gameBoard[0][0].equals(gameBoard[2][2]) && 
		   gameBoard[1][1].equals(gameBoard[2][2]) &&
		   !gameBoard[0][0].equals(" "))
			{
			check = true;
			}
		else if(gameBoard[0][2].equals(gameBoard[1][1]) && 
				gameBoard[0][2].equals(gameBoard[2][0]) && 
				gameBoard[1][1].equals(gameBoard[2][0]) &&
				!gameBoard[1][1].equals(" "))
			{
				check = true;
			}
		return check;
	}
	
	//checks if the game ended in a draw
	//returns true if state is terminal and false if state is not terminal
	public Boolean drawTerminal(String[][] gameBoard) {
		//checks if the terminal state is a draw
		Boolean check = true;
		for( int r = 0; r< 3; r++) {
			for(int c = 0; c< 3; c++) {
				if (gameBoard[r][c].equals(" ")) check = false;
			}
		}
		return check;
	}
	
	//compares the two lists to check if the node-to-action pair already exists
	private Boolean checkNodes(Node node1, Node node2) {
		// first check state (keys)
	    if (node1.getKey().equals(node2.getKey())) {
	        // then check action equality (both elements)
	        return node1.getAction()[0] == node2.getAction()[0] &&
	               node1.getAction()[1] == node2.getAction()[1];
	    }
	    return false;
	}
	
	public void learningPhase() {
		Random rand = new Random();
		String[][] gameBoard = initialGame.initiateGame();
		List<Node> tempNodes= new ArrayList<>();
		String currentPlayer = "O";
		int reward = 0;
		
		//randomly placing X and O
		//playing
		while(!(winLoseTerminal(gameBoard)) && !(drawTerminal(gameBoard))) {
			Node node = new Node(); // set the node state 
			node.setState(gameBoard);

			if (currentPlayer.equals("O")) {
				int xO;
				int yO;
				do {
					xO = rand.nextInt(3);
					yO = rand.nextInt(3);
				}
				while(!(gameBoard[xO][yO].equals(" ")));
				gameBoard[xO][yO] = "O";//place O at an empty box
				currentPlayer = "X";//change player to the next player 
				
				tempNodes.add(node);//add the node to the list of nodes traveled to get to the winning state.
			}
			else if(currentPlayer.equals("X")) {
				int xX;
				int yX;
				do {
					xX = rand.nextInt(3);
					yX = rand.nextInt(3);
				}
				while(!(gameBoard[xX][yX].equals(" ")));
				gameBoard[xX][yX] = "X";
				node.setAction(xX, yX);//record the action that led us to the current game state.
				tempNodes.add(node);//add the node to the list of nodes traveled to get to the winning state.
				currentPlayer = "O";
			}
		}
		//when a winning state has been achieved we need to give a reward to the states
		if(winLoseTerminal(gameBoard)) { 
			if (currentPlayer.equals("X")) {
				reward = -1;
			}
			else{reward = 2;}
			
		}
		else if(drawTerminal(gameBoard)){
			reward = 0;
		}
		
		//Assigning the value to all the other nodes
		//1. check if the state and action pair already exists. If it does, increment the reward by the allocated reward
		//if the pair doesn't yet exist, assign it's reward and add it to the list.
		for (Node node1 : tempNodes) {
		    boolean found = false;
		    for (Node node2 : nodes) {
		        if (checkNodes(node1, node2)) {
		            node2.setReward(reward);
		            found = true;
		            break; // Stop after finding a match
		        }
		    }
		    if (!found) {
		        node1.setReward(reward);
		        nodes.add(node1);
		    }
		}
	}
	
	public List<Node> trainAgent() {
		//trains the agent n times
		for(int i = 0; i<numTrials; i++) {
			learningPhase();
		}
		
		//computing the list of the best state transtions
		Node node = new Node();
		for(Node node1: nodes) {
			node = node1;
			for(Node node2: nodes) {
				//checks if the states are the same using the key
				if(node1.getKey().equals(node2.getKey())){
					if(node1.getReward() <= node2.getReward() && node2.getReward() > 0) {
						node = node2;
					}
				}
			}
			
			//need to check if the state exists before adding it.
			if(!policy.contains(node)) {
				policy.add(node);
			}
		}
		
		for(Node nodetemp: policy) {
			System.out.println(nodetemp.getKey() + ":" + "("+ nodetemp.getAction()[0] + " , "+ nodetemp.getAction()[1] + ")" + nodetemp.getReward());
		}
		return policy;
	}
}
