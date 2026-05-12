package dll;

import LinkedList.ll;

public class dl  {
    Node head;


    public void insertFirst(int val){
        Node node=new Node(val);
        node.next=head;
        node.prev=null;
        if(head!= null){
            head.prev=node;
        }head =node;
    }
    public void display(){
        Node node=head;
        System.out.print("Null -> ");
        while(node!=null){
            System.out.print(node.value +" -> ");
            node =node.next;
        }
        System.out.print("Null");
    }

    public void insertLast(int value){
        Node node =new Node(value);
        Node last=head;


        node.next=null;


        if(head==null){
            node.prev=null;
            head=node;
            return;
        }
        while(last.next!=null){
            last=last.next;
        }
        last.next=node;
        node.prev=last;
    }
    public Node find(int value){
        Node node=head;
        while(node!=null){
            if(node.value==value){

                return node;
            }
            node=node.next;
        }
        return null;
    }
     public void insert(int after,int val){
        Node p=find(after);

        if(p==null){
            System.out.println("doesnot exist");
            return;
        }

        Node node=new Node(val);
        node.next=p.next;
        p.next=node;
        node.prev=p;
        if(node.next!=null){
            //node.next.prev=node;
        }
     }




    private class Node{
        int value;
        Node next;
        Node prev;


        public Node(int val){
            this.value=val;
        }


        public Node(int val,Node next,Node prev){
            this.value=val;
            this.next=next;
            this.prev=prev;
        }
    }
}
