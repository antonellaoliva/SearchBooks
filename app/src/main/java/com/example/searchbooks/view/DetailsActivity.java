package com.example.searchbooks.view;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.example.searchbooks.databinding.ActivityDetailBinding;
import com.example.searchbooks.modelo.Book;


public class DetailsActivity extends AppCompatActivity {

    private ActivityDetailBinding binding;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Book book = (Book) getIntent().getSerializableExtra("book");
        if (book != null) {
            binding.txtTitle.setText(book.getTitle());
            binding.txtAuthor.setText(book.getAuthor());
            binding.txtYear.setText(String.valueOf(book.getYear()));
            binding.txtDescription.setText(book.getDescription());
            binding.imageBook.setImageResource(book.getImage());

        }
    }
}
