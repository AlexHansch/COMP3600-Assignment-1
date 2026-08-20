public class my_attempt {
    public static int strongTeam(int[] friends) {
        int n = friends.length-1;

        //a and b represent current indexes. a + 1 & b + 1 represent team sizes
        int a = 0;
        int b = 0;

        while (friends[n - a] >= 2*(a+1)) {
            a++;
        }
        while (friends[n-a-b] >= 2*(b+1)) {
            b++;
        }
        return a + b;
    }

    static void main() {
        int[] arr1 = {2, 4, 4, 6, 6, 6, 8, 8};
        int[] arr2 = {2, 4, 4, 6, 8, 10, 12};
        int[] arr3 = {2, 2, 2, 2, 2, 2, 2, 2};
        int[] arr4 = {2, 2, 2, 2, 10, 10, 10, 10, 10};

        System.out.println(strongTeam(arr1));;
        System.out.println(strongTeam(arr2));
        System.out.println(strongTeam(arr3));
        System.out.println(strongTeam(arr4));
    }
}
