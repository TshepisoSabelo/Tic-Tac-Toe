public class Node {
	//keeps track of the state-action pair
	private String[][] state;
	private int[] action;
	private int reward;
	private String key;
	
	public Node() {
		state = new String[3][3];
		action = new int[2];
		reward = 0;
	}
	
	public void setReward(int reward) {
		this.reward += reward;
	}
	public int getReward() {
		return this.reward;
	}
	
	public void setAction(int x, int y) {
		this.action[0] = x;
		this.action[1] = y;
	}
	
	public int[] getAction() {
		return this.action;
	}
	
	public String[][] getState(){
		
		return this.state;
	}
	
	public void deepCopy(Node node) {
		this.setState(node.getState());
		this.setAction(node.getAction()[0], node.getAction()[1]);
		this.setReward(node.getReward());
	}
	
	public void setState(String[][] state) {
		for(int r = 0 ; r<3; r++) {
			for(int c = 0; c<3; c++) {
				this.state[r][c] = state[r][c];
			}
		}

	    StringBuilder sb = new StringBuilder(); // fresh builder

	    for (int r = 0; r < 3; r++) {
	        for (int c = 0; c < 3; c++) {
	            sb.append(state[r][c]);
	        }
	    }

	    this.key = sb.toString(); // store final key
	}
	
	public String getKey() {
		return (this.key);
	}
	
	@Override
	public boolean equals(Object o) {
	    if (this == o) return true;
	    if (o == null || getClass() != o.getClass()) return false;
	    Node node = (Node) o;
	    return key.equals(node.key);  // compare by key
	}
	
	@Override
	public int hashCode() {
	    return key.hashCode();
	}
}
