import java.util.LinkedList;
public class DFS
{
	//Holds the length of the grid.
	int row;
	int column;

	// Holds the boolean value of if a node with a row and column have beem visited.
	//The visited array is a instance-level state that rembers what you gave it from the past runs.
	//      o So we need to clear it, and we do that in the runner.
	public boolean[][] visited;

	LinkedList<Node> parentStore = new LinkedList<>();

	//DFS constructor
	DFS(int r, int c)
	{
		this.row = r;
		this.column = c;
		visited = new boolean[row][column];
	}


	public boolean Depth_First_Search(Node n, Grid g)
	{
		Node temp = n;
		//If the DFS has found the goal, say the goal was found and exit the program):
		if (g.grid[n.getRow()][n.getColumn()] == 'G')
		{
			System.out.println();
			System.out.println("--------------------------------------");
			System.out.println("You have found the goal!");
			System.out.println("The location is at " + "(Row: " + n.getRow() + ", Column: " + n.getColumn() + ")");
			System.out.println("--------------------------------------");

			//Display the coordinates that lead you to the 'G' from the 'S'.
			//Help from ChatGPT
			while (temp != null)
			{
				parentStore.add(temp);
				temp = temp.parentNode;
			}

			System.out.println();
			System.out.println("How we got to the Goal from Start:");

			for (int i = parentStore.size() - 1; i >= 0 ; i--)
			{
				if (i == parentStore.size() - 1) // Help from ChatGPT
				{
					System.out.println(parentStore.get(i) + " ==> Start 'S' ");
				}

				else if (i == 0) // Help from ChatGPT
				{
					System.out.println(parentStore.get(i) + " ==> Goal 'G' ");
				}

				else
				{
					System.out.println(parentStore.get(i));
				}
			}

			//Clear the parentStore, so it doesn't store extra DFS values from older runs.
			parentStore.clear();

			return true; //end the function
		}


		//Mark the current Node as visited
		if (visited[n.getRow()][n.getColumn()] == false)
		{
			visited[n.getRow()][n.getColumn()] = true; //Current node is visited
			System.out.println("(Row: " + n.getRow() + ", Column: " + n.getColumn() + ") = Visited");
		}


		//Move right, left, up, and down
		if (n.getColumn() + 1 < g.grid[0].length) //move right
		{
			if (visited[n.getRow()][n.getColumn() + 1] == false && g.grid[n.getRow()][n.getColumn() + 1] != 'X')
			{
				Node currentNode = new Node(n.getRow(), n.getColumn() + 1); //Sets the current Node.

				/*
				 * Help from ChatGPT - "n" allows us to know how we got from one coordinate to another, so when we add one to either direction (up, down, left, right) we know where we came from?
				 * currentNode.parentNode is able to work because currentNode is an instance of the Node class and parentNode is its field.
				 */
				currentNode.parentNode = n;

				//Help from ChatGPT - This if statement ends ends this function if the current node returns true (meaning the goal was found).
				//The if statement simultaneously checks and calls the depth first search on the current node.
				if (Depth_First_Search(currentNode, g) == true)
				{
					return true;
				}
			}
		}


		if (n.getColumn() - 1 >= 0) //move left
		{
			if (visited[n.getRow()][n.getColumn() - 1] == false && g.grid[n.getRow()][n.getColumn() - 1] != 'X')
			{
				Node currentNode = new Node(n.getRow(), n.getColumn() - 1); //Sets the current Node.

				currentNode.parentNode = n;

				//Help from ChatGPT - This if statement ends ends this function if the current node returns true (meaning the goal was found).
				//The if statement simultaneously checks and calls the depth first search on the current node.
				if (Depth_First_Search(currentNode, g) == true)
				{
					return true;
				}
			}
		}


		if (n.getRow() + 1 < g.grid.length) //move down on the grid (visually down on the grid)
		{
			if (visited[n.getRow() + 1][n.getColumn()] == false && g.grid[n.getRow() + 1][n.getColumn()] != 'X')
			{
				Node currentNode = new Node(n.getRow() + 1, n.getColumn()); //Sets the current Node.

				currentNode.parentNode = n;

				//Help from ChatGPT - This if statement ends ends this function if the current node returns true (meaning the goal was found).
				//The if statement simultaneously checks and calls the depth first search on the current node.
				if (Depth_First_Search(currentNode, g) == true)
				{
					return true;
				}
			}
		}


		if (n.getRow() - 1 >= 0) //move up on the grid (visually up on the grid)
		{
			if (visited[n.getRow() - 1][n.getColumn()] == false && g.grid[n.getRow() - 1][n.getColumn()] != 'X')
			{
				Node currentNode = new Node(n.getRow() - 1, n.getColumn()); //Sets the current Node.

				currentNode.parentNode = n;

				//Help from ChatGPT - This if statement ends ends this function if the current node returns true (meaning the goal was found).
				//The if statement simultaneously checks and calls the depth first search on the current node.
				if (Depth_First_Search(currentNode, g) == true)
				{
					return true;
				}
			}
		}
		return false;
	}
}
