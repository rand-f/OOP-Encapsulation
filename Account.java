public class Account {

    // data
    private String id;
    private String name;
    private int balance = 0;

    // constructors
    public Account (){

    }
    public Account(String id, String name){
        this.id = id;
        this.name = name;
    }
    public Account(String id, String name, int balance)throws Exception{
        if (balance < 0) {
            throw new Exception("balance cannot be negative");
        }
        this.id = id;
        this.name = name;
        this.balance =balance;
    }

    // required methods
    public int credit(int amount)throws Exception{
        if (amount <= 0) {
            throw new Exception("amount must be positive");
        }
        this.balance += amount;
        return this.balance;
    }
    public int debit(int amount)throws Exception{
        if (amount <= 0) {
            throw new Exception("amount must be positive");
        } else if (amount > this.balance) {
            throw new Exception("Insufficient balance");
        }
        this.balance -= amount;
        return this.balance;
    }
    public int transferTo (Account another, int amount) throws Exception {
        if (another == null) {
            throw new Exception("There is no other account");
        }
        if (amount <= 0) {
            throw new Exception("Transfer amount must be positive");
        }
        if (amount > this.balance) {
            throw new Exception("Insufficient balance");
        }

        this.balance -= amount;
        another.balance += amount;
        return this.balance;
    }
    @Override
    public String toString() {
        return "Account information " +
                "\n [id=" + this.id + ", name=" + this.name + ", balance=" + this.balance + "]";
    }


    // setters and getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBalance(int balance) throws Exception{
        if (balance < 0) {
            throw new Exception("Balance cannot be negative.");
        }
        this.balance = balance;
    }
}
