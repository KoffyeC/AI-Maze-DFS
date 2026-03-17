/*
 * The node class is the position of the maze runner on the map.
 * It doesn't move the maze runner, but only defines where it is standing.
 */
public class Node
{
	//Holds the column and the row
	int row;
	int column;

	//This is the parent node that will hold the neighbor nodes from start to the goal.
	Node parentNode;
	Node parentHolder; //Hold the values of the parent node to reverse them later on.


	//Constructor for the row and column with row and column as the arguments.
	Node(int row, int column)
	{
		this.row = row;
		this.column = column;
	}


	//Retrieve the row and column of the node.
	public int getRow()
	{
		return this.row;
	}

	public int getColumn()
	{
		return this.column;
	}


	//Set the position of the node for when it needs to be moved
	public void setRow(int newRow)
	{
		this.row = newRow;
	}

	public void setColumn(int newColumn)
	{
		this.column = newColumn;
	}

	//Help from ChatGPT
	@Override //We are adding a overidden toString() method to define for node how it should print as a toString by overriding the original toString method.
	public String toString()
	{
		return "(Row: " + row + ", Column:" + column + ")";
	}

}