package example;

public class P126 {

	public static void main(String[] args) {
		var rank = "甲";
		
		switch (rank) {
		case "甲":
		System.out.println("大変良いです。");
		break;
		
		case "丙":
		System.out.println("がんばりましょう");
		break;
		
		default:
		System.out.println("???");
		break;
		}
		
		var drink = "ビール";
		switch (drink) {
		case "日本酒":
		case "ビール":
		case "ワイン":
		System.out.println("醸造酒です。");
		break;
		case "ブランデー":
		case"ウイスキー":
		System.out.println("蒸留酒です。");
		break;
		} // 結果:醸造酒
		}
		
		

	}
