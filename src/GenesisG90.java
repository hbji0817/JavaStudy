public class GenesisG90 {
    private Engine engine;
    private DriveSystem driveSystem;
    private FuelTank fuelTank;
    private Tire[] tires;

    public GenesisG90() {
        // 부품 객체 생성
        engine = new Engine("3.5T-GDi", 3470, 380, 5800, 9.3, "54.0kg·m / 1,300~4,500rpm");
        driveSystem = new DriveSystem("AWD");
        fuelTank = new FuelTank(73);

        // 타이어 생성 + 스펙 입력
        tires = new Tire[4];
        tires[0] = new Tire("245/45R20");
        tires[1] = new Tire("245/45R20");
        tires[2] = new Tire("275/40R20");
        tires[3] = new Tire("275/40R20");
    }

    public void printSpec() {
        System.out.println("==== Genesis G90 스펙 ====");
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
