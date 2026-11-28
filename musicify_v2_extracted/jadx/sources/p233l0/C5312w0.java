package p233l0;

import C4.f;
import O0.i;
import R.d;
import p024b0.U0;
import p291o1.AbstractC5558d0;
import p291o1.C5567i;
import p291o1.InterfaceC5565h;
import p291o1.InterfaceC5584t;
import p311p0.p0;
import p312p1.C5675o0;
import p312p1.InterfaceC5645a1;
import p312p1.Q0;
import p506z0.C0;

/* JADX INFO: renamed from: l0.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5312w0 extends i.c implements Q0, InterfaceC5565h, InterfaceC5584t {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public A0 f63385L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public U0 f63386M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p0 f63387Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final C0 f63388T = f.h(null);

    public C5312w0(A0 a10, U0 u9, p0 p0Var) {
        this.f63385L = a10;
        this.f63386M = u9;
        this.f63387Q = p0Var;
    }

    @Override // O0.i.c
    public final void j2() {
        A0 a10 = this.f63385L;
        if (a10.f62992a != null) {
            d.c("Expected textInputModifierNode to be null");
        }
        a10.f62992a = this;
    }

    @Override // O0.i.c
    public final void k2() {
        this.f63385L.j(this);
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(AbstractC5558d0 abstractC5558d0) {
        this.f63388T.setValue(abstractC5558d0);
    }

    public final InterfaceC5645a1 r2() {
        return (InterfaceC5645a1) C5567i.a(this, C5675o0.f67973p);
    }
}
