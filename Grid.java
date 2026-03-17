public class Grid
{
	//Holds the grid for the Maze
	char[][] grid =
	{
		{'S', '.', 'X'},
		{'.', 'X', 'G'},
		{'.', '.', '.'}
	};

	//Display the Maze
	public void displayGrid(DFS dfs)
	{
		System.out.println("The Maze " + "(" + dfs.row + "x" + dfs.column + "):");
		for (int i = 0; i < grid.length; i++)
		{
			for (int k = 0; k < grid[i].length; k++)
			{
				System.out.print(grid[i][k] + " ");
			}
			System.out.println();
		}
	}
}