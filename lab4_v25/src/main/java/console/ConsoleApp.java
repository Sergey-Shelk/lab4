package console;

import core.DataProcessor;
import core.FileUtils;
import models.InputArgs;

import java.io.IOException;
import java.util.List;

public class ConsoleApp {
    public static void main(String[] args) {
        InputArgs inputArgs = new InputArgs(args);

        try {
            List<String> inputLines = FileUtils.readLines(inputArgs.getInputFile());

            List<String> outputLines = DataProcessor.processPipeline(
                    inputLines.toArray(new String[0])
            );

            System.out.println("\nРезультат обработки (пропущенные числа в диапазоне):");
            if (outputLines.isEmpty()) {
                System.out.println("Пропущенных чисел нет");
            } else {
                for (String line : outputLines) {
                    System.out.println(line);
                }
            }

        } catch (IOException e) {
            System.err.println("Ошибка при работе с файлом: " + e.getMessage());
        }
    }
}
