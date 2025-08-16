public class Tire {
    private String spec;

    public Tire(String spec) {
        this.spec = spec;
    }

	public void printSpec() {
        System.out.println("타이어 규격: " + spec);
    }
	
}

