package X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N implements W.InterfaceC2648j0, O.O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O.O0 f25206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X.U f25207b;

    public N(O.O0 r1, X.U r2) {
            r0 = this;
            r0.<init>()
            r0.f25207b = r2
            r0.f25206a = r1
            return
    }

    @Override // W.InterfaceC2648j0
    public final int a() {
            r0 = this;
            X.U r0 = r0.f25207b
            X.B r0 = r0.n()
            java.util.List r0 = r0.i()
            java.lang.Object r0 = p042bi.v.l0(r0)
            X.m r0 = (X.InterfaceC2686m) r0
            int r0 = r0.getIndex()
            return r0
    }

    @Override // W.InterfaceC2648j0
    public final int b(int r11) {
            r10 = this;
            X.U r10 = r10.f25207b
            int r0 = r10.l()
            int r11 = r11 - r0
            int r0 = r10.q()
            int r0 = r0 * r11
            float r11 = (float) r0
            float r0 = r10.m()
            int r1 = r10.q()
            float r1 = (float) r1
            float r0 = r0 * r1
            float r11 = r11 - r0
            r0 = 0
            float r0 = (float) r0
            float r11 = r11 + r0
            int r11 = p347qi.a.b(r11)
            long r0 = J2.a.c(r10)
            long r2 = (long) r11
            long r4 = r0 + r2
            long r6 = r10.f25239h
            long r8 = r10.f25238g
            long r0 = p425ui.j.j(r4, r6, r8)
            long r10 = J2.a.c(r10)
            long r0 = r0 - r10
            int r10 = (int) r0
            return r10
    }

    @Override // O.O0
    public final float c(float r1) {
            r0 = this;
            O.O0 r0 = r0.f25206a
            float r0 = r0.c(r1)
            return r0
    }

    @Override // W.InterfaceC2648j0
    public final void d(int r3) {
            r2 = this;
            r0 = 0
            float r0 = (float) r0
            X.U r2 = r2.f25207b
            int r1 = r2.q()
            float r1 = (float) r1
            float r0 = r0 / r1
            r1 = 1
            r2.v(r0, r3, r1)
            return
    }

    @Override // W.InterfaceC2648j0
    public final int getItemCount() {
            r0 = this;
            X.U r0 = r0.f25207b
            int r0 = r0.o()
            return r0
    }

    @Override // W.InterfaceC2648j0
    public final int t() {
            r0 = this;
            X.U r0 = r0.f25207b
            int r0 = r0.f25237f
            return r0
    }

    @Override // W.InterfaceC2648j0
    public final int u() {
            r0 = this;
            X.U r0 = r0.f25207b
            int r0 = r0.f25236e
            return r0
    }
}
