public class Tire {
    private String spec;

    public Tire(String spec) {
        this.spec = spec;
    }

	public void printSpec() {
        System.out.println("타이어 규격: " + spec);
    }
	public static Tire tireA() {
		return new Tire("245/45R20");
	}
	public static Tire tireB() {
		return new Tire("275/40R20");
	}
}

