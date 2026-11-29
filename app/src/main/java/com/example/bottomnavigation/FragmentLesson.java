package com.example.bottomnavigation;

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
import com.example.bottomnavigation.databinding.FragmentTwoBinding;
import com.example.bottomnavigation.databinding.FragmentUnitsBinding;

public class FragmentLesson extends Fragment {

    private FragmentLessonBinding binding;
    private View root;


    // This function is called when this fragment's view is first created
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentLessonBinding.inflate(inflater, container, false);
        root = binding.getRoot();
        Button positiveSlopeButton = (Button) root.findViewById(R.id.positiveSlope);

        positiveSlopeButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                FragmentTransaction transaction = getFragmentManager().beginTransaction();
                FragmentPositiveSlope fragmentPositiveSlope = new FragmentPositiveSlope(); // create an instance of FragmentTwo
                transaction.replace(R.id.nav_host_fragment_activity_main, fragmentPositiveSlope);
                transaction.addToBackStack(null);
                transaction.setReorderingAllowed(true);
                transaction.commit();
            }
        });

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