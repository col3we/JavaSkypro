public class Main {
    public static void main(String[] args) {

        int firstFriday = 4;
        for (int day = 1; day <= 31; day++) {
            if ((day - firstFriday) % 7 == 0 && day >= firstFriday) {
                System.out.println("Сегодня пятница, " + day + "-е число. Необходимо подготовить отчет");
            }
        }

        int distance = 0;
        do {
            System.out.println("Держитесь! Осталось " + (42195 - distance) + " метров");
            distance += 500;
        } while (distance < 42195);

        for (int dist = 0; dist < 42195; dist += 500) {
            System.out.println("Держитесь! Осталось " + (42195 - dist) + " метров");
        }

        int budget = 1000;

        int dayWhile = 1;
        int moneyWhile = budget;
        int daysCountWhile = 0;
        while (moneyWhile > 0) {
            if (dayWhile % 5 == 0) {
                dayWhile++;
                continue;
            }
            moneyWhile -= 100;
            if (moneyWhile >= 0) {
                daysCountWhile = dayWhile;
            }
            dayWhile++;
        }
        System.out.println("Количество дней парковки (while): " + daysCountWhile);

        int moneyFor = budget;
        int daysCountFor = 0;
        for (int dayFor = 1; moneyFor > 0; dayFor++) {
            if (dayFor % 5 == 0) {
                continue;
            }
            moneyFor -= 100;
            if (moneyFor >= 0) {
                daysCountFor = dayFor;
            }
        }
        System.out.println("Количество дней парковки (for): " + daysCountFor);

        int month = 0;
        double total = 0;
        while (true) {
            month++;
            total += 15000;
            if (month % 6 == 0) {
                total += total * 0.07;
            }
            System.out.printf("Месяц %d, сумма накоплений %.2f\n", month, total);
            if (total >= 12000000) {
                break;
            }
        }

        int charge = 20;
        int minute = 0;
        int overheats = 0;

        while (charge < 100 && overheats <= 3) {
            minute++;

            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Перегрев! Зарядка прервана на 2 минуты.");

                if (overheats > 3) {
                    System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                    break;
                }

                minute += 2;
                continue;
            }

            charge += 2;
        }

        System.out.println("Время зарядки составило " + minute + " минут");
    }
}