package p371Re;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.C17256t5;
import p225Kc.RunnableC3261b;

/* JADX INFO: renamed from: Re.q4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5343q4 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final C5198R0 f18309a;

    public C5343q4(C5198R0 c5198r0) {
        this.f18309a = c5198r0;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C5198R0 c5198r0 = this.f18309a;
        if (intent == null) {
            C5315m0 c5315m0 = c5198r0.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18227j.m7868b("App receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            C5315m0 c5315m1 = c5198r0.f17828j;
            C5198R0.m7584h(c5315m1);
            c5315m1.f18227j.m7868b("App receiver called with null action");
            return;
        }
        if (action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
            C17256t5.m21730a();
            if (c5198r0.f17823g.m7745r(null, C5153I.f17560V0)) {
                C5315m0 c5315m2 = c5198r0.f17828j;
                C5198R0.m7584h(c5315m2);
                c5315m2.f18220H.m7868b("App receiver notified triggers are available");
                C5184O0 c5184o0 = c5198r0.f17829k;
                C5198R0.m7584h(c5184o0);
                RunnableC3261b runnableC3261b = new RunnableC3261b();
                runnableC3261b.f10883b = c5198r0;
                c5184o0.m7526r(runnableC3261b);
                return;
            }
            return;
        }
        if (!action.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
            C5315m0 c5315m3 = c5198r0.f17828j;
            C5198R0.m7584h(c5315m3);
            c5315m3.f18227j.m7868b("App receiver called with unknown action");
        } else if (c5198r0.f17823g.m7745r(null, C5153I.f17550Q0)) {
            C5315m0 c5315m4 = c5198r0.f17828j;
            C5198R0.m7584h(c5315m4);
            c5315m4.f18220H.m7868b("[sgtm] App Receiver notified batches are available");
            C5184O0 c5184o1 = c5198r0.f17829k;
            C5198R0.m7584h(c5184o1);
            RunnableC5349r4 runnableC5349r4 = new RunnableC5349r4();
            runnableC5349r4.f18328b = this;
            c5184o1.m7526r(runnableC5349r4);
        }
    }
}
