
import java.util.*;

public class Main {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println();
        System.out.println("Welcome to the Adjacency List and Matrix operator program!\n");
        System.out.println("In this program you will be prompted to give a text document and the program will create that text document into a adjacency list and adjacency matrix.\n" +
                "It will display both of the data structures and how they are organized and then it will run a depth first search over that data structure from a point you select.\n" +
                "It will then ask you to select another. This new point will be the starting point for the program to run Dijkstra Algorithm over the data set.\n" +
                "It will then display the results of Dijkstra Algorithm for you as well.\n" +
                "The txt document has to be in the format of (Vertex as a letter + Vertex its connected to + weight of that connection)\n" +
                "An example is shown: A B 2\n" +
                "'A' represents the vertex 'B' the connecting vertex and '2' the weight.\n" +
                "The spaces between each variable is necessary for the program to run.\n" +
                "An example of what a full proper document will be listed below.\n" +
                        "A B 2\n" +
                        "A C 3\n" +
                        "A D 5.5\n" +
                        "B E 7\n" +
                        "C E 3\n" +
                        "D F 5\n" +
                        "E G 5\n" +
                        "E H 5.7\n" +
                        "F H 4.4\n" +
                        "F I 5\n" +
                        "G J 4.3\n" +
                        "H I 2.8\n" +
                        "H J 4"
                );
        System.out.println();
        System.out.println("What is the text document you wish to go over: ");

        String userInput = scanner.nextLine().toLowerCase();

        //getting the size of the data set to allow myself to create an adjacency matrix.
        int sizeOfDataSet = 0;
        try {
            ReadFile fileRes = new ReadFile(userInput);
            Set<String> explored = new HashSet<>();
            for (String line : fileRes.getLines()) {
                String[] words = line.split("\\s+");
                explored.add(words[0]);
                explored.add(words[1]);
            }
            sizeOfDataSet = explored.size();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println(Arrays.toString(e.getStackTrace()));
        }

        //initializing the data structures
        AdjacencyList al = new AdjacencyList();
        AdjacencyMatrix am = new AdjacencyMatrix(sizeOfDataSet);

        //Adding the information from the txt document into the data structures.
        try {
            ReadFile fileRes = new ReadFile(userInput);
            fileRes.addVertexToAdjacencyListFromTxt(userInput, al);
            fileRes.addVertexToAdjacencyMatrixFromTxt(userInput,am);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println(Arrays.toString(e.getStackTrace()));
        }

        //printing out the representation of the adjacency list
        System.out.println();
        System.out.println("This is what the Adjacency list looks like: ");
        al.printAdjacencyList();
        System.out.println();

        //printing out the representation of the adjacency matrix
        System.out.println("This is what the Adjacency Matrix looks like: ");
        am.printAdjacencyMatrix();
        System.out.println();

        //getting the point the user wishes to search over on these data structures and then printing out the breadth first search over the datastructures.
        System.out.println("What point in the data do you wish to start the depth first search (please enter a letter): ");
        String userInput2 = scanner.nextLine().toUpperCase();

        System.out.println("Adjacency list result: ");
        System.out.println(al.BFS(userInput2));

        System.out.println("Adjacency matrix result: ");
        System.out.println(am.BFS(userInput2));


        //Asking the user for the starting vertex for Dijkstra Algorithm and then printing out the representation of that information.
        System.out.println("What point in the data do you wish to select for the Dijkstra Algorithm (please enter a letter): ");
        String userInput3 = scanner.nextLine().toUpperCase();

        System.out.println("Result of Dijkstra Algorithm: ");
        System.out.println(am.DijkstraAlgorithmPrintOut(am.DijkstraAlgorithm(userInput3), userInput3));


        System.out.println("Thank you for using the Adjacency List and Matrix operator program.");
        System.out.println("Goodbye.");
    }
}
