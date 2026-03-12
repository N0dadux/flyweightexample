package trees;

import java.util.ArrayList;

import trees.extrinsic.ChangingTree;
import trees.extrinsic.Seasons;
import trees.intrinsic.Tree;

public class Forest {
    private ChangingTree changingForest;
    private ArrayList<Tree> forest;
    public long totalMemoryMB;

          
    public Forest(){
        this.changingForest = new ChangingTree();
        this.forest = new ArrayList<>();
    }
          
    public void CreateTree(){
        Tree tree = new Tree();
          forest.add(tree);
    }
          
    public void changeSeason(Seasons season){
        this.changingForest.setColor(season.getColor());
        this.changingForest.setLeafType(season.getLeafType());
    }

    // Muestra el estado de cada arbol.
    public void showForest(){
        for(Tree tree : forest){
            tree.show(changingForest);
        }
    }

    public ArrayList<Tree> getForest() {
        return forest;
    }
}
