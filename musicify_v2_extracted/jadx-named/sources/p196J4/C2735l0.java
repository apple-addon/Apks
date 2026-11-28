package p196J4;

import android.os.RemoteException;
import com.apple.android.music.player.mediarouter.cast.MusicTokenProvider;
import p1000zh.InterfaceC25928n;
import p1000zh.InterfaceC25930p;
import p270Mh.C3747a;

/* JADX INFO: renamed from: J4.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2735l0 implements C2694e1.c, InterfaceC25930p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f8798a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8799b;

    public /* synthetic */ C2735l0(Object obj, boolean z10) {
        this.f8799b = obj;
        this.f8798a = z10;
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4423a0(((C2694e1) this.f8799b).f8594c, i10, this.f8798a);
    }

    @Override // p1000zh.InterfaceC25930p
    public void subscribe(InterfaceC25928n interfaceC25928n) throws Throwable {
        ((MusicTokenProvider) this.f8799b).lambda$fetchCastBag$2(this.f8798a, (C3747a.a) interfaceC25928n);
    }
}
