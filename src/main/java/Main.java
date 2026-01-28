public class Main {

    public static void main(String[] args) {

        System.out.println("Exercise 1");
        int a = 500000000;
        byte b = 100;
        short c = 30009;
        long d = 33232L;
        float f = 3.14f;
        double g = 3.143223232;
        System.out.println("Значение переменной 'a' с типом int равно - " + a);
        System.out.println("Значение переменной 'b' с типом byte равно - " + b);
        System.out.println("Значение переменной 'c' с типом short равно - " + c);
        System.out.println("Значение переменной 'd' с типом long равно - " + d);
        System.out.println("Значение переменной 'f' с типом float равно - " + f);
        System.out.println("Значение переменной 'g' с типом double равно - " + g);
        System.out.println("_______________");

        System.out.println("Exercise 2");
        double g2 = 27.12;
        long d2 = 987678965549L;
        float f2 = 2.786f;
        short c2 = 569;
        int e = -159;
        int a1 = 27897;
        byte b2 = 67;
        System.out.println("_______________");

        System.out.println("Exercise 3");
        short lp = 23;
        short as = 27;
        short ea = 30;
        short pepper = 480;
        int list = pepper / (lp + as + ea);
        System.out.printf("На каждого ученика рассчитано %s листов бумаги%n", list);
        System.out.println("_______________");

        System.out.println("Exercise 4");
        int kolvo = 16;
        int tempo0 = 2;
        int tempo1 = 20;
        int tempo2 = 1; //1day
        int tempo3 = 3; //3day
        int tempo4 = 30; //30days

        int kol1min = kolvo / tempo0;
        int kol20 = kol1min * tempo1;
        int kol1day = kol1min * tempo2 * 24 * 60;
        int kol3day = kol1min * tempo3 * 24 * 60;
        int kol30day = kol1min * tempo4 * 24 * 60;

        System.out.printf("За 20 минут машина произвела %s штук бутылок%n", kol20);
        System.out.printf("За в сутки машина произвела %s штук бутылок%n", kol1day);
        System.out.printf("За 3 дня машина произвела %s штук бутылок%n", kol3day);
        System.out.printf("За 1 месяц машина произвела %s штук бутылок%n", kol30day);
        System.out.println("_______________");

        System.out.println("Exercise 5");
        int allPaint = 120;
        int oneWhite = 2;
        int oneBrown = 4;
        int allCab = allPaint / (oneWhite + oneBrown);
        int allWhite = allCab * oneWhite;
        int allBrown = allCab * oneBrown;

        System.out.printf("В школе, где %s классов, нужно %s банок белой краски и %s банок коричневой краски%n", allCab, allWhite,
                          allBrown);
        System.out.println("_______________");

        System.out.println("Exercise 6");
        short banan = 80;
        short milk = 105;
        short iceCream = 100;
        short egg = 70;

        int allDish = 5 * banan + 2 * milk + 2 * iceCream + 4 * egg;
        double allDishKg = (double) allDish / 1000;

        System.out.printf("В блюде находится %s грамм или %s кг спортзавтрака%n", allDish, allDishKg);
        System.out.println("_______________");

        System.out.println("Exercise 7");
        short weight = 7;
        short weightLoss1 = 250;
        short weightLoss2 = 500;
        int day1 = weight * 1000 / weightLoss1;
        int day2 = weight * 1000 / weightLoss2;

        System.out.printf("В среднем потребуется %s дней, что бы похудеть на %s кг, сбрасывая по %s г%n", day1,
                          weight, weightLoss1);
        System.out.printf("В среднем потребуется %s дней, что бы похудеть на %s кг, сбрасывая по %s г%n", day2,
                          weight, weightLoss2);
        System.out.println("_______________");

        System.out.println("Exercise 8");
        double zpMasha = 67760;
        double zpNewMasha = zpMasha * 0.1 + zpMasha;
        double differenceMasha = 12 * zpNewMasha - 12 * zpMasha;
        double zpDenis = 83690;
        double zpNewDenis = zpDenis * 0.1 + zpDenis;
        double differenceDenis = 12 * zpNewDenis - 12 * zpDenis;
        double zpKris = 76230;
        double zpNewKris = zpKris * 0.1 + zpKris;
        double differenceKris = 12 * zpNewKris - 12 * zpKris;

        System.out.printf("Маша теперь получает %s рублей. Годовой доход вырос на %s рублей%n", zpNewMasha,
                          differenceMasha);
        System.out.printf("Денис теперь получает %s рублей. Годовой доход вырос на %s рублей%n", zpNewDenis,
                          differenceDenis);
        System.out.printf("Кристина теперь получает %s рублей. Годовой доход вырос на %s рублей%n", zpNewKris,
                          differenceKris);
        System.out.println("_______________");


    }


}
