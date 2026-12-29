import java.util.*;

class Program411
{
    public static void main(String A[])
    {
        ArrayList <Float> aobj = new ArrayList<Float>();

        aobj.add(10.5f);
        aobj.add(20.5f);
        aobj.add(30.5f);
        aobj.add(40.5f); 
        aobj.add(50.5f);

        System.out.println(aobj);                           //[10.5,20.5,30.5,40.5,50.5]
        System.out.println(aobj.size());                    // 5
        System.out.println(aobj.contains(30.5f));              // True 
         System.out.println(aobj.contains(75.5f));            // False
        System.out.println(aobj.get(2));                    // 30.5

        aobj.remove(1);                                    // [10.5,30.5,40.5,50.5]
        System.out.println(aobj); 
        
    }
}