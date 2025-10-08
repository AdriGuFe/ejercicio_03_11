public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Por favor, introduzca el número de Kb: ");
        double kb = Double.parseDouble(System.console().readLine());
        System.out.printf("%.1fKb son %.1fMb", kb, kb/1024.0);
    }

}
