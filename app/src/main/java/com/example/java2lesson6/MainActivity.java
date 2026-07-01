package com.example.java2lesson6;

import android.content.Intent;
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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.java2lesson6.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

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


        userList.add(new User(
                "Алексей",
                "Android-разработчик",
                "https://picsum.photos/seed/alexey/600/400",
                "Разрабатывает мобильные приложения на Java и Kotlin. Изучает RecyclerView, Retrofit, Room и архитектуру MVVM."
        ));

        userList.add(new User(
                "Мария",
                "UI/UX дизайнер",
                "https://picsum.photos/seed/maria/600/400",
                "Создаёт удобные и красивые интерфейсы для мобильных приложений и веб-сайтов."
        ));

        userList.add(new User(
                "Данияр",
                "Backend-разработчик",
                "https://picsum.photos/seed/daniyar/600/400",
                "Разрабатывает серверную часть приложений, работает с базами данных, API и системой авторизации."
        ));

        userList.add(new User(
                "Анна",
                "Фотограф",
                "https://picsum.photos/seed/anna/600/400",
                "Занимается портретной и городской фотографией. Любит путешествовать и создавать необычные снимки."
        ));

        userList.add(new User(
                "Тимур",
                "Frontend-разработчик",
                "https://picsum.photos/seed/timur/600/400",
                "Создаёт современные сайты с использованием JavaScript, React, HTML и CSS."
        ));

        userList.add(new User(
                "Екатерина",
                "Маркетолог",
                "https://picsum.photos/seed/ekaterina/600/400",
                "Продвигает бренды в социальных сетях, анализирует аудиторию и создаёт рекламные кампании."
        ));

        userList.add(new User(
                "Нурсултан",
                "Data Analyst",
                "https://picsum.photos/seed/nursultan/600/400",
                "Анализирует большие объёмы данных, строит графики и помогает компаниям принимать решения."
        ));

        userList.add(new User(
                "София",
                "Веб-дизайнер",
                "https://picsum.photos/seed/sofia/600/400",
                "Разрабатывает дизайн лендингов, интернет-магазинов и корпоративных сайтов."
        ));

        userList.add(new User(
                "Максим",
                "Java-разработчик",
                "https://picsum.photos/seed/maxim/600/400",
                "Создаёт приложения на Java, работает с коллекциями, многопоточностью и базами данных."
        ));

        userList.add(new User(
                "Айдана",
                "Project Manager",
                "https://picsum.photos/seed/aidana/600/400",
                "Организует работу команды, контролирует сроки и помогает успешно завершать проекты."
        ));

        userList.add(new User(
                "Илья",
                "DevOps-инженер",
                "https://picsum.photos/seed/ilya/600/400",
                "Настраивает серверы, автоматизирует развёртывание приложений и работает с Docker."
        ));

        userList.add(new User(
                "Алина",
                "Мобильный дизайнер",
                "https://picsum.photos/seed/alina/600/400",
                "Проектирует интерфейсы Android и iOS приложений, создаёт прототипы и дизайн-системы."
        ));

        userList.add(new User(
                "Арсен",
                "Game Developer",
                "https://picsum.photos/seed/arsen/600/400",
                "Разрабатывает игры, создаёт игровую механику и работает с Unity и языком C#."
        ));

        userList.add(new User(
                "Полина",
                "Контент-менеджер",
                "https://picsum.photos/seed/polina/600/400",
                "Готовит статьи, изображения и публикации для сайтов и социальных сетей."
        ));

        userList.add(new User(
                "Руслан",
                "QA-инженер",
                "https://picsum.photos/seed/ruslan/600/400",
                "Проверяет приложения, находит ошибки и помогает улучшать качество программного продукта."
        ));



        userAdapter = new UserAdapter(userList, user ->
        {
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            intent.putExtra("user",user);
            startActivity(intent);
        });

        recyclerView.setLayoutManager(
                new GridLayoutManager(this,6)
        );


        recyclerView.setAdapter(userAdapter);

        binding.btnAdd.setOnClickListener(view->{

            User newUser = new User(
                    "flsdj",
                    "JFDLS",
                    "fdls",
                    "fjlksj"
            );
            userAdapter.addItem(newUser);

            binding.recyclerViewUsers.smoothScrollToPosition(
                    userAdapter.getItemCount() - 1
            );
        });
    }

}