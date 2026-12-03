package org.example.Parallelalgorithm;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Task1Main {
    public static void main(String[] args) throws InterruptedException {
        Bank bank = new Bank();
        Random random = new Random();

        int accountsCount = 100;
        int threadsCount = 3000;
        List<Account> accounts = new ArrayList<>();

        // 1. Створення рахунків із випадковою сумою грошей
        for (int i = 0; i < accountsCount; i++) {
            accounts.add(new Account(i, random.nextInt(10000) + 100));
        }

        // 2. Підрахунок загальної суми до переказів
        long totalBefore = getTotalBalance(accounts);
        System.out.println("Загальна сума в банку ДО переказів: " + totalBefore);

        // 3. Запуск тисяч потоків для одночасних переказів
        ExecutorService executor = Executors.newFixedThreadPool(100);
        for (int i = 0; i < threadsCount; i++) {
            executor.submit(() -> {
                Account from = accounts.get(random.nextInt(accountsCount));
                Account to = accounts.get(random.nextInt(accountsCount));
                int amount = random.nextInt(500) + 1;
                bank.transfer(from, to, amount);
            });
        }

        // Очікування завершення всіх переказів
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        // Підрахунок загальної суми після переказів
        long totalAfter = getTotalBalance(accounts);
        System.out.println("Загальна сума в банку ПІСЛЯ переказів: " + totalAfter);
        System.out.println("Суми збігаються: " + (totalBefore == totalAfter));
    }

    private static long getTotalBalance(List<Account> accounts) {
        long sum = 0;
        for (Account acc : accounts) {
            sum += acc.getBalance();
        }
        return sum;
    }
}
