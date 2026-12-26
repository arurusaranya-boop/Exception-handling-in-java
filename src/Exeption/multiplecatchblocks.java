package Exeption;

public class multiplecatchblocks {
	public static void main(String[] args) {
		try {
			int a=10/5;
			int arr[]= {10,20,30,40};
			System.out.println(arr[5]);
		}
		catch(ArithmeticException e) {
			System.out.println("ArithmeticExeption");
			
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
		catch(Exception e) {
			System.out.println("General error");
		}
	}

}
