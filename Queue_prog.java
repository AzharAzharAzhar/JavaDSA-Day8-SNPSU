import java.util.LinkedList;
import java.util.Queue;

public class Queue_prog{
    public static void main(String[] args){
        Queue<Integer> Q_data = new LinkedList<>();

        Q_data.add(10);
        Q_data.add(21);
        Q_data.add(13);
        Q_data.add(45);

        while(Q_data.isEmpty() != true){
            int s = Q_data.remove();
            System.out.println(s);
        }
        Q_data.remove();
    }
}