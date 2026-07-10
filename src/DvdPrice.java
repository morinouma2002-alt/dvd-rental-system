
public class DvdPrice {

	private static final int newDvdPrice=150;
	private static final int dvdPrice=120;
	private static final int oldPrice=50;
	
	public static int sum=0;
	
	public void result(String []dvdType) {
		
	
		//showPrice(count1,count2,count3);
	}
	
	public static int showPrice(String [] A) {
		
		int new0 =0;
		int normal=0;
		int old =0;
		
		
		for(int i=0;i<A.length;i++) {
			if(A[i].equals("新作")) {
				new0+=newDvdPrice;
			}else if(A[i].equals("普通")) {
				normal+=dvdPrice;
			}else {
				old+=oldPrice;
			}
		}
		sum+=new0+normal+old;
		System.out.println("合計は"+(new0+normal+old)+"\\です");
		
		return sum;
	}

}
