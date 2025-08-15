public class GenesisG90 {
    private Engine engine;
    private DriveSystem driveSystem;
    private FuelTank fuelTank;
    private Tire[] tires;

    public GenesisG90(Engine engine, DriveSystem driveSystem, FuelTank fuelTank, Tire[] tires) {
        this.engine = engine;
        this.driveSystem = driveSystem;
        this.fuelTank = fuelTank;
        this.tires = tires;
    }

    public void printSpec() {
        System.out.println("==== Genesis G90 스 ====");
        engine.printSpec();
        driveSystem.printSpec();
        fuelTank.printSpec();
        for (int i = 0; i < tires.length; i++) {
            System.out.println("타이어 " + (i + 1) + ":");
            tires[i].printSpec();
        }
        System.out.println("==========================");
    }
}
