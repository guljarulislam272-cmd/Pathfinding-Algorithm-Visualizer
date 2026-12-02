import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BFS extends Pathfinding{
    private ArrayList<Node> finalPath;
    public BFS(Node[][]grid){
        super(grid);
        finalPath=new ArrayList<>();
    }
    public boolean findPath(Node start,Node end){
        if((start==null||end==null){
            return false;
        }
        finalPath.clear();
        for(int row=0;row<rows;row++){
            for(int col=0;col<cols;
            col++){
                grid[row][col].resetSearchData();
            }
        }
        Queue<Node> queue=new LinkedList<>();
        start.isVisited=true;
        queue.add(start);
        while(!queue.isEmpty()){
            Node current =queue.poll();
            if(current==end){
                finalPath=getPath(end);
                return true;

            }
            ArrayList<Node> neighbors=getNeighbors((current));
            for(Node neighbor : neighbors){
                if(!neighbor.isVisited){
                    neighbor.isVisited=true;
                    neighbor.parent=current;
                    queue.add(neighbor);

                }
            }
        }
        return false;
    }
    public ArrayList<Node>getFinalPath(){
        return finalPath;
    }

}
