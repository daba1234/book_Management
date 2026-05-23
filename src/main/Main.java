package main;
import config.ConnectionDB;
import entities.Book;
import entities.Category;
import services.IBook;
import services.ICategory;
import services.impt.Bookimpt;
import services.impt.Categoryimpt;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ICategory dao = new Categoryimpt();
        Category c = new Category(); //dao.get(2);
        Scanner scan = new Scanner(System.in);
        System.out.println("veuillez choisir nom de categorie");
        c.setName(scan.nextLine());
        c.setState(false);
        dao.create(c);
        //dao.delete(2);

        for (Category cat : dao.getAll()) {
            System.out.println(cat);
        }




        ICategory categoryDao = new Categoryimpt();

        //  pour la table book
        IBook bookDao = new Bookimpt();


          // Exemple d'ajout d'un livre :
           Category category = categoryDao.get(3);
           if (category != null) {
              Book book = new Book();
              book.setTitle("pagne noir");
              book.setAuthor("Amadou kourouma");
              book.setIsbn("1000");
              book.setCountPage("46");
              book.setPublication_years("2008");
              book.setCategory(category);
              bookDao.create(book);
          }


        // Afficher toutes les categories
        for (Category categorys : categoryDao.getAll()) {
            System.out.println(categorys);
        }

        // Afficher tous les livres
        for (Book book : bookDao.getAll()) {
            System.out.println(book);
        }

        /*
          Autres operations
          categoryDao.get(1);
          categoryDao.create(category);
          categoryDao.update(category);
          categoryDao.delete(1);
          bookDao.get(1);
          bookDao.create(book);
          bookDao.update(book);
          bookDao.delete(1);
          bookDao.getAllByAuthor("Mariama ba);
          bookDao.getAllByCategory("la mort");
          bookDao.getAllByPublicationYear(1960);
         */
        }
    }

