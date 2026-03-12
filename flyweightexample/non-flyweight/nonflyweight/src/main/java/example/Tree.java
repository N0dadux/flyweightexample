package example;

public class Tree {
    private String color;
    private String leafType;
    private boolean isAlive;
          
    public Tree(String color, String leafType) {
        this.color = color;
        this.leafType = leafType;
        this.isAlive = true;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getLeafType() {
        return leafType;
    }
    
    public void setLeafType(String leafType) {
        this.leafType = leafType;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void setAlive(boolean isAlive) {
        this.isAlive = isAlive;
    }

}
