class bankaccount{
///    PRIVATE FIELD
       private int accountno;
       private String holdername;
       private int balance;

///        CONSTRUCTOR
       public bankaccount(int accountno , String holdername, int balance){
            this.accountno = accountno ;
            this.holdername = holdername ;
            this.balance = balance ;
       }
///        GETTER
        public int getaccountno(){
            return accountno;
        }
        public String getholdername(){
            return holdername;
        }
        public int getbalance(){
            return balance;
        }

///      DEPOSIT MONEY
        public void deposit(int amount){
            if(amount>0){
                balance+=amount;
                System.out.println("Amount deposited successfully");
            }else{
                System.out.println("invalid deposite amount");
            }
        }

///     WITHDRAW MONEY
        public void withdraw(int amount) throws IllegalArgumentException{
            if(amount <=0){
//                System.out.println("Invalid Withdrawal");
                throw new IllegalArgumentException("CANNOT WITHDRAW AMOUNT LESS THAN OR EQUAL TO 0");            }else if(amount > balance){
                System.out.println("Insufficient balance");
            }else{
                balance-=amount;
                System.out.println("successful withdrawal=  "+amount);
            }
        }
}

public class OOPday2{
    public static void main(String[] args){
        bankaccount op= new bankaccount(1234,"kanishka",150);
        System.out.println("ACCOUNT NUMBER =  "+op.getaccountno());
        System.out.println("HOLDER NAME =  " +op.getholdername());
        System.out.println("BALANCE=  "+op.getbalance());

        op.deposit(50000);
        op.withdraw(-25000);


        System.out.println("REMAINING AMOUNT = " + op.getbalance());
        System.out.println("REMAINING AMOUNT =  " +op.getbalance());



    }
}
