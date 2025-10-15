class Main {
    public static void main(String[] args) {
        int[] spending = new int[]{10000, 9000, 40000, 5000, 7000};
        int spendingSum = 0;
        for (int j : spending) {
            spendingSum += j;
        }
        System.out.println("Сумма трат за месяц составила " + spendingSum + " рублей");

        int[] spending2 = new int[]{10000, 9000, 40000, 5000, 7000};
        int maxSpending = 0;
        int minSpending = spending2[0];
        for (final int current : spending2) {
            if (current > maxSpending) {
                maxSpending = current;
            }
            if (current < minSpending) {
                minSpending = current;
            }
        }
        System.out.println("Минимальная сумма трат за неделю составила " + minSpending + " рублей. Максимальная сумма трат за неделю составила " + maxSpending + " рублей");

        int[] spending3 = new int[]{10001, 9000, 40000, 5000, 7000};
        double spendingSum2 = 0;
        for (int j : spending3) {
            spendingSum2 += j;
        }
        System.out.println("Средняя сумма трат за месяц составила " + spendingSum2 / spending3.length + " рублей");

        char[] reverseName = {'n', 'a', 'v', 'I', ' ', 'v', 'o', 'n', 'a', 'v', 'I'};

        for (int i = 0; i < reverseName.length / 2; i++) {
            char temp = reverseName[i];
            reverseName[i] = reverseName[reverseName.length - 1 - i];
            reverseName[reverseName.length - 1 - i] = temp;
        }

        System.out.println(reverseName);
    }
}