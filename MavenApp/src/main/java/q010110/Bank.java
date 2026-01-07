package q010110;

class Banking{
	int interest;
	public Banking(int interest){
		this.interest = interest;
	}
	public int rate(){
	return interest;
	}
}

class SBI extends Banking{
	int amount;
	public SBI(int interest,int amount) {
		super(interest);
		this.amount = amount;
	}
	public int rate() {
		amount = (amount*interest)/100;
		return amount;
	}
}
class HDFC extends Banking{
	int amount;
	public HDFC(int interest,int amount) {
		super(interest);
		this.amount = amount;
	}
	public int rate() {
		amount = (amount*interest)/100;
		return amount;
	}
}
public class Bank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SBI obj1 = new SBI(10,1000);
		int amount_SBI = obj1.rate();
		System.out.println(amount_SBI);
		
	}

}
