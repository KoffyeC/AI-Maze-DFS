/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Runner
{
	public static void main(String[] args) {
		Grid g = new Grid();
		Node n = new Node(0,0);
		DFS dfs = new DFS(3, 3);

		//Resets the visited boolean array with the grid size and not the node position, before dfs is used.
		dfs.visited = new boolean[dfs.row][dfs.column]; //Help from ChatGPT

		g.displayGrid(dfs);

		System.out.println();

		System.out.println("Visited Nodes: ");
		dfs.Depth_First_Search(n, g);
	}
}
