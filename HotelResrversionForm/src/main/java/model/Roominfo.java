package model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Roominfo {
    private String roomId;
    private String type;
    private String description;
    private double pricePerNight;
    private int maxGuest;
    private boolean availability;
    private int floor;
}
