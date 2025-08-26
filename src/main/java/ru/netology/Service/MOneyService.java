package ru.netology.Service;

public class MOneyService {
    public int CulcMoney(int income, int expenses, int threhold) {

        int firstMonthIncome = 0;  // счет на первый месяц
        int theAmountMoney = 0;  // общая сумма денег
        int count = 0;
        for (int i = 1; i <= 12; i++) {
            if (theAmountMoney < threhold) {
                int balance = theAmountMoney;
                theAmountMoney += firstMonthIncome + income - expenses;
                System.out.println("Месяц " + i + ". Денег " + balance + ". Придётся работать. Заработал " + income + ", потратил " + expenses);

            } else {
                int tmp = theAmountMoney;
                theAmountMoney = (int) Math.ceil(((double) theAmountMoney - expenses) / 3);
                System.out.println("Месяц " + i + " накопил " + tmp + " потратил " + expenses + ". Буду отдыхать. Потратил затем ещё " + (int) Math.ceil((double) theAmountMoney * 2));
                count++;
            }
        }
        System.out.println(count + " месяцев в году отдыхать в отпуске " );
        return count;
    }
}