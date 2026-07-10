import java.util.ArrayList;
import java.util.Random;

public class BookKind {
	
	private int row ;
	private int row1;
	static int borrowCount;
	
	private static String[][] book;//　クラス全体で使えるようにする(Ai)
	
	 ArrayList<String> borrowedBooks = new ArrayList<>();
	
	BookKind(){//コンストラクタを設定してるので、デフォルトコンストラクタは生成できない
		
	}
	
	BookKind(int row,int row1,int borrowCount){
		this.row=row;
		this.row1=row1;
		BookKind.borrowCount=borrowCount;
	}
	
	public  int print() {
	Random rand =new Random();
	
	System.out.println();
	String [] A = {
			"銀魂","パイレーツ・オブ・カリビアン","告白","この世界の片隅に","美女と野獣"
			,"Sing/シング","ラ・ラ・ランド","モアナと伝説の海","君の名は","あんぐりバード"
			,"バイオハザード","ゴジラ","64-ロクヨン-"
	};
	
	int count=rand.nextInt(5)+2;
	
	book =new String[count][5];//// ← フィールドの book に代入する
	
		for(int i=0;i<count;i++) {
			for(int j=0;j<5;j++) {
				int count1 =rand.nextInt(A.length);
				book[i][j]=A[count1];
			}
		}
		
		for(String [] b1:book) {
			int count3=0;
			for(String b2:b1) {
				System.out.print(b2);
				
				count3++;
				
				if(count3!=5) {
					System.out.print(" ");
				}
			
			}
			System.out.println();
		}
		System.out.println();
		
		return count;
}
	public boolean hasRenting() {
	    if (book == null) {
	        return false;
	    }

	    for (int i = 0; i < book.length; i++) {
	        for (int j = 0; j < book[i].length; j++) {
	            if ("貸出中".equals(book[i][j])) {
	                return true;
	            }
	        }
	    }

	    return false;
	}
	

	public  void see(int row,int row1,int borrowCount) {
		
		//ここに置くと呼び出されるたびにnew されるからだめArrayList<String> a1 =new ArrayList<>();
		borrowedBooks.add(book[row][row1]);
		
		System.out.println("本棚を更新します");
		book[row][row1]="貸出中";
		
		for(String [] a:book) {
			for(String b:a) {
				System.out.print(b+" ");
			}
			System.out.println();
			System.out.println();
		}
	}
	
	public  void see1() {
		
		System.out.println("\n返却します+貸し出された本を表示します");
		
		for(int i=0;i<borrowedBooks.size();i++) {
			System.out.print(borrowedBooks.get(i)+"\s");
		}
		
		System.out.println("\n\n返却された商品を元にもどします");
		
		for(int i=0;i<book.length;i++) {
			for(int j=0;j<book[i].length;j++) {
				
				if(book[i][j].equals("貸出中")) {
				book[i][j]=borrowedBooks.remove(0);
			}
				System.out.print(book[i][j]);
				
				if(j<book[i].length-1) {
					System.out.print("\s");
				}
			}
			System.out.println("\n");
		}
	}
}







