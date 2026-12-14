import java.util.*;
public class hashmap {
    public static void main(String[] args){
        Map<Integer,String> m=new HashMap<>();
        m.put(1, "Java");
        m.put(2, "Python");
        m.put(3, "C++");
        m.put(4, "C++");
        m.put(5, "C++");
        for(Map.Entry<Integer,String> d:m.entrySet()){
            System.out.println(d.getValue()+"  "+d.getKey());
        }
        List<Integer> l=Arrays.asList(1,2,1,3,4,5,6,6,6,7,1,8,4,5);
        Map<Integer,Integer> n=new HashMap<>();
        for(int a:l){
            n.put(a,n.getOrDefault(a,0)+1);
        }
        System.out.println(n);

    }
}
