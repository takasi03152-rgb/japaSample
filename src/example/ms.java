package example;

public class ms {

	public static void main(String[] args) {
		printnotice("システムメンテナンスのお知らせ");
		printnotice("明日は定休日です");
		test();
	}

	public static void printnotice(String message) {
		System.out.println("【注目】" + message);
		System.out.println("=========");

	}

	public static void test() {
		printnotice("テストです");
	}
}