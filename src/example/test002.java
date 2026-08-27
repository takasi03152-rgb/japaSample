package example;

public class test002 {

	public static void main(String[] args) {

		boolean isError = true; //意味；エラーである
		boolean result = false; //意味；結果は失敗
		//エラーか?
		if (isError)
			System.out.println("エラーです");
		else {
			System.out.println("エラーじゃない");
		}

		//結果は?
		if (result) {
			System.out.println("成功");
		} else {
			System.out.println("失敗");
		}
	}
b
}
