package vectors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Vector implements Cloneable, Iterable<Double> {
    // Encapsulation: keep list private so no direct access
    private List<Double> coordinates = new ArrayList<>();

    // Parametrized Constructor  Doing --> When I create a new vector, I want to fill it with the numbers I give.
    public Vector(double[] values) {
        // for loop to take values of vector components one by one
        // takes the numbers I give (in an array --> when created new Vector object in main), And one by one, it puts them inside the vector’s own storage (the list) --> coordinates.
        // eg, values = {3, 4, 5} --> Index = { 0, 1, 2} --> Length = { 1, 2 ,3}

        // Normal for loop Version
        //for (int i = 0; i < values.length; i++) {
        //    coordinates.add(values[i]); // Get the number at position "i" and "Add that number into coordinates."
        //}

        // Enhanced for loop --> Doesn’t use an index, just gives you each value directly.
        for(double val : values) { // Take each number (val) inside values one by one
            coordinates.add(val); // puts that number into the vector’s list. Using add method defined in ArrayList
        }

    }

    // Get coordinate at index i
    public double get(int index) {
        return coordinates.get(index); // using get method defined in ArrayList
    }

    // Set coordinate at index i
    public void set(int index, double value) {
        coordinates.set(index, value); // using set method of ArrayList
    }

    // Return number of dimensions
    public int length() {
        return coordinates.size(); // using size method of ArrayList
    }

    // Add this vector with another vector
    public Vector add(Vector other) {
        if (this.length() != other.length()) { // comparing the size of vectors
            throw new IllegalArgumentException("Vectors must be same dimension");
        }
        // declare result --> new double array, which is for added version
        double[] result = new double[this.length()]; // [this.length] --> setting index value which will be same as "this" vector
        for (int index = 0; index < this.length(); index++) {
            result[index] = this.get(index) + other.get(index); // using get method of Vector
        }
        // Creating a new Vector --> result will be stored as a new Vector
        return new Vector(result);
    }

    // Clone: deep copy
    @Override
    public Vector clone() { // Using Vector type clone() instead of Object to avoid Typecast everytime
        // declare copy , Creates a new array
        double[] copy = new double[this.length()];
        for (int i = 0; i < this.length(); i++) { // Copies each element one by one
            copy[i] = this.get(i); // using get method of Vector
        }
        return new Vector(copy);
    }

    // String representation: <x1, x2, ... xn>
    @Override
    public String toString() {
        //return coordinates.toString(); // using toString method of ArrayList --> ArrayList itself already overrides toString() --> prints the list nicely like [3.0, 4.0, 5.0].

        // Print like this <x1, x2, ... xn>
        // substring(beginIndex, endIndex) --> from ArrayList
        // substring(1, ... -1) removes the square brackets.
        // will start from "1" index and end at the "second last" index.
        // it removes the 0th index of String which is "[" and last index of String which is "]".
        // **End index will be one less than "length" of the String.
        return coordinates.toString().substring(1,coordinates.toString().length()-1);
    }

    // Check equality with another vector
    // Check if two vectors have the same numbers in the same order. <3, 4> equals <3, 4>, but not <4, 3>.
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true; // same object (reference)
        if (o == null || getClass() != o.getClass()) // checking if not same class
            return false; // returning false means they have same class
        Vector other = (Vector) o; // Typecasting bcz o is of Object type --> making it Vector
        return this.coordinates.equals(other.coordinates); // checking list of v1 equals list of v2
    }

    // Iterator so we can use for-each loop
    @Override
    public Iterator<Double> iterator() {
        return coordinates.iterator(); // Using iterator method of Iterator class
    }
}








