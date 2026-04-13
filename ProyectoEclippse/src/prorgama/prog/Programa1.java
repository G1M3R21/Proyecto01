package prorgama.prog;

public class Programa1 {

	public class PRUEBA1 {

		public static void main(String[] args) {
			System.out.println("Programa uno");

			String[][] prueba = new String[2][2];

			for (int i = 0; i < prueba.length; i++) {
				prueba[i][0] = "a";

				if (i == 0) {
					prueba[i][1] = "c";
				} else {
					prueba[i][1] = "x";
				}
			}

			for (int i = 0; i < prueba.length; i++) {
				for (int b = 0; b < prueba[i].length; b++) {
					System.out.print(prueba[i][b] + "\t");
				}
				System.out.println();
			}
		}
	}
}
