package controller;

import container.ComponentContainer;
import entities.Category;

import java.util.List;

import static container.ComponentContainer.*;
import static utils.ScannerUtil.getAction;

public class CategoryController {

    public void start(){
        boolean b = true;
        while(b){
            showMenu();
            int action = getAction();
            switch (action){
                case 1 -> getCategoryList();
                case 2 -> deleteCategory();
                case 3 -> addCategory();
                case 0 -> b = false;
            }
        }

    }

    private void deleteCategory() {
        System.out.print("Enter id: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        int n = categoryService.delete(id);
        if (n != 0){
            System.out.println("Category is deleted");
        }else {
            System.out.println("Category is not deleted");
        }

    }

    private void getCategoryList() {
        List<Category> categoryList = categoryService.getCategoryList();
        categoryList.forEach(System.out::println);
    }

    public void showMenu(){
        System.out.println("""
                1.Category List
                2.Delete category
                3.Add category
                0.Exit
                """);
    }


    public void addCategory(){
        System.out.print("Enter Category name: ");
        String categoryName = scanner.next();
        Category category = new Category();
        category.setName(categoryName);
        ComponentContainer.categoryService.create(category);
    }

}
