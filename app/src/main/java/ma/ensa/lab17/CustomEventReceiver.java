package ma.ensa.lab17;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class CustomEventReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();

        if ("ma.ensa.lab17.CUSTOM_EVENT".equals(action)) {
            String message = intent.getStringExtra("message");
            if (message != null) {
                Toast.makeText(
                        context,
                        context.getString(R.string.custom_received, message),
                        Toast.LENGTH_LONG
                ).show();
            }
        }
    }
}