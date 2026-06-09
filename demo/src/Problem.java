
public class Problem {
	public static void main(String[] args) {
		String s="prakalp";
		for(int i=0;i<s.length();i++) {
			int count=0;
			for(int j=0;j<s.length();j++) {
				if(s.charAt(i)==s.charAt(j)) {
					count++;
				}
			}
			if(count==1) {
				System.out.println("first non repeating character is "+s.charAt(i));
				return;
			}
				
		}
		System.out.println("No non repating character found");
	
	}
}
