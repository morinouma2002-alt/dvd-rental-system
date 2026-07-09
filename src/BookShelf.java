import java.util.Random;

public class BookShelf {
	// 本の情報
	
	public int print() {
		
		System.out.println("ゲオの本棚リストです");
		Random rand =new Random();
		
		int count=rand.nextInt(2)+5;
		String [][] A =new String [count][4];
		
		String [] dvdType= {"新作","普通","旧作"};
		
		for(int i=0;i<count;i++) {
			for(int j=0;j<4;j++) {
				A[i][j]=dvdType[rand.nextInt(3)];
			}
		}
		
		for(String []a:A) {
			int count1=0;
			for(String a1:a) {
				count++;
				System.out.print(a1);
				
				if(count1!=A[0].length) {
					System.out.print(" ");
				}
				
			}
			System.out.println();
		}
		System.out.println();
		
		return count;
	}
}
