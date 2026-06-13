package com.example.weatherapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.*;
import com.android.volley.*;
import com.android.volley.toolbox.*;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    EditText cityInput;
    Button searchBtn;
    TextView result;

    String API_KEY="4bfc9e3372ce9c2d6fa80d47d534ebc6";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityInput=findViewById(R.id.cityInput);
        searchBtn=findViewById(R.id.searchBtn);
        result=findViewById(R.id.result);

        searchBtn.setOnClickListener(v -> {

            String city=cityInput.getText().toString();

            String url=
                    "https://api.openweathermap.org/data/2.5/weather?q="
                            +city+"&appid="+API_KEY+"&units=metric";

            RequestQueue queue=
                    Volley.newRequestQueue(this);

            JsonObjectRequest request=
                    new JsonObjectRequest(
                            Request.Method.GET,
                            url,
                            null,

                            response -> {

                                try {

                                    JSONObject main=
                                            response.getJSONObject("main");

                                    double temp=
                                            main.getDouble("temp");

                                    result.setText(
                                            "Temperature: "
                                                    +temp+"°C");

                                }
                                catch(Exception e){

                                    result.setText(
                                            e.getMessage());

                                }

                            },

                            error -> result.setText(
                                    "Error fetching data")

                    );

            queue.add(request);

        });

    }

}