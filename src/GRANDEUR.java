
public class GRANDEUR {
	private Engine engine;
    private DriveSystem driveSystem;
    private FuelTank fuelTank;
    private Tire[] tires;
    
    public GRANDEUR() {
    	engine = new Engine("3.3 GDi", 3342, 290, 6200, 11.0, "34.3kg·m / 5000rpm");
    	driveSystem = new DriveSystem("FWD");
    	fuelTank = new FuelTank(70);

        tires = new Tire[4];
        tires[0] = new Tire("225/45R18");
        tires[1] = new Tire("225/45R18");
        tires[2] = new Tire("245/40R18");
        tires[3] = new Tire("245/40R18");
    			
    }
    
    public void printSpec() {
        System.out.println("==== Grandeur 스펙 ====");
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
