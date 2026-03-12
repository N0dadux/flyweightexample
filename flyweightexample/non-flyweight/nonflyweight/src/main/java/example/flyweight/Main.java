package example.flyweight;

import java.util.ArrayList;


import example.Tree;

public class Main {
    public static void main(String[] args) {
        Runtime runtime = Runtime.getRuntime();

        ArrayList<Tree>  forest = new ArrayList<Tree>();

        Seasons spring = new Seasons("Green", "Normal");
        Seasons summer = new Seasons("Green", "Normal");
        Seasons autumm = new Seasons("Orange", "Dying");
        Seasons winter = new Seasons("none", "No leaf");


        for (int i = 0; i < 40000000; i++) {
            Tree tree = new Tree("rose","saontehuau");
            forest.add(tree);
        }

        for (int index = 0; index < forest.size(); index++) {
            forest.get(index).setColor(spring.getColor());
            forest.get(index).setColor(summer.getColor());
            forest.get(index).setColor(autumm.getColor());
            forest.get(index).setColor(winter.getColor());
        }
 
        // Convert bytes to megabytes for readability
        long totalMemoryMB = runtime.totalMemory() / (1024 * 1024);
        long freeMemoryMB = runtime.freeMemory() / (1024 * 1024);
        long maxMemoryMB = runtime.maxMemory() / (1024 * 1024);
        long usedMemoryMB = totalMemoryMB - freeMemoryMB;
 
        System.out.println("Memory Usage (MB):");
        System.out.println("Total: " + totalMemoryMB);
        System.out.println("Free: " + freeMemoryMB);
        System.out.println("Used: " + usedMemoryMB);
        System.out.println("Max: " + maxMemoryMB);
    }
}