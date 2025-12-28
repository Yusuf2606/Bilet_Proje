package proje.sort_search;

/**
 * İsme göre recursive insertion sort
 */
public class IsmeGoreSort {

    public static void recursiveInsertionSort(String[] isimArr, int sayi) {
        if (sayi == isimArr.length) {
            helperForRecursivePrintStringArray(isimArr);
            return;
        } else {
            String ce = isimArr[sayi];
            int k;
            for (k = sayi - 1; k >= 0 && ce.compareTo(isimArr[k]) < 0; k--) {
                isimArr[k + 1] = isimArr[k];
            }
            isimArr[k + 1] = ce;
            recursiveInsertionSort(isimArr, ++sayi);
        }
    }

    public static void helperForRecursiveInsertionSort(String[] isimArr) {
        recursiveInsertionSort(isimArr, 1);
    }

    public static void recursivePrintStringArray(String[] strArr, int konum) {
        if (konum == strArr.length) {
            System.out.println("Alfabetik Olarak Sıralandı.");
            return;
        } else {
            System.out.printf("%d.eleman %s  \n", (konum + 1), strArr[konum]);
            recursivePrintStringArray(strArr, ++konum);
        }
    }

    public static void helperForRecursivePrintStringArray(String[] strArr) {
        recursivePrintStringArray(strArr, 0);
    }
}
