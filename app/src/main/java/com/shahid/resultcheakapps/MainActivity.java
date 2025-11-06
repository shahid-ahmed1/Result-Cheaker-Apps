package com.shahid.resultcheakapps;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {
EditText userRolls;
Button viewResult;
TextView tvDisplyResult,tvDisplyResult2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        userRolls = findViewById(R.id.userRoll);
        viewResult = findViewById(R.id.viewResult);
        tvDisplyResult = findViewById(R.id.tvDisplyResult);
        tvDisplyResult2 = findViewById(R.id.tvDisplyResult2);



        viewResult.setOnClickListener(view -> {

            String url = "http://192.168.31.25/test-json/jsonarry.json"; // এখানে server URL
            RequestQueue queue = Volley.newRequestQueue(this);

            StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                    response -> {
//                        try {
//                            JSONObject jsonObject = new JSONObject(response);
//
//                            String userRoll = userRolls.getText().toString().trim();
//                            boolean found = false;
//
//                            for (int i = 0; i < jsonObject.length(); i++) {
//                                JSONObject obj = jsonObject.getJSONObject(i);
//                                if (obj.has(userRoll)) {
//                                    String result = obj.getString(userRoll);
//                                    tvDisplyResult.setText("Roll: " + userRoll + "\nResult: " + result);
//                                    found = true;
//                                    break;
//                                }
//                            }
//
//                            if (!found) {
//                                Toast.makeText(this, "No result found for this roll!", Toast.LENGTH_SHORT).show();
//                                tvDisplyResult.setText("");
//                            }
//
//                        } catch (JSONException e) {
//                            e.printStackTrace();
//                           tvDisplyResult.setText("Parsing error: " + e.getMessage());
//                        }
                        try {
                            JSONObject jsonObject = new JSONObject(response);

                            String userRoll = userRolls.getText().toString();

                            if (jsonObject.has(userRoll)) {
                                String result = jsonObject.getString(userRoll);
                                String formattedResult = String.format("%.2f", Double.parseDouble(result));
                                tvDisplyResult.setText("Roll: " + userRoll + "\n\nResult: " + formattedResult);
                                Double resultInr = Double.parseDouble(formattedResult);
                                if (resultInr == 4.00){
                                tvDisplyResult2.setText("You got A+");
                                }
                                if (resultInr >= 3.50 && resultInr <= 4.00){
                                    tvDisplyResult2.setText("You got A-");
                                }
                                if (resultInr >=3.0 && resultInr <= 3.50){
                                    tvDisplyResult2.setText("You got B+");
                                }
                                if (resultInr >=2.5 && resultInr <= 3.0){
                                    tvDisplyResult2.setText("You got B-");
                                }
                                if (resultInr >=2.0 && resultInr <= 2.5){
                                    tvDisplyResult2.setText("You got C+");
                                }



                            } else {
                                Toast.makeText(this, "No result found for this roll!", Toast.LENGTH_SHORT).show();
                                tvDisplyResult.setText("");
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(this, "Parsing error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        }

                    },
                    error -> Toast.makeText(this, "Network error: " + error.getMessage(), Toast.LENGTH_SHORT).show()
            );

            queue.add(stringRequest);


        });



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}