
abstract class Bank {
    abstract void interestRate();

    void bankInfo() {
        System.out.println("All banks provide financial services.");
    }
}

class SBI extends Bank {
    void interestRate() {
        System.out.println("SBI interest rate: 6.5%");
    }
}

class HDFC extends Bank {
    void interestRate() {
        System.out.println("HDFC interest rate: 7.0%");
    }
}

   public class Abstraction {
     public static void main(String[] args) {
        Bank b1 = new SBI();
        Bank b2 = new HDFC();

        b1.bankInfo();
        b1.interestRate();

        b2.bankInfo();
        b2.interestRate();
    }
}
