package vectors;

// Testing / Demonstration class
public class VectorTest {
        public void run() {
                Vector v1 = new Vector(new double[]{3, 4});       // 2D vector <3,4>
                Vector v2 = new Vector(new double[]{1, 2});       // 2D vector <1,2>
                Vector v3 = new Vector(new double[]{5, -2, 3});   // 3D vector <5,-2,3>

                System.out.println("v1: " + v1);
                System.out.println("v2: " + v2);
                System.out.println("v3: " + v3);

                // Adding vectors
                Vector sum = v1.add(v2);
                System.out.println("v1 + v2 = " + sum);  // <4,6>

                // Equality
                System.out.println("v1 equals v2? " + v1.equals(v2));

                // Clone
                Vector copy = v1.clone();
                System.out.println("Cloned v1 : " + copy);

                // Iteration with for-each
                System.out.print("v3 elements: ");
                for (double val : v3) {
                        System.out.print(val + " ");
                }
        }
}