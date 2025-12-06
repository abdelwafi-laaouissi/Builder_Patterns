package ma.enset;


import ma.enset.model.AccountStatus;
import ma.enset.model.BankAccount;
import ma.enset.repository.AccountRepositoryImpl;
import ma.enset.util.JsonSerializer;

import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        JsonSerializer<BankAccount> bankAccountJsonSerializer = new JsonSerializer<>();
        AccountRepositoryImpl accountRepository = new AccountRepositoryImpl();
        accountRepository.populateData();
       // List<BankAccount> bankAccounts = accountRepository.findAll();
        List<BankAccount> bankAccounts = accountRepository
                .searchAccounts(bankAccount -> bankAccount.getStatus().equals(AccountStatus.ACTIVATED) && bankAccount.getBalance()>1000);


        bankAccounts.stream()
                .map(bankAccountJsonSerializer::toJson)
                .forEach(System.out::println);

        System.out.println("============================================");
        BankAccount account = accountRepository.findById(1l).orElse(null);
        if (account != null) {
            System.out.println(bankAccountJsonSerializer.toJson(account));
        }
    }
}