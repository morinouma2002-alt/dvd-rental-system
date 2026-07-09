
public class Vistor {
    private int visitor;
	
	Vistor(int visitor){
		this.visitor =visitor;
	System.out.println("客が"+visitor+"人きました");
	System.out.println("あなたが、借りたい本を教えて");
	System.out.println("申し訳ないですが、新作・普通・旧作は、店の気分で決めます");
}
	
	public static void v1(int i) {
		System.out.println((i+1)+"人目");
		System.out.println("何枚借りたいですか？");
	}
	
	public static void v2(int count) {
		System.out.println("本のタイトル:縦の長さが"+count+"なので"+count+" 以下を選んでください(行)::"+"５以下を選んでくだい");
	}
}
