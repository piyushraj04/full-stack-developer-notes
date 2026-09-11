import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Shirt{
    Integer id;
    String brand;
    Integer size;
    Double price;

    Shirt(Integer id,String brand,Integer size,Double price){
        this.id = id;
        this.brand = brand;
        this.size = size;
        this.price = price;
    }

    public String toString(){
        return "Shirt [ id = "+id+", brand = "+brand+", size = "+size+", price = "+price+" ]";
    }

    public static void main(String[] args) {
        List<Shirt> list = new ArrayList<>();
        list.add(new Shirt(1, "levis", 38, 888.00));
        list.add(new Shirt(2, "levis", 48, 999.00));
        list.add(new Shirt(3, "roadster", 44, 555.00));

        Collections.sort(list, new Comparator<Shirt>() {
            @Override
            public int compare(Shirt s1,Shirt s2){
                return s1.brand.equals(s2.brand)?s1.price.compareTo(s2.price):s1.brand.compareTo(s2.brand);
            }
            
        });
        System.out.println(list);
    }
    
}