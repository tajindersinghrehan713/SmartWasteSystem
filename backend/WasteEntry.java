package backend;
public class WasteEntry {

    String type;
    int quantity;
    int rewardPoints;
    boolean verified;

    WasteEntry(String type,
               int quantity,
               int rewardPoints,
               boolean verified) {

        this.type = type;
        this.quantity = quantity;
        this.rewardPoints = rewardPoints;
        this.verified = verified;
    }
}