public class DriveSystem {
    private String type;

    public DriveSystem(String type) {
        this.type = type;
    }

    public void printSpec() {
        System.out.println("구동 방식: " + type);
    }
}