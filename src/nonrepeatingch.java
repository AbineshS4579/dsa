
import java.util.*;
public class nonrepeatingch {
public static void main(String[] args){
    Scanner s=new Scanner(System.in);
    String f=s.next();
    Map<Character,Integer> m=new HashMap<>();
    for(char c:f.toCharArray()){
        m.put(c,m.getOrDefault(c,0)+1);
    }
    for(Map.Entry<Character,Integer> g:m.entrySet()){
        if(g.getValue()==1){
            System.out.println(g.getKey());
            break;
        }
    }
    }
}
