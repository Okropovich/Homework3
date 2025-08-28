//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Задача 1.
        byte item = 100;
        short item1 = 10000;
        int item2 = 1000000;
        long item3 = 100L;
        float item4 = 3.222f;
        double item5 = 3.222;

        System.out.println("Значение переменной " + "с типом byte ровно " + item);
        System.out.println("Значение переменной " + "с типом short ровно " + item1);
        System.out.println("Значение переменной " + "с типом int ровно " + item2);
        System.out.println("Значение переменной " + "с типом long ровно " + item3);
        System.out.println("Значение переменной " + "с типом float ровно " + item4);
        System.out.println("Значение переменной " + "с типом double ровно " + item5);

        //Задача 2.

        double number = 27.12;
        long number1 = 987678965549L;
        float number2 = 2.786F;
        short number3 = 569;
        int number4 = -159;
        char number5 = 27897;//Для разнообразия добавил символ)
        byte number6 = 67;

        System.out.println(number);
        System.out.println(number1);
        System.out.println(number2);
        System.out.println(number3);
        System.out.println(number4);
        System.out.println(number5);
        System.out.println(number6);

        //Задача3


        int teacherLp = 23;
        int teacherAs = 27;
        int teacherEa = 30;

        int allTeacherBuyPeaper = 480;
        System.out.println(teacherLp + teacherAs + teacherEa);
        int allStudent = 80;
        System.out.println("На каждого ученика рассчитано " + (allTeacherBuyPeaper / allStudent) + " листов бумаги");

        //Задача 4

        short makeBottleTwoMinute = 16;//за две минуты
        System.out.println("Количество бутылок на 1 минуту " + (makeBottleTwoMinute / 2));
        short makeBottleOneMinute = 8;
        System.out.println("Количество бутылок за 20 минут " + (8 * 20));
        System.out.println("Количество бутылок за 24 часа " + ((60 * 8) * 24));
        long makeBottleTwentyFourHours = 11520;
        System.out.println("Количество бутылок за 72 часа " + (makeBottleTwentyFourHours * 3));
        System.out.println("Количество бутылок за 720 часа " + (makeBottleTwentyFourHours * 30));


        //Задача 5
        byte repairSchoolPaint = 120;
        byte whitePaint = 1;
        byte brownPaint = 1;
        int oneClassWhite = whitePaint * 2;
        int oneClassBrown = brownPaint * 4;
        int oneClassAllPaint = oneClassBrown + oneClassWhite;

        System.out.println(repairSchoolPaint / oneClassAllPaint);
        System.out.println(whitePaint * 2);
        System.out.println(brownPaint * 4);

        int sumAllClass = 20;//всего классов
        int sumAllWhitePaintClass = 2;//на один класс белой краски
        int sumAllBrownPaintClass = 4;//на один класс коричневой краски
        int sumAllWhitePaintSchool;
        int sumAllBrownPaintSchool;

        sumAllBrownPaintSchool = sumAllBrownPaintClass * sumAllClass;
        sumAllWhitePaintSchool = sumAllWhitePaintClass * sumAllClass;
        System.out.println("В школе, где " + sumAllClass + " классов ,нужно " + sumAllWhitePaintSchool + " банок белой краски и " + sumAllBrownPaintSchool + " банок коричневой краски.");

        //Спортсмены следят за своим весом и тщательно относятся к тому, что и сколько они съедают.
        //
        //Вот один из рецептов, по которому спортсмен готовит себе завтрак:
        //
        // Бананы — 5 штук (1 банан — 80 грамм).
        // Молоко — 200 мл (100 мл = 105 грамм).
        // Мороженое-пломбир — 2 брикета по 100 грамм.
        // Яйца сырые – 4 яйца (1 яйцо — 70 грамм).
        //Смешать всё в блендере — и готово.
        //
        //Подсчитайте вес (количество граммов) такого спортзавтрака, а затем переведите его в килограммы.
        //
        //Результат в граммах и килограммах напечатайте в консоль.

        int banana = 5;
        int milk = 200;
        int iceCream1 = 100;
        int iceCream2 = 100;
        int eggs = 4;

        banana = 5 * 80;
        milk = 200 + 10;
        eggs = 4 * 70;
        int iceCream = iceCream2 + iceCream1;
        int shakeCocktailGrams = banana + milk + eggs + iceCream;
        float shakeCocktailKg = shakeCocktailGrams / 1000;
        System.out.println(shakeCocktailGrams + " граммы ");
        System.out.println(shakeCocktailKg + " кг ");

        //Задача 7
        //Правила соревнований обновились, и спортсмену, чтобы оставаться в своей весовой категории, нужно сбросить 7 кг. Тренер скорректировал рацион так, чтобы спортсмен мог терять в весе от 250 до 500 грамм в день.
        //
        //Посчитайте, сколько дней уйдет на похудение, если спортсмен будет терять каждый день по 250 грамм, а сколько — если каждый день будет худеть на 500 грамм.
        //
        //Посчитайте, сколько может потребоваться дней в среднем, чтобы добиться результата похудения.
        //
        //Результаты всех подсчетов выведите в консоль.

        float sportsmenNormaKg;
        float downWeightMin;
        float downWeightMax;
        float downDayMin;
        float downDayMax;
        float downDayaverage;
        float allDownWeight;

        allDownWeight = 7;
        downWeightMin = 250;
        downWeightMax = 500;
        allDownWeight *= 1000;
        downDayMin = allDownWeight / downWeightMin;
        downDayMax = allDownWeight / downWeightMax;
        downDayaverage = (downDayMin + downDayMax) / 2;
        System.out.println("Похудение займет максимум " + downDayMin);
        System.out.println("Похудение займет минимум " + downDayMax);
        System.out.println("Похудение займет в среднем " + downDayaverage);

        //Задача 8



                int mariaEmployeeSalary = 67760;
                int denisEmployeeSalary = 83690;
                int kristinaEmployeeSalary = 76230;


                double newMariaEmployeeSalary = mariaEmployeeSalary * 1.10;
                double newDenisEmployeeSalary = denisEmployeeSalary * 1.10;
                double newKristinaEmployeeSalary = kristinaEmployeeSalary * 1.10;


                double mariaAnnualBefore = mariaEmployeeSalary * 12;
                double mariaAnnualAfter = newMariaEmployeeSalary * 12;
                double mariaAnnualDifference = mariaAnnualAfter - mariaAnnualBefore;

                double denisAnnualBefore = denisEmployeeSalary * 12;
                double denisAnnualAfter = newDenisEmployeeSalary * 12;
                double denisAnnualDifference = denisAnnualAfter - denisAnnualBefore;

                double kristinaAnnualBefore = kristinaEmployeeSalary * 12;
                double kristinaAnnualAfter = newKristinaEmployeeSalary * 12;
                double kristinaAnnualDifference = kristinaAnnualAfter - kristinaAnnualBefore;

                // Выводим результаты в консоль
                System.out.println("Маша теперь получает " + newMariaEmployeeSalary + " рублей. Годовой доход вырос на " + mariaAnnualDifference + " рублей.");
                System.out.println("Денис теперь получает " + newDenisEmployeeSalary + " рублей. Годовой доход вырос на " + denisAnnualDifference + " рублей.");
                System.out.println("Кристина теперь получает " + newKristinaEmployeeSalary + " рублей. Годовой доход вырос на " + kristinaAnnualDifference + " рублей.");
            }
        }


