package com.example.java2lesson6;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.example.java2lesson6.databinding.ActivityMainBinding;


public class MainActivity2 extends AppCompatActivity {

    private ImageView imageView;
    private TextView tvName;
    private TextView tvDescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main2);

        User user = (User) getIntent()
                .getSerializableExtra("user");

        if (user == null) {
            finish();
            return;
        }
        tvName = findViewById(R.id.tvNameDetail);
        tvDescription = findViewById(R.id.tvAgeDetail);
        imageView = findViewById(R.id.ivAvatarDetail);

        tvName.setText(user.getName());
        tvDescription.setText(
                String.valueOf(user.getDescription())
        );

        Glide.with(this)
                .load(user.getAvatarUrl())
                .centerCrop()
                .into(imageView);
    }
}