class ShareMarket {
    int shares = 100;

    synchronized void purchaseShares(String buyer, int quantity) {
        if (quantity <= shares && quantity > 0) {
            System.out.println(buyer + " is purchasing " + quantity + " shares");

            shares -= quantity;

            System.out.println(buyer + " purchased shares successfully");
            System.out.println("Remaining Shares: " + shares);
        } else {
            System.out.println(buyer + " cannot purchase shares");
            System.out.println("Available Shares: " + shares);
        }
    }
}

class Buyer extends Thread {
    ShareMarket market;
    int quantity;

    Buyer(ShareMarket market, String name, int quantity) {
        super(name);
        this.market = market;
        this.quantity = quantity;
    }

    public void run() {
        market.purchaseShares(getName(), quantity);
    }
}

public class ShareApplication {
    public static void main(String[] args) {
        ShareMarket market = new ShareMarket();

        Buyer b1 = new Buyer(market, "Buyer 1", 40);
        Buyer b2 = new Buyer(market, "Buyer 2", 30);
        Buyer b3 = new Buyer(market, "Buyer 3", 50);

        b1.start();
        b2.start();
        b3.start();
    }
}
