import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionProcessor {

    // Nested ParseError class
    static class ParseError {
        private int lineNumber;
        private String line;

        public ParseError(int lineNumber, String line) {
            this.lineNumber = lineNumber;
            this.line = line;
        }

        @Override
        public String toString() {
            return "Line " + lineNumber + ": " + line;
        }
    }

    public static void main(String[] args) {
        List<ParseError> errors = new ArrayList<>();
        int processed = 0;

        try (BufferedReader reader =
                     new BufferedReader(new FileReader("transactions.csv"))) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                try {
                    String[] parts = line.split(",");

                    // Expect: transactionId, amount, type
                    if (parts.length != 3) {
                        throw new Exception();
                    }

                    Double.parseDouble(parts[1]); // Check if amount is valid

                    processed++;

                } catch (Exception e) {
                    errors.add(new ParseError(lineNumber, line));
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        System.out.println("Processed: " + processed +
                ", Failed: " + errors.size());

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter("failures.txt"))) {

            for (ParseError error : errors) {
                writer.write(error.toString());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error writing failures file: " + e.getMessage());
        }
    }
}
