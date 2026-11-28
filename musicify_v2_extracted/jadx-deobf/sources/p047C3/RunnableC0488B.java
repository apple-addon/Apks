package p047C3;

import android.content.Context;
import android.content.IntentFilter;
import android.os.RemoteException;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import p025B3.C0231c;
import p047C3.C0492F.c;
import p196J4.C2572G2;
import p196J4.C2672a3;
import p196J4.C2745m4;
import p196J4.C2751n4;
import p829q8.AbstractC22122Oe;
import p987z3.C25716Q;
import p987z3.C25727f;
import p987z3.C25746y;

/* JADX INFO: renamed from: C3.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0488B implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1605a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1606b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1607c;

    public /* synthetic */ RunnableC0488B(Object obj, int i10, Object obj2) {
        this.f1605a = i10;
        this.f1606b = obj;
        this.f1607c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1605a) {
            case 0:
                C0492F c0492f = (C0492F) this.f1606b;
                c0492f.getClass();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                ((Context) this.f1607c).registerReceiver(c0492f.new c(), intentFilter);
                break;
            case 1:
                C2572G2 c2572g2 = (C2572G2) this.f1606b;
                C2672a3 c2672a3 = c2572g2.f8175h;
                C2751n4 c2751n4 = (C2751n4) this.f1607c;
                c2572g2.f8187t = c2751n4;
                C2572G2.d dVar = new C2572G2.d(c2572g2, c2751n4);
                c2751n4.mo4094Y(dVar);
                c2572g2.f8189v = dVar;
                try {
                    c2672a3.f8484h.m4303o(0, c2751n4);
                } catch (RemoteException e10) {
                    C0550x.m1060e("Exception in using media1 API", e10);
                }
                c2672a3.f8488l.f10591a.f10599a.setActive(true);
                c2572g2.f8186s = new C2745m4(c2751n4.mo4096a(), 0, c2751n4.m4524g(), c2751n4.m4523d(), c2751n4.m4523d(), 0, c2751n4.getPlaybackParameters(), c2751n4.getRepeatMode(), c2751n4.getShuffleModeEnabled(), c2751n4.mo4084O(), c2751n4.m4526n0(), 0, c2751n4.mo4110h(18) ? c2751n4.mo4093X() : C25746y.f89063L, c2751n4.mo4110h(22) ? c2751n4.getVolume() : 1.0f, 1.0f, c2751n4.mo4110h(21) ? c2751n4.getAudioAttributes() : C25727f.f88664i, 0, c2751n4.mo4110h(28) ? c2751n4.mo4072C() : C0231c.f850d, c2751n4.mo4086Q(), c2751n4.mo4110h(23) ? c2751n4.mo4079J() : 0, c2751n4.m4528p0(), c2751n4.getPlayWhenReady(), 1, c2751n4.getPlaybackSuppressionReason(), c2751n4.getPlaybackState(), c2751n4.isPlaying(), c2751n4.isLoading(), c2751n4.m4527o0(), c2751n4.mo4117k0(), c2751n4.mo4090U(), c2751n4.mo4083N(), c2751n4.mo4110h(30) ? c2751n4.mo4070A() : C25716Q.f88600b, c2751n4.mo4077H());
                c2572g2.m4222l(c2751n4.mo4081L());
                break;
            default:
                AbstractC22122Oe abstractC22122Oe = (AbstractC22122Oe) this.f1607c;
                Integer numValueOf = Integer.valueOf(abstractC22122Oe.f72478b0.getLineCount());
                ListenNowEpoxyController.C13076Q c13076q = (ListenNowEpoxyController.C13076Q) this.f1606b;
                c13076q.f46164a = numValueOf;
                if (c13076q.f46165b != null) {
                    c13076q.m16815a(abstractC22122Oe);
                }
                break;
        }
    }
}
