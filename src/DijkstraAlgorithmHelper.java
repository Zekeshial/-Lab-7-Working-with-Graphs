import java.util.Objects;

public class DijkstraAlgorithmHelper implements Comparable<DijkstraAlgorithmHelper>{

    private String vertex;
    private String previous;
    private double distance;



    public DijkstraAlgorithmHelper(String vertex, String previous, double distance) {
        this.vertex = vertex;
        this.previous = previous;
        this.distance = distance;
    }

    public String getVertex() {
        return vertex;
    }

    public void setVertex(String vertex) {
        this.vertex = vertex;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public String getPrevious() {
        return previous;
    }

    public void setPrevious(String previous) {
        this.previous = previous;
    }

    @Override
    public boolean equals(Object obj) {
        // 1. Check for reference equality (fast path)
        if (this == obj) return true;

        // 2. Check for null and ensure exact class match
        if (obj == null || getClass() != obj.getClass()) return false;

        // 3. Cast the object to the correct type
        DijkstraAlgorithmHelper other = (DijkstraAlgorithmHelper) obj;

        // 4. Compare relevant fields
        return distance == other.distance;
    }

    @Override
    public int hashCode() {
        // Use Objects.hash to safely compute hash values based on the same fields used in equals()
        return Objects.hash(distance);
    }

    @Override
    public int compareTo(DijkstraAlgorithmHelper o) {
        return Double.compare(this.distance, o.getDistance());
    }
}
