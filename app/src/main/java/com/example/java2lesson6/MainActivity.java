package com.example.java2lesson6;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;
import android.view.View;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.java2lesson6.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private RecyclerView recyclerView;
    private UserAdapter userAdapter;
    private List<User> userList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        recyclerView = findViewById(R.id.recyclerViewUsers);
        userList = new ArrayList<>();

        userList.add(
                new User(
                        "Алексей",
                        "Android-разработчик"
                )
        );

        userList.add(
                new User(
                        "Мария",
                        "UI/UX-дизайнер"
                )
        );

        userList.add(
                new User(
                        "Иван",
                        "Backend-разработчик"
                )
        );

        userList.add(
                new User(
                        "Анна",
                        "Frontend-разработчик"
                )
        );

        userList.add(
                new User(
                        "Даниил",
                        "Mobile-разработчик"
                )
        );
  userList.add(
                new User(
                        "Алексей",
                        "Android-разработчик"
                )
        );

        userList.add(
                new User(
                        "Мария",
                        "UI/UX-дизайнер"
                )
        );

        userList.add(
                new User(
                        "Иван",
                        "Backend-разработчик"
                )
        );

        userList.add(
                new User(
                        "Анна",
                        "Frontend-разработчик"
                )
        );

        userList.add(
                new User(
                        "Даниил",
                        "Mobile-разработчик"
                )
        );
  userList.add(
                new User(
                        "Алексей",
                        "Android-разработчик"
                )
        );

        userList.add(
                new User(
                        "Мария",
                        "UI/UX-дизайнер"
                )
        );

        userList.add(
                new User(
                        "Иван",
                        "Backend-разработчик"
                )
        );

        userList.add(
                new User(
                        "Анна",
                        "Frontend-разработчик"
                )
        );

        userList.add(
                new User(
                        "Даниил",
                        "Mobile-разработчик"
                )
        );

        userAdapter = new UserAdapter(userList);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerView.setAdapter(userAdapter);
    }

}