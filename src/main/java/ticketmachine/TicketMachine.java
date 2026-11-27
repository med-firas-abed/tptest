package ticketmachine;

public class TicketMachine {
    private final int price;
    private int balance;
    private int total;

    public TicketMachine(int ticketCost) {
        if (ticketCost < 0) {
            throw new IllegalArgumentException("Le prix ne peut pas être négatif");
        }
        this.price = ticketCost;
        this.balance = 0;
        this.total = 0;
    }

    public int getPrice() {
        return price;
    }

    public int getTotal() {
        return total;
    }

    public int getBalance() {
        return balance;
    }

    public void insertMoney(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Le montant ne peut pas être négatif");
        }
        balance += amount;
    }

    public int refund() {
        int amountToRefund = balance;
        balance = 0;
        return amountToRefund;
    }

    public boolean printTicket() {
        if (balance < price) {
            return false;
        }
        balance -= price;
        total += price;
        return true;
    }
}