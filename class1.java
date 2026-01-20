// # question1
// # given n array , count  no. of element greater than itself 
public class class1 {
    public static void main(String[] args) {
        int[] arr = {-3,2,6,8,4,8,5};
        int count = 0;
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            boolean hasGreater = false;
           for (int j = 0; j < n; j++) {
                if (arr[j] > arr[i]) {
                    hasGreater = true;
                    break;
                }
            }
            if (hasGreater) {
                count++;
            }
        }
        System.out.println("MAX element of itself is:" + count);
    }
}

//observation :- for every max element there won't be any greater than itself

// psudo code:- 
// step1:- Iterate and find max element
// step2:- Iterate and get the number of element
// step3:- increament the count 
