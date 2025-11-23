public class Main {
    public static void main(String[] args) {

        int initialBalance = 100; //

        int topUpAmount = 1100; //

        int totalBalance = initialBalance + topUpAmount;

        int bonusRubles = 0;

        if (topUpAmount > 1000) {

            bonusRubles = topUpAmount / 100;
        }
        totalBalance += bonusRubles;

        System.out.println("Итоговый счет: " + totalBalance + " рублей");
        System.out.println("Бонусных рублей: " + bonusRubles);
    }
}
