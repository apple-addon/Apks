package Re;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1991v0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c4 f18156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18158c;

    public C1991v0(c4 c4Var) {
        C5538m.h(c4Var);
        this.f18156a = c4Var;
    }

    public final void a() {
        c4 c4Var = this.f18156a;
        c4Var.j0();
        c4Var.k().g();
        c4Var.k().g();
        if (this.f18157b) {
            c4Var.j().f17987H.b("Unregistering connectivity change receiver");
            this.f18157b = false;
            this.f18158c = false;
            try {
                c4Var.f17778x.f17583a.unregisterReceiver(this);
            } catch (IllegalArgumentException e10) {
                c4Var.j().f17991f.a(e10, "Failed to unregister the network broadcast receiver");
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        c4 c4Var = this.f18156a;
        c4Var.j0();
        String action = intent.getAction();
        c4Var.j().f17987H.a(action, "NetworkBroadcastReceiver received action");
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            c4Var.j().f17994j.a(action, "NetworkBroadcastReceiver received unknown action");
            return;
        }
        C1962p0 c1962p0 = c4Var.f17758b;
        c4.t(c1962p0);
        boolean zR = c1962p0.r();
        if (this.f18158c != zR) {
            this.f18158c = zR;
            c4Var.k().r(new RunnableC1986u0(this, zR));
        }
    }
}
