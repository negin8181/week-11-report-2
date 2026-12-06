
package com.example.report02;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView txtCount, txtConnection;
    private TextView txtStatus, txtPercent;
    private ProgressBar batteryProgress;

    private int count = 0;

    private final BroadcastReceiver batteryReceiver =
            new BroadcastReceiver() {

                @Override
                public void onReceive(Context context, Intent intent) {

                    count++;

                    int level = intent.getIntExtra(
                            BatteryManager.EXTRA_LEVEL, -1);

                    int scale = intent.getIntExtra(
                            BatteryManager.EXTRA_SCALE, -1);

                    int plugged = intent.getIntExtra(
                            BatteryManager.EXTRA_PLUGGED, 0);

                    int status = intent.getIntExtra(
                            BatteryManager.EXTRA_STATUS, -1);

                    int percent = 0;

                    if (level >= 0 && scale > 0) {
                        percent = level * 100 / scale;
                    }

                    String connection;

                    switch (plugged) {
                        case BatteryManager.BATTERY_PLUGGED_AC:
                            connection = "AC";
                            break;

                        case BatteryManager.BATTERY_PLUGGED_USB:
                            connection = "USB";
                            break;

                        case BatteryManager.BATTERY_PLUGGED_WIRELESS:
                            connection = "Wireless";
                            break;

                        default:
                            connection = "Battery";
                    }

                    String batteryStatus;

                    switch (status) {
                        case BatteryManager.BATTERY_STATUS_CHARGING:
                            batteryStatus = "충전 중";
                            break;

                        case BatteryManager.BATTERY_STATUS_DISCHARGING:
                            batteryStatus = "방전 중";
                            break;

                        case BatteryManager.BATTERY_STATUS_FULL:
                            batteryStatus = "충전 완료";
                            break;

                        case BatteryManager.BATTERY_STATUS_NOT_CHARGING:
                            batteryStatus = "충전 안 함";
                            break;

                        default:
                            batteryStatus = "알 수 없음";
                    }

                    txtCount.setText("수신 횟수 : " + count);
                    txtConnection.setText("연결 : " + connection);
                    txtStatus.setText("상태 : " + batteryStatus);

                    batteryProgress.setProgress(percent);
                    txtPercent.setText(percent + " %");
                }
            };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    androidx.core.graphics.Insets bars =
                            insets.getInsets(
                                    WindowInsetsCompat.Type.systemBars());

                    v.setPadding(bars.left, bars.top,
                            bars.right, bars.bottom);

                    return insets;
                });

        txtCount = findViewById(R.id.txtCount);
        txtConnection = findViewById(R.id.txtConnection);
        txtStatus = findViewById(R.id.txtStatus);
        txtPercent = findViewById(R.id.txtPercent);
        batteryProgress = findViewById(R.id.batteryProgress);
    }

    @Override
    protected void onStart() {
        super.onStart();

        registerReceiver(batteryReceiver,
                new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
    }

    @Override
    protected void onStop() {
        unregisterReceiver(batteryReceiver);
        super.onStop();
    }
}
