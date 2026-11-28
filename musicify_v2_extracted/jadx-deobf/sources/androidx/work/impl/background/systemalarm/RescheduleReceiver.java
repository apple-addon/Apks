package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;
import p258M5.AbstractC3639r;
import p279N5.C3870Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    static {
        AbstractC3639r.m5644b("RescheduleReceiver");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
        Objects.toString(intent);
        abstractC3639rM5643a.getClass();
        try {
            C3870Z c3870zM5949f = C3870Z.m5949f(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            c3870zM5949f.getClass();
            synchronized (C3870Z.f13172m) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = c3870zM5949f.f13181i;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    c3870zM5949f.f13181i = pendingResultGoAsync;
                    if (c3870zM5949f.f13180h) {
                        pendingResultGoAsync.finish();
                        c3870zM5949f.f13181i = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (IllegalStateException unused) {
            AbstractC3639r.m5643a().getClass();
        }
    }
}
