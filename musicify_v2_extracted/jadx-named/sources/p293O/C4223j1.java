package p293O;

import p212K.InterfaceC2987X0;

/* JADX INFO: renamed from: O.j1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4223j1 implements InterfaceC4145B0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4232m1 f14247a;

    public C4223j1(C4232m1 c4232m1) {
        this.f14247a = c4232m1;
    }

    @Override // p293O.InterfaceC4145B0
    /* JADX INFO: renamed from: a */
    public final long mo6306a(long j10) {
        C4232m1 c4232m1 = this.f14247a;
        return c4232m1.m6388c(c4232m1.f14278k, j10, 1);
    }

    @Override // p293O.InterfaceC4145B0
    /* JADX INFO: renamed from: b */
    public final long mo6307b(int i10, long j10) {
        C4232m1 c4232m1 = this.f14247a;
        c4232m1.f14277j = i10;
        InterfaceC2987X0 interfaceC2987X0 = c4232m1.f14269b;
        return (interfaceC2987X0 == null || !(c4232m1.f14268a.mo4866d() || c4232m1.f14268a.mo4865c())) ? c4232m1.m6388c(c4232m1.f14278k, j10, i10) : interfaceC2987X0.mo4811h(j10, c4232m1.f14277j, c4232m1.f14280m);
    }
}
