package com.example.api_atvaizdavimas;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.example.api_atvaizdavimas.utilities.ApiDataReader;
import com.example.api_atvaizdavimas.utilities.AsyncDataLoader;
import com.example.api_atvaizdavimas.utilities.Constants;

import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    private TextView tvStatus;
    private ImageView ivDog;
    private Switch swUseAsyncTask;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        this.tvStatus = findViewById(R.id.tv_status);
        this.ivDog = findViewById(R.id.Iv_Dog);
        this.swUseAsyncTask = findViewById(R.id.sw_use_async_task);
    }

    public void onBtnGetDataClick(View view) {
        this.tvStatus.setText(R.string.loading_data);

        if (this.swUseAsyncTask.isChecked()) {
            getDataByAsyncTask();
        } else {
            getDataByThread();
        }
    }
    private void getDataByAsyncTask() {
        new AsyncDataLoader() {
            @Override
            protected void onPostExecute(String result) {
                tvStatus.setText(R.string.data_loaded);
                if (result != null) {
                    Glide.with(MainActivity.this).load(result).into(ivDog);
                }
            }
        }.execute(Constants.DOG_API);
    }

    private void getDataByThread() {
        Runnable getDataRunnable = () -> {
            try {
                String result = ApiDataReader.getValuesFromApi(Constants.DOG_API);
                runOnUiThread(() -> {
                    tvStatus.setText(R.string.data_loaded);
                    if (result != null) {
                        Glide.with(this).load(result).into(ivDog);
                    }
                });
            } catch (IOException e) {
                e.printStackTrace();
            }
        };
        new Thread(getDataRunnable).start();
    }
}