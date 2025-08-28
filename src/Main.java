//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;
public class Main {
    public static void main(String[] args) {
         PriorityQueue<Integer> pq  = new PriorityQueue<>();

         pq.add(85);
        pq.add(25);
        pq.add(10);
        pq.add(12);
        pq.add(15);
        while(!pq.isEmpty()){
        System.out.println(pq.peek());
       pq.remove();
        }
    }
}