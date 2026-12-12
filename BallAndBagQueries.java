package skillrack;
import java.util.*;

public class BallAndBagQueries {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int q = sc.nextInt();

        Map<Integer, Integer> map = new HashMap<>();

        int distinct = 0;

        while (q-- > 0) {

            int type = sc.nextInt();

            if (type == 1) {
                int x = sc.nextInt();

                if (!map.containsKey(x)) {
                    distinct++;
                }

                map.put(x, map.getOrDefault(x, 0) + 1);
            }

            else if (type == 2) {
                int x = sc.nextInt();

                int count = map.get(x);

                if (count == 1) {
                    map.remove(x);
                    distinct--;
                } 
                else {
                    map.put(x, count - 1);
                }
            }

            else {
                System.out.println(distinct);
            }
        }

        sc.close();
    }
}

