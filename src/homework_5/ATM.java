package homework_5;

public class ATM {
    private int count20;
    private int count50;
    private int count100;

    // Конструктор: задаёт начальное количество купюр каждого номинала
    public ATM(int count20, int count50, int count100) {
        if (count20 < 0 || count50 < 0 || count100 < 0) {
            System.out.println("Ошибка: количество купюр не может быть отрицательным");
            count20 = Math.max(0, count20);
            count50 = Math.max(0, count50);
            count100 = Math.max(0, count100);
        }
        this.count20 = count20;
        this.count50 = count50;
        this.count100 = count100;
    }

    public void dep(int count20, int count50, int count100){
        if (count20 < 0 || count50 < 0 || count100 < 0) {
            System.out.println("Ошибка: количество купюр не может быть отрицательным");
            count20 = Math.max(0, count20);
            count50 = Math.max(0, count50);
            count100 = Math.max(0, count100);
        }
        this.count20 += count20;
        this.count50 += count50;
        this.count100 += count100;

        printDispensed();
    }

    public boolean withdraw(int sum) {
        if (sum <= 0 || sum % 10 != 0) {
            return false;
        }

        long total = 20L * count20 + 50L * count50 + 100L * count100;
        if (sum > total) {
            return false;
        }

        int max100 = Math.min(count100, sum / 100);

        // Перебираем количество купюр по 100 от большего к меньшему
        for (int hundred = max100; hundred >= 0; hundred--) {
            int rest = sum - hundred * 100;

            // Остаток выдаём купюрами по 50 и 20:
            // 50 * fifty + 20 * twenty = rest
            int fifty = Math.min(count50, rest / 50);

            // fifty должен иметь ту же чётность, что и rest / 10
            if ((fifty & 1) != ((rest / 10) & 1)) {
                fifty--;
            }
            if (fifty < 0) {
                continue;
            }

            int twenty = (rest - 50 * fifty) / 20;

            // Найдено допустимое сочетание купюр
            if (twenty <= count20) {
                count100 -= hundred;
                count50 -= fifty;
                count20 -= twenty;

                printDispensed(sum, hundred, fifty, twenty);
                return true;
            }
        }

        return false;
    }

    private void printDispensed(int sum, int hundred, int fifty, int twenty) {
        System.out.println("Выдано " + sum + " руб.:");
        if (hundred > 0) {
            System.out.println("  купюр по 100: " + hundred);
        }
        if (fifty > 0) {
            System.out.println("  купюр по 50: " + fifty);
        }
        if (twenty > 0) {
            System.out.println("  купюр по 20: " + twenty);
        }
    }

    public void printDispensed() {
        if (this.count100 > 0) {
            System.out.println("  купюр по 100: " + this.count100);
        }
        if (this.count50 > 0) {
            System.out.println("  купюр по 50: " + this.count50);
        }
        if (this.count100 > 0) {
            System.out.println("  купюр по 20: " + this.count100);
        }
    }



}
