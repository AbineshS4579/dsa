import java.util.*;
public class union {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        TreeSet<Integer> t=new TreeSet<>();
        t.add(3);
        t.add(2);
        t.add(4);
        t.add(5);
        t.add(8);
        Set<Integer> f=new TreeSet<>(),g=new TreeSet<>(t),r=new TreeSet<>(t);
        f.add(6);
        f.add(10);
        f.add(3);
        f.add(5);
        f.add(7);
        f.add(9);
        g.addAll(f);
        System.out.println(g);
        r.retainAll(f);
        System.out.println(r);

    }
}
