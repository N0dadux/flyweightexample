package trees.intrinsic;

import trees.extrinsic.ChangingTree;

public class Tree {
    private boolean isAlive;

    public Tree(){
            this.isAlive = true;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void setAlive(boolean isAlive) {
        this.isAlive = isAlive;
    }
          
    // Muestra el estado de cada árbol.
    public void show(ChangingTree state){
        System.out.println(
            "Tree -> Color: " + state.getColor() +
            " Leaf: " + state.getLeafType()
        );
    }
}
