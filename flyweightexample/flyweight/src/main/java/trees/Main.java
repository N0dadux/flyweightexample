package trees;

import trees.extrinsic.Seasons;

public class Main {
    public static void main(String[] args) {
        Runtime runtime = Runtime.getRuntime();

        Seasons spring = new Seasons("Green", "Normal");
        Seasons summer = new Seasons("Green", "Normal");
        Seasons autumm = new Seasons("Orange", "Dying");
        Seasons winter = new Seasons("none", "No leaf");

        Forest forest = new Forest();

        for (int i = 0; i < 40000000; i++) {
            forest.CreateTree();
        }

        forest.changeSeason(spring);
        forest.changeSeason(summer);
        forest.changeSeason(autumm);
        forest.changeSeason(winter);
        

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