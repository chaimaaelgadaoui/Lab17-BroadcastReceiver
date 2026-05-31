package ma.ensa.lab17;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class AirplaneModeReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_AIRPLANE_MODE_CHANGED.equals(intent.getAction())) {

            boolean isAirplaneOn = intent.getBooleanExtra("state", false);

            String message = isAirplaneOn
                    ? context.getString(R.string.airplane_on)
                    : context.getString(R.string.airplane_off);

            Toast.makeText(context, message, Toast.LENGTH_LONG).show();

            // Broadcast interne → met à jour le journal dans MainActivity
            Intent update = new Intent("ma.ensa.lab17.AIRPLANE_UPDATE");
            update.putExtra("message", message);
            context.sendBroadcast(update);
        }
    }
}