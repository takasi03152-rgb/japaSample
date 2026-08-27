package example;

public class P52_s {

	public static void main(String[] args) {
		
		
		System.out.println("---1. 基本的な宣言と初期化");
		int age = 25;
		//floatの初期化には、数字の後ろに「f」が必要です!
		float height = 175.5f;
		
		System.out.println("年齢 (int): " + age);
        System.out.println("身長 (float):"+ height);
        System.out.println();
        
        
        System.out.println("--- 2. 割り算の罠　(ここが超重要)");
        int a = 10;
        int b = 3;
        
        
        int intResult = a / b;
        System.out.println("int同士の割り算　(10 / 3)="+ intResult); //結果: 3
        
        int intResult2 = a % b;
        System.out.println("int同士の割り算2　(10 % 3)="+ intResult2); //結果: 
        
        
        float floatResult = (float) a / b;
        System.out.println("片方っをfloatにした割り算((float)10 / 3)=" + floatResult);
        System.out.println();
        
        
        System.out.println("---3. 型変換(キャスト)の実験　---");
        float pi = 3.14159f;
        
        int cutPi = (int) pi;
        System.out.println("元のfloat: " +pi);
        System.out.println("intにキャスト後; " + cutPi);
        System.out.println();
        
        
        System.out.println("---4. おまけ:floatの限界(精度 ---)");
        
        float bigFloat = 123456.789f;
        System.out.println("細かいfloatの表示: " + bigFloat);

	}

}
