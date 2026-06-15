
class Demo2 {
         public static void main(String[] args) {
			var alarm = true;
			var bath = true;
			var breakfast = true;
			var learn = false;
			var homework = true;
			var hungry = true;
			var sleep = true;
			
			if (alarm) {
				System.out.println("WAKE UP");
			}
			else {
				System.out.println("dont wake up");
			}
			System.out.println("GO TO WASHROOM");
			if (bath) {
				System.out.println("HAVE BATH");
			}
			else {
				System.out.println("DONT HAVE BATH");
			}
			System.out.println("GO TO BREAKFAST");
			if (breakfast) {
				System.out.println("HAVE BREAKFAST");
			}
			else {
				System.out.println("DONT HAVE BREAKFAST");
			}
			System.out.println("GO TO learning");
			if (learn) {
				System.out.println("LEARN IT");
			}
			else {
				System.out.println("DONT LEARN IT");
			}
			System.out.println("DO HOMEWORK");
			if (homework) {
				System.out.println("DO HOMEWORK");
			}
			else {
				System.out.println("DONT do homework");
			}
			if (hungry) {
				System.out.println("HAVE SUPPER");
			}
			else {
				System.out.println("DONT HAVE SUPPER");
			}
			System.out.println("GO TO SLEEP");
			if (sleep) {
				System.out.println("GO TO SLEEP");
			}
			else {
				System.out.println("DONT GO TO SLEEP");
			}
}
}