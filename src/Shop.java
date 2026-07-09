import java.util.Random;
import java.util.Scanner;


public class Shop {
	
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		
		Random rand =new Random();
		int visitor =rand.nextInt(3)+1;
		Vistor v =new Vistor(visitor);
		
		DVD []d =new DVD[visitor];
		
		BookKind book =new BookKind();
		
		int count=book.print();//戻り値で、行を返す＆  本棚の表示
		
		
		DvdPrice a1 =new DvdPrice();
		
		for(int i=0;i<visitor;i++) {//客が何人くるか,ランダムで　新作旧作を決める
			
			v.v1(i);
			int borrowCount=sc.nextInt();
			
			d[i]=new DVD();
			String [] grade =d[i].DvdValue(borrowCount);//新作等を決める,returnで　返す
			
			int j=0;
			while(j!=borrowCount) {
			v.v2(count);
			
			int row =sc.nextInt()-1;
			int row1 =sc.nextInt()-1;
			book.see(row,row1,borrowCount);
			j++;
			}
			
			a1.showPrice(grade);
			
		}
		int count11=a1.sum;;
		AiManager.sales=a1.sum;
		
		AiManager ai =new Staff();
		 ai.sell();
		 ai.extendPrice();
		 
		 book.see1();//返却された商品の表示&&元に戻す（本棚)
	}
}

class AiManager{
	Random rand =new Random();
	
	public  static int sales;//売上
	public  int extendPrice=200;
	
	public  void sell() {
		System.out.println("今日の売り上げは"+sales+"\\");
	}
	public void extendPrice() {
		
	}
}

class Staff extends AiManager{
	int extend;
	
	public  void sell() {
		super.sell();
		System.out.println("延滞料金が発生しました");
		extend =rand.nextInt(2)+1;
	}
	public void extendPrice() {
		System.out.println("延滞料金は"+(extendPrice*extend)+"\\です");
		sales+=extendPrice*extend;
		System.out.println("今日の売り上げに加算します"+sales+"\\です");
		
	}
}



