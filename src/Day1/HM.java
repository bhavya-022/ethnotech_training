package Day1;
import java.util.HashMap;
import java.util.Map;

public class HM {
    public static void main(String[]args){
        HashMap<String,Integer>map=new HashMap<>();
        map.put("house1",1);
        map.put("house2",3);
        map.put("house3",4);
        map.put("house4",5);

        for(String key:map.keySet()){
            System.out.println(key+" :"+map.get(key));
        }
        for(Map.Entry<String,Integer>entry:map.entrySet()){
            System.out.println(entry.getKey()+" :"+entry.getValue());

        }
        System.out.println(map.putIfAbsent("house0",100));




    }
}
