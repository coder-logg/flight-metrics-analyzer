import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record Ticket(
        String origin,
        String originName,
        String destination,
        String destinationName,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yy")
        Date departureDate,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "[H:mm][HH:mm]")
        LocalTime departureTime,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yy")
        Date arrivalDate,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "[H:mm][HH:mm]")
        LocalTime arrivalTime,

        String carrier,
        int stops,
        int price,
        @JsonIgnore
        java.time.LocalDateTime departureDateTime,
        @JsonIgnore
        java.time.LocalDateTime arrivalDateTime
) {

    public Ticket {
        if (departureDateTime == null)
            departureDateTime = LocalDateTime.of(departureDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), departureTime);
        if (arrivalDateTime == null)
            arrivalDateTime = LocalDateTime.of(arrivalDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), arrivalTime);

    }

    public Ticket(
            String origin,
            String originName,
            String destination,
            String destinationName,

            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yy")
            Date departureDate,

            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "[H:mm][HH:mm]")
            LocalTime departureTime,

            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yy")
            Date arrivalDate,

            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "[H:mm][HH:mm]")
            LocalTime arrivalTime,

            String carrier,
            int stops,
            int price
    ){
        this(origin,
                originName,
                destination,
                destinationName,
                departureDate,
                departureTime,
                arrivalDate,
                arrivalTime,
                carrier,
                stops,
                price,
                LocalDateTime.of(departureDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), departureTime),
                LocalDateTime.of(arrivalDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), arrivalTime));

    }

}