package LeetCode;

public class gasStation {
    public static void main(String[] args) {
        int[] gas = {1, 2, 3, 4, 5};
        int[] cost = {3, 4, 5, 1, 2};
        System.out.println(canCompleteCircuit(gas,cost));

    }

    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGain = 0;
        int curr = 0;
        int start = 0;
        for (int i = 0; i < gas.length; i++) {
            int net = gas[i] - cost[i];
            totalGain += net;
            curr += net;

            if (curr < 0) {
                curr = 0;
                start = i + 1;
            }


        }
        return totalGain >= 0 ? start : -1;


    }
}
