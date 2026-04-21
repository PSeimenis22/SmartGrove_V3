package Polymorphism;


public class LowYieldException extends Exception {

    // This constructor takes a custom error message
    public LowYieldException(String message) {

        // super(message) sends the text to the main Exception class so it can be printed in the console later
        super(message);
    }
}