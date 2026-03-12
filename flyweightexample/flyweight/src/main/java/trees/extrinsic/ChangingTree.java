package trees.extrinsic;


public class ChangingTree {
    private String color;
    private String leafType;

    public ChangingTree(String color, String leafType) {
        this.color = color;
        this.leafType = leafType;
    }
          
    public ChangingTree() {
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
}
