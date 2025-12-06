package ma.enset.model;

public class BankAccount {
    private Long bankAccountId;
    private double balance;
    private String currency;
    private AccoutType type;
    private AccountStatus status;

    public void setBankAccountId(Long bankAccountId) {
        this.bankAccountId = bankAccountId;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public void setType(AccoutType type) {
        this.type = type;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    public Long getBankAccountId() {
        return bankAccountId;
    }

    public double getBalance() {
        return balance;
    }

    public String getCurrency() {
        return currency;
    }

    public AccoutType getType() {
        return type;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public BankAccount() {
    }

    public BankAccount(Long bankAccountId, double balance, String currency, AccoutType type, AccountStatus status) {
        this.bankAccountId = bankAccountId;
        this.balance = balance;
        this.currency = currency;
        this.type = type;
        this.status = status;
    }

    public static class AccountBuilder {
        private BankAccount bankAccount = new BankAccount();

        public AccountBuilder accountId(Long id) {
            bankAccount.bankAccountId = id;
            return this;
        }
        public AccountBuilder balance(double balance) {
            bankAccount.balance = balance;
            return this;
        }
        public AccountBuilder currency(String currency) {
            bankAccount.currency = currency;
            return this;
        }
        public AccountBuilder type(AccoutType type) {
            bankAccount.type = type;
            return this;
        }
        public AccountBuilder status(AccountStatus status) {
            bankAccount.status = status;
            return this;
        }
        public BankAccount build() {
            return this.bankAccount;
        }
    }



}
