package p138G8;

import android.os.RemoteException;
import com.apple.android.music.utils.C15597y;
import java.util.concurrent.Semaphore;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p136G6.InterfaceC1564c;
import p174I3.C2243s0;
import p196J4.C2694e1;
import p196J4.C2745m4;
import p196J4.InterfaceC2770r;
import p661h.InterfaceC18833b;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: G8.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1599t implements InterfaceC0873e, C0549w.a, InterfaceC1564c, C2694e1.c, InterfaceC18833b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5159a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5160b;

    public /* synthetic */ C1599t(Object obj, int i10) {
        this.f5159a = i10;
        this.f5160b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Throwable it = (Throwable) obj;
        switch (this.f5159a) {
            case 0:
                C19981l.m26525g(it, "it");
                ((C1603x) this.f5160b).m2688k("removeDownloadablePlaylist query operation resulted in ERROR " + it.getMessage() + " ");
                break;
            case 1:
                C19981l.m26525g(it, "it");
                ((Semaphore) this.f5160b).release();
                break;
            default:
                ((C15597y) this.f5160b).m19490d(C15597y.c.STATUS_UNKNOWN);
                break;
        }
    }

    @Override // p661h.InterfaceC18833b
    /* JADX INFO: renamed from: c */
    public void mo1509c(Object obj) {
        ((InterfaceC21233l) ((InterfaceC25623t0) this.f5160b).getValue()).invoke(obj);
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4430e3(((C2694e1) this.f5160b).f8594c, i10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        InterfaceC25705F.c cVar = (InterfaceC25705F.c) obj;
        switch (this.f5159a) {
            case 2:
                cVar.onPlaybackStateChanged(((C2243s0) this.f5160b).f7216e);
                break;
            default:
                cVar.onPlaybackStateChanged(((C2745m4) this.f5160b).f8892A);
                break;
        }
    }
}
