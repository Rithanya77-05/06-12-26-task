package oop;

/** Runs all four demos one after another. Each one can also be run on its own. */
public class Main {

    public static void main(String[] args) {
        System.out.println("##### FOUR PRINCIPLES OF OOP - BANK MINI PROJECT #####\n");

        EncapsulationDemo.run();
        InheritanceDemo.run();
        PolymorphismDemo.run();
        AbstractionDemo.run();

        System.out.println("Done.");
    }
}
