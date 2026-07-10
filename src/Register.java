import java.util.Scanner;

public class Register {

	
	public static int print() {
		Scanner sc =new Scanner(System.in);
		System.out.println("0:会員登録をしたいですか、1:それともアプリ登録をしますか？");
		
		int n =sc.nextInt();
		
		if(n==0) {
			System.out.println("身分証明書を持っていますか？");
			System.out.println("持っているなら 0,持っていないなら1を入力してください");
			int n1 =sc.nextInt();
			
			if(n1==0) {
				System.out.println("身分証を確認しました+登録が出来ました");
				
				System.out.println("レンタルしたいですか");
				System.out.println("したいなら　1を入力してください");
				int n11 =sc.nextInt();
				return n11;
				
				//後で、クーポンなどを考える。
			}else if(n1==1) {
				System.out.println("身分証を確認できませんでした");
				return 0; 
			}
		}else if(n==1) {
			//後で考える。
		}
		
		return 0;
	}
}
