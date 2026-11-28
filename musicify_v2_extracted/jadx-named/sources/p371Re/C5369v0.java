package p371Re;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import ne.C20856m;

/* JADX INFO: renamed from: Re.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5369v0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final C5259c4 f18391a;

    /* JADX INFO: renamed from: b */
    public boolean f18392b;

    /* JADX INFO: renamed from: c */
    public boolean f18393c;

    public C5369v0(C5259c4 c5259c4) {
        C20856m.m27427h(c5259c4);
        this.f18391a = c5259c4;
    }

    /* JADX INFO: renamed from: a */
    public final void m7970a() {
        C5259c4 c5259c4 = this.f18391a;
        c5259c4.m7697j0();
        c5259c4.mo7590k().mo7517g();
        c5259c4.mo7590k().mo7517g();
        if (this.f18392b) {
            c5259c4.mo7589j().f18220H.m7868b("Unregistering connectivity change receiver");
            this.f18392b = false;
            this.f18393c = false;
            try {
                c5259c4.f18009x.f17811a.unregisterReceiver(this);
            } catch (IllegalArgumentException e10) {
                c5259c4.mo7589j().f18224f.m7867a(e10, "Failed to unregister the network broadcast receiver");
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C5259c4 c5259c4 = this.f18391a;
        c5259c4.m7697j0();
        String action = intent.getAction();
        c5259c4.mo7589j().f18220H.m7867a(action, "NetworkBroadcastReceiver received action");
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            c5259c4.mo7589j().f18227j.m7867a(action, "NetworkBroadcastReceiver received unknown action");
            return;
        }
        C5333p0 c5333p0 = c5259c4.f17988b;
        C5259c4.m7656t(c5333p0);
        boolean zM7935r = c5333p0.m7935r();
        if (this.f18393c != zM7935r) {
            this.f18393c = zM7935r;
            c5259c4.mo7590k().m7526r(new RunnableC5363u0(this, zM7935r));
        }
    }
}
