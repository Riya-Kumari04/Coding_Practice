import java.util.*;

public class UnionOfTwoArrays {
    public static ArrayList<Integer> findUnion(int a[], int b[]) {
        
        ArrayList<Integer> result = new ArrayList<>();
        int i = 0, j = 0;

        while(i < a.length && j < b.length) {

            if(a[i] < b[j]) {
                if(result.size() == 0 || result.get(result.size()-1) != a[i]) {
                    result.add(a[i]);
                }
                i++;
            }
            else if(a[i] > b[j]) {
                if(result.size() == 0 || result.get(result.size()-1) != b[j]) {
                    result.add(b[j]);
                }
                j++;
            }
            else { // a[i] == b[j]
                if(result.size() == 0 || result.get(result.size()-1) != a[i]) {
                    result.add(a[i]);
                }
                i++;
                j++;
            }
        }

        // remaining elements of a
        while(i < a.length) {
            if(result.size() == 0 || result.get(result.size()-1) != a[i]) {
                result.add(a[i]);
            }
            i++;
        }

        // remaining elements of b
        while(j < b.length) {
            if(result.size() == 0 || result.get(result.size()-1) != b[j]) {
                result.add(b[j]);
            }
            j++;
        }

        return result;
    }
}