class Node1{
    int Data;
    Node1 left,right;
    Node1(int data){
        this.Data=data;
        left=right=null;
    }
}


public class treeHeight {
    public static int heightOfTree(Node1 root){

        if (root == null){
            return 0;
        }
        int leftHeight = heightOfTree(root.left);
        int rightHeight = heightOfTree(root.right);
        return 1 + Math.max(leftHeight, rightHeight);
    }

    public static void main(){
        Node1 root = new Node1(1);
        Node1 root.l
    }

}
