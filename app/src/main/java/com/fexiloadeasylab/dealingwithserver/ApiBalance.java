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

public class ApiBalance extends AppCompatActivity {
    Button loadbtn;
    ProgressBar progress;
    View view;
    TextView tvname, text ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_api_balance);
        loadbtn = findViewById(R.id.loadbtn);
        tvname = findViewById(R.id.tvname);
        text = findViewById(R.id.text);
        view = findViewById(R.id.view);
        progress = findViewById(R.id.progress);


        loadbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                progress.setVisibility(GONE);
                StringRequest stringRequest = new StringRequest("https://tallybondhu.com/bm/balance.php?transaction_id=$sid&user=01979755815&key=8LN2ES65336T6F3G0WJ9AVQU30ZUPUY7MD6845O113F2OKH4RW",
                        response -> {
                            progress.setVisibility(GONE);
                            try
                            {JSONObject jsonObject = new JSONObject(response);

                                String name = jsonObject.getString("balance");

                                tvname.setText(name+ " ৳");
                            } catch (JSONException e) {
                            }
                            ;

                        },
                        error -> {



                        });
                RequestQueue queue = Volley.newRequestQueue(ApiBalance.this);
                queue.add(stringRequest);

            }
        });






    }
}