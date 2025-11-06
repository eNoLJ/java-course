package randomnicknamegenerator;

public class RandomNicknameGenerator {

    private String[] firstList = {"기철초풍", "멋있는", "재미있는"};
    private String[] secondList = {"도전적인", "노란색의", "바보같은"};
    private String[] thirdList = {"돌고래", "개발자", "오랑우탄"};

    public String create() {
        return firstList[(int) (Math.random() * firstList.length)] + " " +
                secondList[(int) (Math.random() * secondList.length)] + " " +
                thirdList[(int) (Math.random() * thirdList.length)];
    }

    public static void main(String[] args) {
        RandomNicknameGenerator randomNicknameGenerator = new RandomNicknameGenerator();
        System.out.println(randomNicknameGenerator.create());
    }
}
