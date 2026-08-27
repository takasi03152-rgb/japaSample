package example;

import java.util.Random;

public class Dos {

	public static void main(String[] args) {
		//randomクラスのインスタンス（道具）を作成
		Random random = new Random();
		int dice; // サイコロの目を保存する変数

		do {
			// 1. 【do】まずサイコロを一回振る
			// random.nextint(6) は0～5を返すので、+1して1～6	にする
			dice = random.nextInt(6) + 1;
			System.out.println("サイコロを振りました。出た目:" + dice);
		} while (dice != 1); //2. 【while】出た目が「1以外」の間はループを繰り返す
		System.out.println("「1」が出たので終了します!");
	}

}
