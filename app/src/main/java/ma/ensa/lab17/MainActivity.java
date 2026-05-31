package ma.ensa.lab17;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.chip.Chip;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private AirplaneModeReceiver airplaneReceiver;
    private boolean isReceiverRegistered = false;
    private TextView tvStatus, tvLog;
    private Chip chipCount;
    private int eventCount = 0;
    private final StringBuilder logHistory = new StringBuilder();

    // Receiver local pour mettre à jour le journal UI depuis les broadcasts
    private final BroadcastReceiver updateReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            String message = intent.getStringExtra("message");
            if (message != null) {
                appendLog(message);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        airplaneReceiver = new AirplaneModeReceiver();
        tvStatus          = findViewById(R.id.tvStatus);
        tvLog             = findViewById(R.id.tvLog);
        chipCount         = findViewById(R.id.chipCount);
        Button btnToggleAirplane = findViewById(R.id.btnToggleAirplane);
        Button btnSendCustom     = findViewById(R.id.btnSendCustom);

        btnToggleAirplane.setOnClickListener(v -> toggleAirplaneReceiver(btnToggleAirplane));
        btnSendCustom.setOnClickListener(v -> sendCustomBroadcast());

        // Enregistrement du receiver de mise à jour du journal
        IntentFilter filter = new IntentFilter("ma.ensa.lab17.AIRPLANE_UPDATE");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(updateReceiver, filter, Context.RECEIVER_NOT_EXPORTED);
        } else {
            registerReceiver(updateReceiver, filter);
        }
    }

    private void toggleAirplaneReceiver(Button btnToggle) {
        if (!isReceiverRegistered) {
            IntentFilter filter = new IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                registerReceiver(airplaneReceiver, filter, Context.RECEIVER_EXPORTED);
            } else {
                registerReceiver(airplaneReceiver, filter);
            }

            isReceiverRegistered = true;
            tvStatus.setText(R.string.status_active);
            btnToggle.setText(R.string.btn_deactivate_receiver);
            appendLog(getString(R.string.log_registered));

        } else {
            unregisterReceiver(airplaneReceiver);
            isReceiverRegistered = false;

            tvStatus.setText(R.string.status_inactive);
            btnToggle.setText(R.string.btn_activate_receiver);
            appendLog(getString(R.string.log_unregistered));
        }
    }

    private void sendCustomBroadcast() {
        Intent intent = new Intent("ma.ensa.lab17.CUSTOM_EVENT");
        intent.putExtra("message", getString(R.string.custom_broadcast_msg));
        sendBroadcast(intent);

        Toast.makeText(this, R.string.custom_broadcast_sent, Toast.LENGTH_SHORT).show();
        appendLog(getString(R.string.log_custom_sent));
    }

    private void appendLog(String message) {
        eventCount++;
        String time = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
        logHistory.insert(0, "[" + time + "] " + message + "\n");
        tvLog.setText(logHistory.toString().trim());

        String countText = eventCount > 1
                ? getString(R.string.event_count_plural, eventCount)
                : getString(R.string.event_count_single, eventCount);
        chipCount.setText(countText);
    }

    @Override
    protected void onDestroy() {
        if (isReceiverRegistered) {
            unregisterReceiver(airplaneReceiver);
        }
        unregisterReceiver(updateReceiver);
        super.onDestroy();
    }
}