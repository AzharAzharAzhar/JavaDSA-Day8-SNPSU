class Node{
    int Data;
    Node left;
    Node right;
    Node(int data){
        this.Data = data;
        this.left=null;
        this.right = null;
    }
}

public class Tree_P1 {
        public static void main(){
        Node root = new Node(12);
        root.left = new Node(21);
        root.right = new Node(22);
        System.out.println(root.Data +" " + root.left.Data+" "+root.right.Data);
    }

}
