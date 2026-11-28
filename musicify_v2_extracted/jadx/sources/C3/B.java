package C3;

import C3.F.c;
import J4.C1373a3;
import J4.G2;
import J4.m4;
import J4.n4;
import android.content.Context;
import android.content.IntentFilter;
import android.os.RemoteException;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import p338q8.Oe;
import p509z3.C7043f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1614c;

    public /* synthetic */ B(Object obj, int i10, Object obj2) {
        this.f1612a = i10;
        this.f1613b = obj;
        this.f1614c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1612a) {
            case 0:
                F f10 = (F) this.f1613b;
                f10.getClass();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                ((Context) this.f1614c).registerReceiver(f10.new c(), intentFilter);
                break;
            case 1:
                G2 g10 = (G2) this.f1613b;
                C1373a3 c1373a3 = g10.f8084h;
                n4 n4Var = (n4) this.f1614c;
                g10.f8095t = n4Var;
                G2.d dVar = new G2.d(g10, n4Var);
                n4Var.Y(dVar);
                g10.f8097v = dVar;
                try {
                    c1373a3.f8391h.o(0, n4Var);
                } catch (RemoteException e10) {
                    C1005x.e("Exception in using media1 API", e10);
                }
                c1373a3.l.f10471a.f10479a.setActive(true);
                g10.f8094s = new m4(n4Var.a(), 0, n4Var.g(), n4Var.d(), n4Var.d(), 0, n4Var.getPlaybackParameters(), n4Var.getRepeatMode(), n4Var.getShuffleModeEnabled(), n4Var.O(), n4Var.n0(), 0, n4Var.h(18) ? n4Var.X() : p509z3.y.f87122L, n4Var.h(22) ? n4Var.getVolume() : 1.0f, 1.0f, n4Var.h(21) ? n4Var.getAudioAttributes() : C7043f.f86736i, 0, n4Var.h(28) ? n4Var.C() : B3.c.f869d, n4Var.Q(), n4Var.h(23) ? n4Var.J() : 0, n4Var.p0(), n4Var.getPlayWhenReady(), 1, n4Var.getPlaybackSuppressionReason(), n4Var.getPlaybackState(), n4Var.isPlaying(), n4Var.isLoading(), n4Var.o0(), n4Var.k0(), n4Var.U(), n4Var.N(), n4Var.h(30) ? n4Var.A() : p509z3.Q.f86674b, n4Var.H());
                g10.l(n4Var.L());
                break;
            default:
                Oe oe2 = (Oe) this.f1614c;
                Integer numValueOf = Integer.valueOf(oe2.f70770b0.getLineCount());
                ListenNowEpoxyController.Q q2 = (ListenNowEpoxyController.Q) this.f1613b;
                q2.f44932a = numValueOf;
                if (q2.f44933b != null) {
                    q2.a(oe2);
                }
                break;
        }
    }
}
