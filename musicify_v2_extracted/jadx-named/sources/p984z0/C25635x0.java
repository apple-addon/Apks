package p984z0;

import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25635x0<N> implements InterfaceC25571c<N> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25571c<N> f88124a;

    /* JADX INFO: renamed from: b */
    public final int f88125b;

    /* JADX INFO: renamed from: c */
    public int f88126c;

    public C25635x0(InterfaceC25571c<N> interfaceC25571c, int i10) {
        this.f88124a = interfaceC25571c;
        this.f88125b = i10;
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: a */
    public final void mo31759a(Object obj, InterfaceC21237p interfaceC21237p) {
        this.f88124a.mo31759a(obj, interfaceC21237p);
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: b */
    public final N mo28048b() {
        return this.f88124a.mo28048b();
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: c */
    public final void mo10096c(int i10, int i11, int i12) {
        int i13 = this.f88126c == 0 ? this.f88125b : 0;
        this.f88124a.mo10096c(i10 + i13, i11 + i13, i12);
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: d */
    public final void mo10097d(int i10, int i11) {
        this.f88124a.mo10097d(i10 + (this.f88126c == 0 ? this.f88125b : 0), i11);
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: e */
    public final void mo10098e(int i10, N n10) {
        this.f88124a.mo10098e(i10 + (this.f88126c == 0 ? this.f88125b : 0), n10);
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: i */
    public final void mo10099i(int i10, N n10) {
        this.f88124a.mo10099i(i10 + (this.f88126c == 0 ? this.f88125b : 0), n10);
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: j */
    public final void mo28049j(N n10) {
        this.f88126c++;
        this.f88124a.mo28049j(n10);
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: k */
    public final void mo27648k() {
        this.f88124a.mo27648k();
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: l */
    public final void mo28050l() {
        if (!(this.f88126c > 0)) {
            C25628v.m31960a("OffsetApplier up called with no corresponding down");
        }
        this.f88126c--;
        this.f88124a.mo28050l();
    }
}
