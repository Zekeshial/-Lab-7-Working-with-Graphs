import java.util.Objects;

public class DijkstraAlgorithmHelper {

    private String previous;
    private double weight;



    public DijkstraAlgorithmHelper(String previous, double weight) {
        this.previous = previous;
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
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
        return weight == other.weight &&
                Objects.equals(previous, other.previous);
    }

    @Override
    public int hashCode() {
        // Use Objects.hash to safely compute hash values based on the same fields used in equals()
        return Objects.hash(weight, previous);
    }


}
