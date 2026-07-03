class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class Linked{
        Node head;
        public void add(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
        }else{
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
         temp.next=newNode;
    }
}
public void delete(int value){
    if(head==null){
        return;
    }
    if(head.data==value){
        head=head.next;
        return;
    }
    Node temp=head;
    while(temp.next!=null){
        if(temp.next.data==value){
            temp.next=temp.next.next;
            return;
        }
        temp=temp.next;
    }
}
public void printList(){
    Node temp=head;
    while(temp!=null){
        System.out.print(temp.data+" -> ");
        temp=temp.next;
    }
    System.out.println("null");
}
public static void main(String args[]){
    Linked s=new Linked();
    s.add(5);
    s.add(7);
    s.add(26);
    s.printList();
     s.delete(7);
     s.delete(6);
    s.printList();
}
}