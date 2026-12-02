public class WastePoint {

    private String pointId;
    private int wasteLevel;

    public WastePoint(String pointId, int wasteLevel) {
        this.pointId = pointId;
        this.wasteLevel = wasteLevel;
    }

    public String getPointId() {
        return pointId;
    }

    public int getWasteLevel() {
        return wasteLevel;
    }

    public void updateWasteLevel(int wasteLevel) {
        this.wasteLevel = wasteLevel;
    }

    public String getPriority() {

        if (wasteLevel >= 80) {
            return "HIGH";
        } else if (wasteLevel >= 50) {
            return "MEDIUM";
        } else {
            return "LOW";
        }
    }

    public void displayInfo() {

        System.out.println(
            pointId +
            " - Waste: " +
            wasteLevel +
            "% - Priority: " +
            getPriority()
        );
    }
}