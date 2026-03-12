package example.flyweight;

public class Seasons {
    private String color;
    private String leafType;
          
          
    public Seasons(String color, String leafType) {
        this.color = color;
        this.leafType = leafType;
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
