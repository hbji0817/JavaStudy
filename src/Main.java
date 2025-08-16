public class Main {
    public static void main(String[] args) {
        // GenesisG90 객체 생성 → 부품 속은 GenesisG90 클래스에서 이미 채워짐
        GenesisG90 g90 = new GenesisG90();
        g90.printSpec();  // 출력만 수행
        
        GRANDEUR grandeur = new GRANDEUR();
        grandeur.printSpec();
    }
}