import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

class Product{
    String itemName;
    int itemPrice;
    public String toString(){
        return itemName+"="+itemPrice+"\n";
    }  
}
public class DemoLambda{
    public static void pojoLambda() {
        Product p1=new Product();
        p1.itemName="HP Pavillion";p1.itemPrice=45000;
         Product p2=new Product();
        p2.itemName="Mac Book";p2.itemPrice=120000; 
        Product p3=new Product();
        p3.itemName="Asus";p3.itemPrice=61000;
        List<Product> items=new ArrayList<>();
        items.add(p1);items.add(p2);items.add(p3);
        Collections.sort(items,(o1,o2)->o1.itemPrice-o2.itemPrice);
        System.out.println(items);
    }
public static void main(String[] args){
    List<Integer> alpha=new ArrayList<>();
    alpha.add(34);alpha.add(78);alpha.add(46);
    alpha.add(12);
    System.out.println(alpha);
    Collections.sort(alpha,(i1,i2)->i2-i1);
    System.out.println(alpha);
    pojoLambda(); 
}
}