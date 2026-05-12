package Tree;

import java.util.Scanner;

public class BinaryTree {
    public BinaryTree(){

    }
    private static class Node{
        int value;
        Node left;
        Node right;

        public Node(int value){
            this.value=value;
        }
    }

    private Node root;
    public void populate(Scanner scanner){
        System.out.println("enter root node");
        int value=scanner.nextInt();
        root=new Node(value);
        populate(scanner,root);
    }

    public void populate(Scanner scanner,Node node){
        System.out.println("do you want left child of  " +node.value);
        Boolean left=scanner.nextBoolean();
        if(left){
            System.out.println("enter value of left child of " +node.value );
            int value=scanner.nextInt();
            node.left=new Node(value);
            populate(scanner,node.left);
        }
        System.out.println("do you want right child of "+node.value);
        Boolean right=scanner.nextBoolean();
        if(right){
            System.out.println("enter value of right child of  "+node.value);
            int value=scanner.nextInt();
            node.right=new Node(value);
            populate(scanner,node.right);
        }
    }
    public void display(){
        display(this.root," ");
    }
    private void display(Node node,String indent){
        if(node==null){
            return;
        }
        System.out.println(indent +node.value);
        display(node.left,indent +"\t");
        display(node.right,indent +"\t");
    }

}
