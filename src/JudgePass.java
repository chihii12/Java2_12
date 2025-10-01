import java.util.Scanner;

public class JudgePass {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		String collectPass = "1234abc";
		Warning warning = new Warning();
		
		while(true) {
			warning.showPassCaution();
			
			System.out.println("パスワードを入力してください");
			String input = scanner.nextLine();
			
		
			if(input.equals(collectPass)) {
				System.out.println("ログインに成功しました");
				break;
			}else {
				warning.showFailPass();
			}
		}
		scanner.close();
	}
	

}
