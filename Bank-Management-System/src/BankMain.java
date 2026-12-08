public class BankMain {

        public static void main(String[] args){

            try{
                BankAccount a = new BankAccount("5453535773276","Dhanush","10/67G,Polachi","7456578565",6000.00);
                BankAccount b = new BankAccount("5453535773287","Anitha","10/20G,Negamam","74563795645",5000.00);

                System.out.println("Initial Details");
                a.displayAccountDetails();

                a.deposit(500);
                a.withdraw(1000);

                a.setAddress("Chennai");
                a.transferTo(b,500);

                System.out.println("\nUpdated Sender Details");
                a.displayAccountDetails();

                System.out.println("\nUpdated Receiver Details");
                b.displayAccountDetails();


            } catch (IllegalArgumentException e) {
                System.out.println("Error: "+e.getMessage());
            }
        }


}
