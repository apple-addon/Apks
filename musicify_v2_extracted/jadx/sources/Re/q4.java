package Re;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.C4697t5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q4 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R0 f18074a;

    public q4(R0 r10) {
        this.f18074a = r10;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        R0 r10 = this.f18074a;
        if (intent == null) {
            C1947m0 c1947m0 = r10.f17600j;
            R0.h(c1947m0);
            c1947m0.f17994j.b("App receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            C1947m0 c1947m1 = r10.f17600j;
            R0.h(c1947m1);
            c1947m1.f17994j.b("App receiver called with null action");
            return;
        }
        if (action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
            C4697t5.a();
            if (r10.f17595g.r(null, I.f17339V0)) {
                C1947m0 c1947m2 = r10.f17600j;
                R0.h(c1947m2);
                c1947m2.f17987H.b("App receiver notified triggers are available");
                O0 o10 = r10.f17601k;
                R0.h(o10);
                Kc.b bVar = new Kc.b();
                bVar.f10761b = r10;
                o10.r(bVar);
                return;
            }
            return;
        }
        if (!action.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
            C1947m0 c1947m3 = r10.f17600j;
            R0.h(c1947m3);
            c1947m3.f17994j.b("App receiver called with unknown action");
        } else if (r10.f17595g.r(null, I.f17329Q0)) {
            C1947m0 c1947m4 = r10.f17600j;
            R0.h(c1947m4);
            c1947m4.f17987H.b("[sgtm] App Receiver notified batches are available");
            O0 o11 = r10.f17601k;
            R0.h(o11);
            r4 r4Var = new r4();
            r4Var.f18093b = this;
            o11.r(r4Var);
        }
    }
}
