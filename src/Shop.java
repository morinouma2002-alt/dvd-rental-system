import java.util.Random;
import java.util.Scanner;


public class Shop {
	
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		Random rand =new Random();
		
		int visitor =rand.nextInt(3)+1;
		Vistor v =new Vistor(visitor);
		DVD []d =new DVD[visitor];  //配列インスタンスは　要素数が分かってから、使う
		BookKind book =new BookKind();
		DvdPrice a1 =new DvdPrice();
		Command command =new Command();
		AiManager ai =new Staff();
		RentalService rental = new RentalService();
		
		
		command.print();
		
		for(int i=0;i<visitor;i++) {//客が何人くるか,ランダムで　新作旧作を決める
			
		if(command.commandPrint()==0) {//登録した場合のレンタル処理
			Register register =new Register();
			int n111=register.print();
			
			if(n111==1) {
				if (n111 == 1) {
					 rental.rent(sc, i, v, d, book, a1, ai);
				}
	  }
		}else if(command.commandPrint()==1) {//登録しない場合のレンタル処理
		             rental.rent(sc,i,v,d,book,a1,ai);
			
		}
	}
		
		if(command.print2()==2){
			
			if(book.hasRenting()) {
				book.see1();//返却された商品の表示&&元に戻す（本棚)
			} else {
				System.out.println("貸出中の商品がありません。返却できません。");
	}
	}
}
	
	
}

class AiManager{
	Random rand =new Random();
	
	public  static int sales;//売上
	public  int extendPrice=200;
	
	public  void sell(int salse) {
		AiManager.sales=salse;
		System.out.println("今日の売り上げは"+this.sales+"\\");
	}
	public void extendPrice() {
		
	}
}

class Staff extends AiManager{
	int extend;
	
	public  void sell(int salse) {
		super.sell(salse);
		//extend =rand.nextInt(2)+1;
	}
	public void extendPrice() {
		System.out.println("延滞料金は"+(extendPrice*extend)+"\\です");
		sales+=extendPrice*extend;
		System.out.println("今日の売り上げに加算します"+sales+"\\です");
		
	}
}



