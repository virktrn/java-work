package LinkedList;

public class ll {



    private Node head;
    private Node tail;

    private int size;
    public ll(){
        this.size=0;
    }
    public void insertFirst(int val){
        Node node=new Node(val);
        node.next=head;
        head=node;

        if(tail==null){
            tail=head;
        }

        size+=1;
    }
    public void insertLast(int val){
        if(tail==null){
            insertFirst(val);
        }
        Node node=new Node(val);
        tail.next=node;
        tail=node;
        size++; 
    }

    public void  insert(int val,int index){
        if(index==0){
            insertFirst(val);
            return;
        }
        if(index==size){
            insertLast(val);
        }
        Node temp=head;
        for(int i=1;i<index;i++){
            temp=temp.next;
        }
        Node node=new Node(val,temp.next) ;
        temp.next=node;
        size++;
    }

    public int deleteFirst(){
        int val=head.val;
        head=head.next;
        if(head==null){
            tail=null;
        }
        size--;
        return val;
    }

     public int deleteLast(){
        if(size<=1){
            return deleteFirst();
        }
        Node secondLast=get(size-2);
        int val= tail.val;
        tail=secondLast;
        tail.next=null;
        return val;
     }
     public int delete(int index){
        if(index==0){
            return deleteFirst();
        }
        if(index==size-1){
            return deleteLast();
        }
        Node prev=get(index-1);
        int value= prev.next.val;
        prev.next=prev.next.next;
        return value;
     }

    public Node get(int index){
        Node node=head;
        for(int i=0;i<index;i++){
            node=node.next;
        }
        return node;
    }

    public Node find(int value){
        Node node=head;
        while(node!=null){
           if(node.val==value){

               return node;
           }
           node=node.next;
        }
        return null;
    }
    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val + " ->");
            temp=temp.next;
        }
        System.out.print("null");
    }



    private class Node{
        private int val;
        private Node next;

        public Node(int value){
            this.val=value;
        }

        public Node(int value,Node next){
            this.val=value;
            this.next=next;
        }
    }
}
