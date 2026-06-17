package service;

import container.ComponentContainer;
import entities.Book;
import entities.Category;
import repository.CategoryRepository;

import java.time.LocalDateTime;
import java.util.List;

public class CategoryService {
    CategoryRepository categoryRepository = new CategoryRepository();

    public void create(Category category) {
        if (category.getName() == null || category.getName().isBlank() || category.getName().trim().length() <= 3){
            System.out.println("Category name is wrong");
            return;}
        Category res = ComponentContainer.categoryRepository.getCategoryByName(category.getName());
        if (res != null){
            System.out.println("This Category is already exists");
        }

        category.setIs_visible(true);
        category.setCreated_date(LocalDateTime.now());
        ComponentContainer.categoryRepository.save(category);

    }

    public List<Category> getCategoryList() {
       return categoryRepository.getList();
    }

    public int delete(int id) {
      return categoryRepository.deleteCategoryById(id);

    }

    public List<Book> categoryById(int categoryId) {
                return ComponentContainer.bookRepository.getBooksByCategoryId(categoryId);
    }
}
