package spartavendingmachine;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

public class VendingMachine {

    private final Map<String, Integer>  menus = Map.of(
            "사이다", 1700,
            "콜라", 1900,
            "식혜", 2500,
            "솔의눈", 3000
    );

    public String getMenuList() {
        StringBuilder sb = new StringBuilder();

        for(String key : menus.keySet()) {
            sb.append(key)
                    .append(" ")
                    .append(menus.get(key))
                    .append("원")
                    .append("\n");
        }

        return sb.toString();
    }

    public boolean containsMenu(String menu) {
        return menus.containsKey(menu);
    }

    public int getMenuPrice(String menu) {
        return menus.get(menu);
    }

    public static void main(String[] args) {
        VendingMachine machine = new VendingMachine();
        System.out.println(machine.getMenuList());

        Scanner sc = new Scanner(System.in);
        String menu = sc.nextLine();
        if (!machine.containsMenu(menu)) {
            System.out.println("해당 메뉴는 존재하지 않습니다.");
            System.exit(0);
        }

        System.out.println("지불할 금액을 입력해 주세요");
        int money = sc.nextInt();
        if (machine.getMenuPrice(menu) > money) {
            System.out.println("돈이 부족합니다.");
            System.exit(0);
        }

        int remain = money - machine.getMenuPrice(menu);
        System.out.println("잔액: " + remain);
    }
}
