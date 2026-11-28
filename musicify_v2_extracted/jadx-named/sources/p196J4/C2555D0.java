package p196J4;

import android.os.RemoteException;

/* JADX INFO: renamed from: J4.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2555D0 implements C2694e1.c, BinderC2721i4.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8119a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f8120b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8121c;

    public /* synthetic */ C2555D0(int i10, int i11, Object obj) {
        this.f8121c = obj;
        this.f8119a = i10;
        this.f8120b = i11;
    }

    @Override // p196J4.BinderC2721i4.b
    /* JADX INFO: renamed from: a */
    public void mo4206a(C2751n4 c2751n4, C2767q2.e eVar) {
        BinderC2721i4 binderC2721i4 = (BinderC2721i4) this.f8121c;
        c2751n4.mo4134v(binderC2721i4.m4405M3(eVar, c2751n4, this.f8119a), binderC2721i4.m4405M3(eVar, c2751n4, this.f8120b));
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4397H1(((C2694e1) this.f8121c).f8594c, i10, this.f8119a, this.f8120b);
    }
}
