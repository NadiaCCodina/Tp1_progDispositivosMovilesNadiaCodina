package com.nadia.modoavion;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class ModoAvion extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

            boolean estadoModoAvion = intent.getBooleanExtra("state", false);

            if (estadoModoAvion) {
                Toast.makeText(context, "Modo Avión ACTIVADO", Toast.LENGTH_SHORT).show();
                Intent marcar = new Intent(Intent.ACTION_DIAL);
                marcar.setData(android.net.Uri.parse (  "tel: 2664553747"));
                marcar.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(marcar);
            } else {
                Toast.makeText(context, "Modo Avión DESACTIVADO", Toast.LENGTH_SHORT).show();
            }

    }
}