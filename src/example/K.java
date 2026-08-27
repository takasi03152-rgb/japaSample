package example;

public class K {

	public static void main(String[] args) {
		
				
				
		/**
		* パターン1:従来通りの書き方　(型を明示する)
		 */
		String name1="太郎";
		int age1=25;
		double price1=1280.5;
		boolean isReady1=true;
				
		if(isReady1) {
		    System.out.println(name1+"さん ("+age1+"歳)no");
			System.out.println("お会計は税込で"+"円です。");
				}
				
		System.out.println();;//改行用
				
		/**
		* パターン2:varを使った書き方(型推論)
		* ☆ここをvarに書き換えました!
		*/
		var name2="花子";  //string型と推論される
	    var age2=30;   //int型と推論される
		var price2=900.5; //double型と推論される
		var isReady2=true; //boolean型と推論される
				
		if(isReady2) {
			System.out.println(name2+"さん("+age2+"歳)の");
		    System.out.println("お会計は税込で"+price2+"円です。");
				}
	}
}
