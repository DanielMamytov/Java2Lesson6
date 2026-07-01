package com.example.java2lesson6;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.java2lesson6.databinding.ItemUserBinding;

import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {


    private final List<User> userList;
    private final OnUserClickListener userClickListener;

    public UserAdapter(List<User> userList, OnUserClickListener userClickListener) {
        this.userList = userList;
        this.userClickListener = userClickListener;

    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemUserBinding binding = ItemUserBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );

        return new UserViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        User user = userList.get(position);
        holder.bind(user);
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    private void deleteItem(int position){
        if (position == RecyclerView.NO_POSITION){
            return;
        }
        userList.remove(position);
        notifyItemRemoved(position);
    }

    public void addItem(User user) {
        userList.add(user);

        int newPosition = userList.size() - 1;
        notifyItemInserted(newPosition);
    }

    public class UserViewHolder extends RecyclerView.ViewHolder {

        private final ItemUserBinding binding;


        public UserViewHolder(ItemUserBinding binding) {
            super(binding.getRoot());
            this.binding = binding;

        }

        public void bind(User user) {
            binding.tvName.setText(user.getName());
            binding.tvAge.setText(String.valueOf(user.getProfession()));

            Glide.with(binding.ivAvatar)
                    .load(user.getAvatarUrl())
                    .centerCrop()
                    .into(binding.ivAvatar);

            binding.getRoot().setOnClickListener(view ->{
                userClickListener.onUserClick(user);
            });
            binding.ivDelete.setOnClickListener(view ->{
                int position = getAdapterPosition();
                deleteItem(position);
            });
        }
    }
}
