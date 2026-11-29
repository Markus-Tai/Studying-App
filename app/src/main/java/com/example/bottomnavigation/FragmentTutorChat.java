package com.example.bottomnavigation;

import android.media.Image;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.SearchView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.example.bottomnavigation.databinding.FragmentLessonBinding;
import com.example.bottomnavigation.databinding.FragmentTutorChatBinding;
import com.example.bottomnavigation.databinding.FragmentTwoBinding;
import com.example.bottomnavigation.databinding.FragmentUnitsBinding;

public class FragmentTutorChat extends Fragment {

    private FragmentTutorChatBinding binding;
    private View root;


    // This function is called when this fragment's view is first created
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentTutorChatBinding.inflate(inflater, container, false);
        root = binding.getRoot();


        setupScreen();
        return root;
    }

    // This function is called when this fragment's view is destroyed
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
        root = null;
    }





    void setupScreen() {


        // Since we're now in a Fragment and not an Activity, we can't just call findViewById()
        // directly. Instead, need to call root.findViewById() to to the connect XML views.

    }
}