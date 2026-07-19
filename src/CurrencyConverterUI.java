import javax.swing.*;
import java.awt.*;

/**
 * Builds the desktop window (the Graphical User Interface).
 *
 * This class only deals with what the user sees and clicks. When the user
 * clicks "Convert", it asks the CurrencyService to do the actual work.
 */
public class CurrencyConverterUI {

    // The list of currency codes shown in the dropdown menus.
    // INR and other commonly used currencies are placed first.
    private static final String[] CURRENCIES = {
            "INR", "USD", "EUR", "GBP", "AED", "SAR", "SGD", "AUD", "CAD", "JPY",
            "CNY", "CHF", "NZD", "HKD", "QAR", "KWD", "THB", "MYR", "NPR", "LKR",
            "BDT", "PKR", "KRW", "ZAR", "RUB", "BRL", "IDR", "PHP", "TRY", "EGP"
    };

    // The service that performs the conversion (API call + math).
    private final CurrencyService service = new CurrencyService();

    // The parts of the window we read from or write to later.
    private JTextField amountField;
    private JComboBox<String> fromBox;
    private JComboBox<String> toBox;
    private JLabel resultLabel;

    /**
     * Creates the window and all the controls inside it, then shows it.
     */
    public void show() {
        JFrame frame = new JFrame("Currency Converter (API)");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // X button closes the app
        frame.setSize(360, 300);
        frame.setLocationRelativeTo(null); // center on screen

        // Arrange the controls in a grid: GridLayout(rows, cols, hGap, vGap)
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15)); // padding

        // Row 1: Amount
        panel.add(new JLabel("Amount:"));
        amountField = new JTextField("");
        panel.add(amountField);

        // Row 2: From currency
        panel.add(new JLabel("From:"));
        fromBox = new JComboBox<>(CURRENCIES);
        fromBox.setSelectedItem("USD");
        panel.add(fromBox);

        // Row 3: To currency
        panel.add(new JLabel("To:"));
        toBox = new JComboBox<>(CURRENCIES);
        toBox.setSelectedItem("INR");
        panel.add(toBox);

        // Row 4: Convert button
        JButton convertButton = new JButton("Convert");
        panel.add(convertButton);
        panel.add(new JLabel("")); // empty cell to keep the grid tidy

        // Row 5: Result
        panel.add(new JLabel("Result:"));
        resultLabel = new JLabel("-");
        panel.add(resultLabel);

        // Convert when the button is clicked or Enter is pressed in the amount box.
        convertButton.addActionListener(e -> convert());
        amountField.addActionListener(e -> convert());

        frame.add(panel);
        frame.setVisible(true);
    }

    /**
     * Reads the user's input, asks the service to convert, and shows the answer.
     */
    private void convert() {
        // Step 1: read and check the amount.
        double amount;
        try {
            amount = Double.parseDouble(amountField.getText().trim());
        } catch (NumberFormatException ex) {
            resultLabel.setText("Enter a valid number");
            return;
        }

        // Step 2: read the selected currencies.
        String from = (String) fromBox.getSelectedItem();
        String to = (String) toBox.getSelectedItem();

        // Step 3: convert and show the result (or an error message).
        try {
            double converted = service.convert(amount, from, to);
            resultLabel.setText(String.format("%.2f %s", converted, to));
        } catch (Exception ex) {
            resultLabel.setText("Error: check internet/API key");
        }
    }
}
