import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public record Tickets(
        List<Ticket> tickets
) {
    public Tickets filterByOriginAndDestination(String origin, String destination){
        return new Tickets(tickets.stream()
                .filter(ticket -> ticket.originName().equals(origin) && ticket.destinationName().equals(destination))
                .toList());
    }

    public Map<String, Duration> getMinDurationForCarriers() {
        return tickets.stream()
                .collect(Collectors.toMap(
                        Ticket::carrier,
                        ticket -> Duration.between(ticket.departureDateTime(), ticket.arrivalDateTime()),
                        (duration1, duration2) -> duration1.compareTo(duration2) < 0 ? duration1 : duration2
                ));
    }

    public Integer calculateMedianPrice(){
        return MathUtils.calculateMedian(tickets().stream().map(Ticket::price).toList());
    }

    public double calculateAveragePrice(){
        return tickets.stream().mapToInt(Ticket::price).average().getAsDouble();
    }
}
