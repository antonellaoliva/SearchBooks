package com.example.searchbooks.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.searchbooks.modelo.Book;

public class DetailsViewModel extends ViewModel {

    private MutableLiveData<Book> book;

    public MutableLiveData<Book> getBook() {
    if(book != null){
        book = new MutableLiveData<>();
    }
        return book;
    }
}
