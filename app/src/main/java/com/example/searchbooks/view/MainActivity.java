package com.example.searchbooks.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.searchbooks.databinding.ActivityMainBinding;
import com.example.searchbooks.viewmodel.BooksViewModel;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private BooksViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(BooksViewModel.class);

        viewModel.getFoundBook().observe(this, book -> {
            if(book != null){

                Intent intent = new Intent(MainActivity.this, DetailsActivity.class);
                intent.putExtra("book", book);
                startActivity(intent);
            } else {
                Toast.makeText(this, "No se encontró el libro.", Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnSearch.setOnClickListener(v -> {
            String title = binding.editTitle.getText().toString().trim();
            if(!title.isEmpty()){
                viewModel.searchBook(title);
            } else {
                Toast.makeText(this, "Ingrese un título para buscar.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
