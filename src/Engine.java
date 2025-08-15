public class Engine {
    private String model;
    private int displacement; // 배기량
    private int horsepower;   // 마력
    private int rpm;          // 최대 마력 회전수
    private double efficiency;// 연비
    private String torque;    // 토크 (문자열로 간단하게)

    public Engine(String model, int displacement, int horsepower, int rpm, double efficiency, String torque) {
        this.model = model;
        this.displacement = displacement;
        this.horsepower = horsepower;
        this.rpm = rpm;
        this.efficiency = efficiency;
        this.torque = torque;
    }

    public void printSpec() {
        System.out.println("엔진 모델: " + model);
        System.out.println("배기량: " + displacement + "cc");
        System.out.println("최고 출력: " + horsepower + "마력 / " + rpm + "rpm");
        System.out.println("연비: " + efficiency + "km/L");
        System.out.println("최대 토크: " + torque);
    }
}
