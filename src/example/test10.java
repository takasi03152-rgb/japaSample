package example;

public class test10 {

	public static void main(String[] args) {
		
		String mozi = "マンガ";
		String mozi2 = new String("マンガ");
		
		//「==」は文字列の比較では使用してはダメ
		//      if(mozi == mozi2) {
		//        System.out.println("同じだよ")
		//      }else {
		//        System.out.println("違うよ")
		//      }
		
		if(mozi == "マンガ") {
		    System.out.println("同じだよ");
		}else {
			System.out.println("違うよ");

		}
		}
}
