import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.*;

public class AdjacencyMatrix {

    private double[][] adjacencyMatrix;
    private int numberOfVertices;
    private static final int noEdge = 0;
    private ArrayList<String> vertices;
    private Set<String> existingVertices;

    public AdjacencyMatrix(int numberOfVertices) {
        this.numberOfVertices = numberOfVertices;
        this.adjacencyMatrix = new double[numberOfVertices][numberOfVertices];
        this.vertices = new ArrayList<String>();
        this.existingVertices = new HashSet<>();
    }

    /**
     * Adds a weight to the adjacency matrix
     * @param vertex the vertex you wish to add as a string
     * @param e the edge you wish to add as an edge object
     */
    public void addEdge(String vertex, Edge e) {
        if (!existingVertices.contains(vertex)) {
            existingVertices.add(vertex);
            vertices.add(vertex);
        }

        if (!existingVertices.contains(e.getVertex())) {
            existingVertices.add(e.getVertex());
            vertices.add(e.getVertex());
        }

        int i = vertices.indexOf(vertex);
        int j = vertices.indexOf(e.getVertex());
        adjacencyMatrix[i][j] = e.getWeight();
        adjacencyMatrix[j][i] = e.getWeight();
    }

    /**
     * Gives you the weight at a specific point in the data structure. If the weight doesn't exist it returns 0.
     * @param from The starting String you a going from.
     * @param to The String you wish to go to.
     * @return The weight at the specific point
     */
    public double getWeight(String from, String to) {
        if (existingVertices.contains(from) && existingVertices.contains(to)) {
            return adjacencyMatrix[vertices.indexOf(from)][vertices.indexOf(to)];
        }
        return noEdge;
    }

    /**
     * Tells you if a connection exists between two vertexes
     * @param from The starting vertex
     * @param to The vertex you are going to
     * @return A true or false value for if that connection exists.
     */
    public boolean hasEdge(String from, String to) {
        return getWeight(from, to) != noEdge;
    }

    /**
     * Prints out the Adjacency Matrix
     */
    public boolean printAdjacencyMatrix() {
        // Header row of letters
        System.out.print("   ");
        for (int i = 0; i < numberOfVertices; i++) {
            System.out.printf("%6s", vertices.get(i));
        }
        System.out.println();

        // Each row, labeled with its letter
        for (int i = 0; i < numberOfVertices; i++) {
            System.out.printf("%6s", vertices.get(i));
            for (int j = 0; j < numberOfVertices; j++) {
                System.out.printf("%6.2f", adjacencyMatrix[i][j]);
            }
            System.out.println();
        }

        return true;
    }

    /**
     * Does a breadth first search over an Adjacency matrix.
     * @param startVertex The starting vertex you wish to go over
     * @return The result of the search in the form [(first point), (second point), ... (last point)]
     */
    public String BFS(String startVertex) {


        ArrayList<String> listToPrint = new ArrayList<>();
        Set<String> explored = new HashSet<>();
        Queue<String> open = new LinkedList<>();


        open.add(startVertex);
        explored.add(startVertex);

        while (!open.isEmpty()) {
            String v = open.remove();
            int current = vertices.indexOf(v);
            listToPrint.add(v);

            for (int i = 0; i < numberOfVertices; i++) {
                String neighbor = vertices.get(i);

                    if (adjacencyMatrix[current][i] != noEdge && !explored.contains(neighbor)) {
                        explored.add(vertices.get(i));
                        open.add(vertices.get(i));
                    }
                }
            }

        return listToPrint.toString();
    }

    /**
     * Returns a hashmap of Dijkstra Algorithm with the key being the vertex of the dataset and the value being a DijkstraAlgorithmHelper which simply stores the inforamtion of a vertex with its distance and previous vertex with respect to
     * a starting vertex you have chosen.
     * @param startVertex the starting vertex you wish to use for the Algorithm.
     * @return the Hashmap with all of the values associated with each vertex.
     */
    public HashMap<String, DijkstraAlgorithmHelper> DijkstraAlgorithm(String startVertex) {
        if (!existingVertices.contains(startVertex)) {
            System.out.println("Starting vertex doesn't exist");
            return null;
        }

        HashMap<String, DijkstraAlgorithmHelper> list = new HashMap<>();
        for (String v : vertices) {
            list.put(v, new DijkstraAlgorithmHelper(v, null, Double.POSITIVE_INFINITY));
        }
        PriorityQueue<DijkstraAlgorithmHelper> minQueue = new PriorityQueue<>();

        list.get(startVertex).setDistance(0);
        minQueue.add(list.get(startVertex));
        while (!minQueue.isEmpty()) {
            DijkstraAlgorithmHelper current = minQueue.poll();
            for (int i = 0; i < numberOfVertices; i++) {
                String neighbor = vertices.get(i);
                if (adjacencyMatrix[vertices.indexOf(list.get(current.getVertex()).getVertex())][i] != noEdge) {
                    double alt = adjacencyMatrix[vertices.indexOf(list.get(current.getVertex()).getVertex())][i] + current.getDistance();
                    alt = BigDecimal.valueOf(alt).setScale(4, RoundingMode.HALF_UP).stripTrailingZeros().doubleValue();
                    if ( alt < list.get(neighbor).getDistance()) {
                        list.get(neighbor).setDistance(alt);
                        list.get(neighbor).setPrevious(current.getVertex());
                        minQueue.add(list.get(neighbor));
                    }
                }

            }
        }

        return list;
    }

    /**
     * Gives you a string you can use to print out the inforamtion that a Dijkstra Algorithm Hashmap may have.
     * @param list the Hashmap you wish to print out
     * @param startVertex the starting vertex associated with the hashmap created.
     * @return the string or information that exists in the hashmap.
     */
    public String DijkstraAlgorithmPrintOut(HashMap<String, DijkstraAlgorithmHelper> list, String startVertex) {


        DecimalFormat df = new DecimalFormat("#.####");
        StringBuilder infoToPrint = new StringBuilder("List of nodes: " + vertices.toString());
        infoToPrint.append("\nStarting Node: ").append(startVertex).append("\n");

        for (String v : vertices) {
            String distance = df.format(list.get(v).getDistance());
            while (v != startVertex) {
                if (Objects.equals(v, startVertex)) {
                    infoToPrint.append(v);
                } else {
                    infoToPrint.append(v).append(" <- ");
                }
                if (list.get(v).getPrevious() != null) {
                    v = list.get(v).getPrevious();
                } else {
                    break;
                }

            }
            infoToPrint.append(" distance: ").append(distance);
            infoToPrint.append("\n");

        }
        return infoToPrint.toString();
    }


}
