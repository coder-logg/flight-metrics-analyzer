import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Путь к файлу json не указан.");
            System.exit(1);
        }
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        String path = args[0];
        try {
            Path path1 = Paths.get(path).toAbsolutePath().normalize();
            String json = Files.readString(path1).replace("\uFEFF", "");
            Tickets tickets = objectMapper.readValue(json, Tickets.class);
            Tickets fromVladivostokToTelaviv = tickets.filterByOriginAndDestination("Владивосток", "Тель-Авив");
            Map<String, Duration> minDurationForCarriers = fromVladivostokToTelaviv.getMinDurationForCarriers();
            int median = fromVladivostokToTelaviv.calculateMedianPrice();
            double average = fromVladivostokToTelaviv.calculateAveragePrice();
            printResult(minDurationForCarriers, average, median);
        } catch (IOException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }

    private static void printResult(Map<String, Duration> minDurationForCarriers, double average, int median) {
        System.out.println("Минимальное время полета между городами Владивосток и Тель-Авив для каждого авиаперевозчика:");
        minDurationForCarriers.forEach((carrier, duration) ->
                System.out.println("\t" + carrier + " -- "
                        + duration.toHoursPart() + " часов " + duration.toMinutesPart() + " минут"));

        System.out.println("Разницу между средней ценой и медианой для полета между городами Владивосток и Тель-Авив: "
                + average + " - " + median + " = " + (average - median));
    }
}
