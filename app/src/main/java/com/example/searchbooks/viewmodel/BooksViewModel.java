package com.example.searchbooks.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.searchbooks.R;
import com.example.searchbooks.modelo.Book;

import java.util.ArrayList;
import java.util.List;

public class BooksViewModel extends ViewModel {

    private List<Book> books;
    private MutableLiveData<Book> foundBook;

    public BooksViewModel(){
        books = new ArrayList<>();
        books.add(new Book("Orgullo y Prejuicio", "Jane Austen", 1813, "Historia romántica y crítica social de la Inglaterra del siglo XIX.", R.drawable.oyp));
        books.add(new Book("1984", "George Orwell", 1949, "Distopía sobre un estado totalitario y vigilancia extrema sobre sus ciudadanos.", R.drawable.l1984));
        books.add(new Book("Rayuela", "Julio Cortázar", 1963, "Novela experimental.", R.drawable.rayuela));
        books.add(new Book("La sombra del viento", "Carlos Ruiz Zafón", 2001, "Misterio en la Barcelona de posguerra.", R.drawable.sombra));
    }

    public void searchBook(String title){
        Book result = null;
        for (Book book : books){
            if(book.getTitle().toLowerCase().contains(title.toLowerCase())){
                result = book;
                break;
            }
        }
        getFoundBook().setValue(result);
        }
    public MutableLiveData<Book> getFoundBook() {
        if (foundBook == null) {
            foundBook = new MutableLiveData<>();
        }
        return foundBook;
    }
}
