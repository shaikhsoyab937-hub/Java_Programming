import java.util.*;

class Program410
{
    public static void main(String A[])
    {
        ArrayList <String> aobj = new ArrayList<String>(10);

        aobj.add("PPA");
        aobj.add("LB");
        aobj.add("Python");
        aobj.add("LSP"); 
        aobj.add("Algular");

        System.out.println(aobj);                           //[PPA,LB,Python,LSP,Algular]
        System.out.println(aobj.size());                    // 5
        System.out.println(aobj.contains("JAVA"));              // false
         System.out.println(aobj.contains("LSP"));            // true
        System.out.println(aobj.get(2));                    // Python

        aobj.remove(2);                                    // [PPA,LB,LSP,Algular]
        System.out.println(aobj); 
        
    }
}