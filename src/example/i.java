package example;

import java.util.Random;

public class i {

	public static void main(String[] args) {

		Random ran = new Random();
		int num = ran.nextInt(4) + 1;

		//5回import java.util.Random;まわせ
		for (int i = 0; i < num; i++) {
			// Randomクラスのインスタンス（道具）を作成
			Random random = new Random();
			int dice; // サイコロの目を保存する変数

			//random.nextInt(99) は 0〜99 を返す
			dice = random.nextInt(99);

			System.out.println("アイテム番号: " + dice + "を入手");
		}

	}
}
