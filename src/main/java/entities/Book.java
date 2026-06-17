package entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Book {
    private int id;
    private String title;
    private String author;
    private int categoryId;
    private LocalDate publishedDate;
    private int availableDays;
    private boolean isVisible;
    private LocalDateTime createdDate;
    private String categoryName;
}
