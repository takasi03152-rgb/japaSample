package example;

public class Pr {

	public static void main(String[] args) {
		
				
				
		//1.整数を表す型(int)
		int wallet=500;   //所持金(円)
		int juicePrice = 160; //ジュースの値段(遠隔)
				
		//2.小数点を表す型(double) *floatよりdoubleの方がjavaでは一般的にです
		double taxRate=0.10; //消費税率(10%)
				
		//3.○か×か(真偽値)を表す型(boolean)
		boolean isCold=true; //冷たいジュースかどうか
				
		//4.文字を1文字だけ表す型(char)*シングルクォーテーションで囲む
		char size='M';   //サイズ
				
		//---ここから計算と出力---
				
		//計算してみよう
		int change=wallet-juicePrice;//お釣りの計算
				
		//画面に結果を表示
		System.out.println("---自販機での購入結果---");
		System.out.println("持っていたお金;"+wallet+"円");
		System.out.println("ジュースの値段;"+juicePrice+"円");
		System.out.println("おつりは:"+change+"円です。");
				
		System.out.println("消費税率は:"+(taxRate*100)+"%");
		System.out.println("この商品は冷たいですか?:"+isCold);
		System.out.println("商品のサイズは:"+size+"です。");
		
		}
	}
