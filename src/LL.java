class Node{
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        this.next = null;
    }

class LL{
     Node head;

     public void insertFirst(int data){
         Node newnode = new Node(data);
         if(head == null){
             head = newnode;
             return;
         }
         newnode.next = head;
         head = newnode;

     }

     public void printlist(){
         Node curr = head;
         while(curr!=null){
             System.out.println(curr.data+ " ");
             curr = curr.next;
         }

         System.out.println();
     }

}

}