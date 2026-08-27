package example;

public class test008 {

	public static void main(String[] args) {

		//---準備---
		int target = 7;  //コンピューターが決めた正解の数字　（１～１０）
		int myGuess = 8; //
		boolean isCorrect = false;
		
		System.out.println("数字あてゲームスタンド(1～10の数字)");
		System.out.println("あなたの予想;" + myGuess);
		System.out.println("------------");
		
		
		for (int i = 1; i <= 3; i++) {
			System.out.println(i+"回目のチェック中...");
			
			
			if (myGuess == target) {
				System.out.println("大正解1正解は"+ target + " でした");
				isCorrect = true;
				break;
			} else if (myGuess < target) {
				System.out.println("もっと大きな数字");
			} else {
				System.out.println("もと小さな数字");
			}
		}
		
		if (isCorrect == false) {
			System.out.println("-------------");
			System.out.println("残念　ゲームオーバー。正解は"+ target + "でした!");
			
			}
		}
}