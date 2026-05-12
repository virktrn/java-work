package Tree;

import java.util.Scanner;

public class Main {
    static void main() {
//        Scanner scanner=new Scanner(System.in);
//        BinaryTree tree=new BinaryTree();
//        tree.populate(scanner);
//        tree.display();
        BST tree =new BST();
        int [] nums={6,4,2,9,7,3,6,7,1};
        tree.populate(nums);
        tree.display();
    }
}
