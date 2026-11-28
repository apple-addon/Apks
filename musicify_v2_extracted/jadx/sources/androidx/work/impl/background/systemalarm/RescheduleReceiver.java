package androidx.work.impl.background.systemalarm;

import M5.r;
import N5.Z;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    static {
        r.b("RescheduleReceiver");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        r rVarA = r.a();
        Objects.toString(intent);
        rVarA.getClass();
        try {
            Z zF = Z.f(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            zF.getClass();
            synchronized (Z.f13008m) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = zF.f13017i;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    zF.f13017i = pendingResultGoAsync;
                    if (zF.f13016h) {
                        pendingResultGoAsync.finish();
                        zF.f13017i = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (IllegalStateException unused) {
            r.a().getClass();
        }
    }
}
