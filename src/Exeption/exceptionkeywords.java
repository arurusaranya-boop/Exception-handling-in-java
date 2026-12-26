package Exeption;

public class exceptionkeywords {
	public void main(String[] args) {
		try {
			int a=10/5;
			System.out.println(a);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("code completed");
		}
	}

}
