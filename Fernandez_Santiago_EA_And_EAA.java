
public class Fernandez_Santiago_EA_And_EAA {

    public static void main(String[] args) {

    }

    public int GCD(int a, int b) {
        checkIfValidArgs(a, b);
        if (b % a == 0)
            return b;
        return GCD(b, a % b);
    }

    public int extendedEuclidianAlgorithm(int a, int b) {
        checkIfValidArgs(a, b);
        if (b % a == 0)
            return (b, 0, 1);
        
    }

    public void checkIfValidArgs(int a, int b) {
        if (a <= 0 || b <= 0)
            throw new IllegalArgumentException("Integers A and B must be positive values!");
    }

}