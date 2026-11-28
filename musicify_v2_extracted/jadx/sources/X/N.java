package X;

import O.O0;
import W.InterfaceC2648j0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N implements InterfaceC2648j0, O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0 f25206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U f25207b;

    public N(O0 o10, U u9) {
        this.f25207b = u9;
        this.f25206a = o10;
    }

    @Override // W.InterfaceC2648j0
    public final int a() {
        return ((InterfaceC2686m) p042bi.v.l0(this.f25207b.n().i())).getIndex();
    }

    @Override // W.InterfaceC2648j0
    public final int b(int i10) {
        U u9 = this.f25207b;
        return (int) (p425ui.j.j(J2.a.c(u9) + ((long) p347qi.a.b(((u9.q() * (i10 - u9.l())) - (u9.m() * u9.q())) + 0)), u9.f25239h, u9.f25238g) - J2.a.c(u9));
    }

    @Override // O.O0
    public final float c(float f10) {
        return this.f25206a.c(f10);
    }

    @Override // W.InterfaceC2648j0
    public final void d(int i10) {
        U u9 = this.f25207b;
        u9.v(0 / u9.q(), i10, true);
    }

    @Override // W.InterfaceC2648j0
    public final int getItemCount() {
        return this.f25207b.o();
    }

    @Override // W.InterfaceC2648j0
    public final int t() {
        return this.f25207b.f25237f;
    }

    @Override // W.InterfaceC2648j0
    public final int u() {
        return this.f25207b.f25236e;
    }
}
