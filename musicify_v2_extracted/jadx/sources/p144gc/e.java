package p144gc;

import P9.a;
import P9.f;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.apple.android.music.events.ConnectedToCellularEvent;
import com.apple.android.music.events.ConnectedToWifiEvent;
import p102ec.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f58719a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        d dVarD = d.d();
        dVarD.f58714e.set(null);
        dVarD.f58715f.set(null);
        d.d().getClass();
        if (!d.f(context)) {
            f.a(new a(com.apple.android.music.viewmodel.e.NETWORK_AVAILABILITY_CHANGE));
            b.INSTANCE.t();
            return;
        }
        try {
            d dVarD2 = d.d();
            synchronized (dVarD2.f58713d) {
                dVarD2.f58713d.notifyAll();
            }
        } catch (IllegalMonitorStateException unused) {
        }
        f.a(new a(com.apple.android.music.viewmodel.e.NETWORK_AVAILABILITY_CHANGE));
        try {
            d.d().getClass();
            if (d.g()) {
                d dVarD3 = d.d();
                synchronized (dVarD3.f58711b) {
                    dVarD3.f58711b.notifyAll();
                }
                p248lh.b.b().f(new ConnectedToWifiEvent());
                b.INSTANCE.t();
            }
        } catch (IllegalMonitorStateException unused2) {
        }
        try {
            d.d().getClass();
            if (d.e(context)) {
                d dVarD4 = d.d();
                synchronized (dVarD4.f58712c) {
                    dVarD4.f58712c.notifyAll();
                }
                p248lh.b.b().f(new ConnectedToCellularEvent());
                b.INSTANCE.s();
            }
        } catch (IllegalMonitorStateException unused3) {
        }
    }
}
