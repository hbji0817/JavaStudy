public class FuelTank {
    private int capacity;

    public FuelTank(int capacity) {
        this.capacity = capacity;
    }

    public void printSpec() {
        System.out.println("연료 탱크 용량: " + capacity + "L");
    }
}