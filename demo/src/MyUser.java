public class MyUser{
	boolean sms(int a,int b) {
		boolean st=false;
		for(int c=1;c<=5;c++) {
			if(a>b && c>a) {
				st=true;
			}
			else{
				break;
				
			}
		}
		return st;
	}
	
	public static void main(String[] args) {
		MyUser u1=new MyUser();
		System.out.println("abc1");
		System.out.println("abc2");
		System.out.println("abc3");
		System.out.println(u1.sms(10,20));
		
		
	}
}