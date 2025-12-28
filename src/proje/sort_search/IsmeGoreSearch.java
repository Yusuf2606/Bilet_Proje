package proje.sort_search;

public class IsmeGoreSearch {

    public static void helperForRecursiveBinarySearch ( String [] firmaArr  , String anahtar ) {
        int konum = recursiveBinarySearch( firmaArr , anahtar , 0 , firmaArr.length -1 ) ;
        System.out.printf("Aradığınız otobüs %s %d. sırada. " , anahtar, (konum +1));
    }

    public static int recursiveBinarySearch ( String [] firmaArr , String anahtar ,
                                                   int alt , int ust  ) {
        if ( ust <= alt ) {
            return -alt -1 ;
        }
        int orta = ( ust + alt ) / 2 ;
        if ( anahtar.compareTo(firmaArr[orta]) < 0 ) {
            return recursiveBinarySearch ( firmaArr , anahtar , alt , orta -1 ) ;
        } else if ( anahtar.compareTo(firmaArr[orta]) == 0 ) {
            return orta;
        } else {
            return recursiveBinarySearch(firmaArr , anahtar , orta + 1 , ust ) ;
        }
    }

}
