package ru.netology.Service;

public class Main {
    public static void main(String[] args) {

        int threhold = 20000;
        int income = 10000;
        int expenses = 3000;

        MOneyService service = new MOneyService();
        service.CulcMoney(income, expenses, threhold);

//
    }
}