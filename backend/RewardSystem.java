package backend;
public class RewardSystem {

    public static int calculateReward(String type,
                                      int quantity) {

        if(type.equalsIgnoreCase("wet")
                || type.equalsIgnoreCase("dry")) {

            return quantity * 10;
        }

        return quantity * 5;
    }
}