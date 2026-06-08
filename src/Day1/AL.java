package Day1;
import java.util.ArrayList;

public class AL {
    public static void main(String[]args){
        ArrayList<String>movie=new ArrayList<>();
        movie.add("veerabhadrudu");
        movie.add("brothers");
        movie.add("24");
        movie.add("gajini");
        movie.add("singam");
        System.out.print(movie);
        movie.remove(0);
        System.out.println(movie);
        movie.set(2,"jhothika");
        System.out.println(movie);
        System.out.println(movie.get(1));
        System.out.println(movie.size());


    }
}
