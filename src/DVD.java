import java.util.Random;
import java.util.Scanner;

public class DVD {
	Scanner sc =new Scanner(System.in);
	Random rand =new Random();
	
	static int [] dvdType;//戻ってきた配列を保存する為の変数(AI)
	
	public String[] DvdValue(int borrowCount) {
		String [] A = {"新作","普通","旧作"};
		String [] value =new String[borrowCount];
		
		for(int i=0;i<value.length;i++) {
			int count=rand.nextInt(3);
			value[i]=A[count];
		}
		
		for(String x:value) {
			System.out.print(x+" ");
		}
		System.out.println("です");
		
		return value;
		
		//Kind(value); 無理にメソッドを作る必要がない
	}
	
	
}
