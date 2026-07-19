import javax.swing.SwingUtilities;

/**
 * Currency Converter (API) - Java Mini Project.
 *
 * This is the starting point of the program. It simply creates the window
 * and shows it. The real work is split into separate classes:
 *
 *   Main.java                -> starts the program (this file)
 *   CurrencyConverterUI.java -> the window the user sees
 *   CurrencyService.java     -> calls the API and does the conversion
 *   ConfigLoader.java        -> reads the API key from config.properties
 */
public class Main {

    public static void main(String[] args) {
        // Swing UI should be started on the special UI thread.
        SwingUtilities.invokeLater(() -> new CurrencyConverterUI().show());
    }
}
