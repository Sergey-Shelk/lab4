package models;

public class InputArgs {
    private String inputFile;
    private String outputFile;
    private boolean hasOutputFile;

    public InputArgs(String[] args) {
        parseArgs(args);
    }

    private void parseArgs(String[] args) {
        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("-i") && i + 1 < args.length) {
                inputFile = args[i + 1];
                i++;
            } else if (args[i].equals("-o") && i + 1 < args.length) {
                outputFile = args[i + 1];
                hasOutputFile = true;
                i++;
            }
        }
    }

    public String getInputFile() {
        return inputFile;
    }

    public String getOutputFile() {
        return outputFile;
    }

    public boolean hasOutputFile() {
        return hasOutputFile;
    }

    public boolean isValid() {
        return inputFile != null && !inputFile.isEmpty();
    }
}