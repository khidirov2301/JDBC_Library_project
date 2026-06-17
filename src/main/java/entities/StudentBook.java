package entities;

import enums.ProfileStatus;
import enums.StudentBookStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentBook {
    private int id;
    private int studentId;
    private int bookId;
    private LocalDateTime createDate;
    private StudentBookStatus studentBookStatus;
    private LocalDateTime returnedDate;
    private LocalDateTime deadlineDate;
    private Book book;
    private Profile profile;
    private int takenCount;
}
