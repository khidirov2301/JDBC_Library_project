package entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Category {
    private int id;
    private String name;
    private LocalDateTime created_date;
    private Boolean is_visible;

}
