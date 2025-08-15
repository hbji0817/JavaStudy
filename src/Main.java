public class Main {
    public static void main(String[] args) {
        Engine engine = new Engine("3.5T-GDi", 3470, 380, 5800, 9.3, "54.0kg·m / 1,300~4,500rpm");
        DriveSystem drive = new DriveSystem("AWD");
        FuelTank tank = new FuelTank(73);
        Tire[] tires = {
            Tire.tireA(),
            Tire.tireA(),
            Tire.tireB(),
            Tire.tireB()
        };

        GenesisG90 g90 = new GenesisG90(engine, drive, tank, tires);
        g90.printSpec();
    }
}

