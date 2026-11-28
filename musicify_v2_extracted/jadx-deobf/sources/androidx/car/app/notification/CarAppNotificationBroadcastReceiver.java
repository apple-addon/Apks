package androidx.car.app.notification;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.car.app.IStartCarApp;
import androidx.car.app.notification.CarAppNotificationBroadcastReceiver;
import androidx.car.app.utils.RemoteUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class CarAppNotificationBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f30368a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, final Intent intent) {
        IBinder binder;
        ComponentName componentName = (ComponentName) intent.getParcelableExtra("androidx.car.app.notification.COMPONENT_EXTRA_KEY");
        intent.removeExtra("androidx.car.app.notification.COMPONENT_EXTRA_KEY");
        intent.setComponent(componentName);
        Bundle extras = intent.getExtras();
        if (extras != null) {
            binder = extras.getBinder("androidx.car.app.extra.START_CAR_APP_BINDER_KEY");
            extras.remove("androidx.car.app.extra.START_CAR_APP_BINDER_KEY");
        } else {
            binder = null;
        }
        if (binder == null) {
            intent.toString();
            return;
        }
        final IStartCarApp iStartCarAppAsInterface = IStartCarApp.Stub.asInterface(binder);
        Objects.requireNonNull(iStartCarAppAsInterface);
        RemoteUtils.m11429d("startCarApp from notification", new RemoteUtils.InterfaceC8798b() { // from class: z.a
            @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8798b
            public final Object call() throws RemoteException {
                int i10 = CarAppNotificationBroadcastReceiver.f30368a;
                iStartCarAppAsInterface.startCarApp(intent);
                return null;
            }
        });
    }
}
