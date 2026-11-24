package FundamentalLessons.Arrays;

import java.util.ArrayList;

// ArrayLists are dynamic lists that store multiple objects (not primitives like int, double, or boolean)

public class ArrayListsTester {

    public static void main(String[] args) {
        ArrayList<String> animals = ArrayLists.createList();
        System.out.println(animals);

        ArrayLists.ShowIndex(animals);
        int index = ArrayLists.findIndex(animals, "blobfish");
        System.out.println("Index of blobfish: " + index);

        ArrayLists.modifyAnimals(animals);
        ArrayLists.replaceAll(animals, "pangolin", "platypus");
        System.out.println("After replacement: " + animals);
        ArrayLists.numberUtilities();
        ArrayLists.membershipCheck(animals);
        ArrayLists.copyList();
        ArrayLists.removeShortNames(animals);
        ArrayLists.removeAll(animals, "cat");
        System.out.println("After removing all instances of 'cat': " + animals);
        ArrayList<String> longNames = ArrayLists.longNames(animals);
        System.out.println("Long names: " + longNames);
    }
}
