import java.util.Scanner;

public class Command {
     
	static int n;
	
	public static void print() {
		Scanner sc =new Scanner(System.in);
		System.out.println("コマンドを入力してください");
		System.out.println("\n本を借りたいなら,1を入れて");
		System.out.println("会員登録をしたい場合は0を入力してください");
		System.out.println("\nしないなら２を入力");
		
		
		while(!sc.hasNextInt()) {
			System.out.println("数値を入力してください");
			sc.next();
			}
		int n =sc.nextInt();
		
		Command.n=n;
	}
	
	public int  print2( ) {
		Scanner sc =new Scanner(System.in);
		System.out.println("返却したいですか？したいなら2を入力してください");
		int n =sc.nextInt();
		
		return n;
	}
	
	public int commandPrint() {
		return n;
	}
	
}
