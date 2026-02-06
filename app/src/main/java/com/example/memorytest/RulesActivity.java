package com.example.memorytest;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RulesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.game_rules);

        String[] rulesArray = getResources().getStringArray(R.array.rules_array);
        List<String> rulesList = new ArrayList<>(Arrays.asList(rulesArray));
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.list_item_rule, R.id.textViewRule, rulesList);
        ListView listView = findViewById(R.id.listView);
        listView.setAdapter(adapter);
    }
}
