package com.fexiloadeasylab.dealingwithserver;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {
    Button loadbtn;
    ProgressBar progress;
    TextView tvname, tvmobile, tvemail, tvadress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        loadbtn = findViewById(R.id.loadbtn);
        tvname = findViewById(R.id.tvname);
        tvmobile = findViewById(R.id.tvmobile);
        tvemail = findViewById(R.id.tvemail);
        tvadress = findViewById(R.id.tvadress);
        progress = findViewById(R.id.progress);


        loadbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                progress.setVisibility(VISIBLE);
                StringRequest stringRequest = new StringRequest("https://alaminithub.xyz/app/info.json",
                        response -> {
                    progress.setVisibility(GONE);
                            try
                             {JSONObject jsonObject = new JSONObject(response);

                               String name = jsonObject.getString("Name");
                               String email = jsonObject.getString("Email");
                               String mobile = jsonObject.getString("Mobile");
                               String adress = jsonObject.getString("Adress");

                               tvname.setText(name);
                               tvmobile.setText(mobile);
                               tvemail.setText(email);
                               tvadress.setText(adress);

                            } catch (JSONException e) {
                                throw new RuntimeException(e);
                            }
                            ;

                        },
                        error -> {



                        });
                RequestQueue queue = Volley.newRequestQueue(MainActivity.this);
                queue.add(stringRequest);

            }
        });






    }
}