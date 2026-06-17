package service;

import container.ComponentContainer;
import entities.Book;
import entities.StudentBook;
import enums.StudentBookStatus;
import static container.ComponentContainer.*;
import java.time.LocalDateTime;
import java.util.List;

public class StudentBookService {

    public int takeBook(int bId) {

        Book book = ComponentContainer.bookRepository.getBookById(bId);
        if (book == null){
            return 0;
        }
        int currentProfileId = ComponentContainer.currentProfile.getId();
        List<StudentBook> studentBookList = studentBookRepository.studentBookOnHand(currentProfileId);
        if (studentBookList.size() > 10){
            return -1;

        }

        StudentBook studentBook = new StudentBook();
        studentBook.setBookId(bId);
        studentBook.setStudentId(currentProfileId);
        studentBook.setCreateDate(LocalDateTime.now());
        studentBook.setDeadlineDate(LocalDateTime.now().plusDays(book.getAvailableDays()));
        studentBook.setStudentBookStatus(StudentBookStatus.TAKEN);
        return  studentBookRepository.save(studentBook);
    }

    public List<StudentBook> booksOnHand() {
        return studentBookRepository.studentBookOnHand(currentProfile.getId());
    }

    public int returnedBook(int bId) {
        int currentId = currentProfile.getId();
        StudentBook studentBook = studentBookRepository.getStudentBook(currentId,bId);
        if (studentBook == null){
            System.out.println("No data");
            return 0;
        }
        return studentBookRepository.returnBook(studentBook.getId());

    }

    public List<StudentBook> takenBookHistory() {
        return studentBookRepository.takenBookHistory();

    }
}
