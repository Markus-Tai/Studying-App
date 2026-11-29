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

import com.example.bottomnavigation.databinding.FragmentTwoBinding;
import com.example.bottomnavigation.databinding.FragmentUnitsBinding;

public class FragmentUnits extends Fragment {

    private FragmentUnitsBinding binding;
    private View root;


    // This function is called when this fragment's view is first created
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentUnitsBinding.inflate(inflater, container, false);
        root = binding.getRoot();
        ImageButton backButton = (ImageButton) root.findViewById(R.id.goBackButton);

        backButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                FragmentTransaction transaction = getFragmentManager().beginTransaction();
                FragmentCourse fragmentCourse = new FragmentCourse(); // create an instance of FragmentTwo
                transaction.replace(R.id.nav_host_fragment_activity_main, fragmentCourse);
                transaction.addToBackStack(null);
                transaction.setReorderingAllowed(true);
                transaction.commit();
            }
        });
        ImageButton algebraButton = (ImageButton) root.findViewById(R.id.unit3Button);

        algebraButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                FragmentTransaction transaction = getFragmentManager().beginTransaction();
                FragmentLesson fragmentLesson = new FragmentLesson(); // create an instance of FragmentTwo
                transaction.replace(R.id.nav_host_fragment_activity_main, fragmentLesson);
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