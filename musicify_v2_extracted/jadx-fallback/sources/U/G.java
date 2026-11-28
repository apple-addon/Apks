package U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G implements W.InterfaceC2648j0, O.O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O.O0 f21592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U.L f21593b;

    public G(O.O0 r1, U.L r2) {
            r0 = this;
            r0.<init>()
            r0.f21593b = r2
            r0.f21592a = r1
            return
    }

    @Override // W.InterfaceC2648j0
    public final int a() {
            r0 = this;
            U.L r0 = r0.f21593b
            U.w r0 = r0.j()
            java.util.List r0 = r0.h()
            java.lang.Object r0 = p042bi.v.m0(r0)
            U.l r0 = (U.InterfaceC2412l) r0
            if (r0 == 0) goto L17
            int r0 = r0.getIndex()
            return r0
        L17:
            r0 = 0
            return r0
    }

    @Override // W.InterfaceC2648j0
    public final int b(int r6) {
            r5 = this;
            U.L r0 = r5.f21593b
            U.w r1 = r0.j()
            java.util.List r2 = r1.h()
            boolean r2 = r2.isEmpty()
            r3 = 0
            if (r2 == 0) goto L12
            goto L47
        L12:
            int r2 = r0.h()
            int r5 = r5.a()
            if (r6 > r5) goto L48
            if (r2 > r6) goto L48
            java.util.List r5 = r1.h()
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = r3
        L2a:
            if (r1 >= r0) goto L3d
            java.lang.Object r2 = r5.get(r1)
            r4 = r2
            U.l r4 = (U.InterfaceC2412l) r4
            int r4 = r4.getIndex()
            if (r4 != r6) goto L3a
            goto L3e
        L3a:
            int r1 = r1 + 1
            goto L2a
        L3d:
            r2 = 0
        L3e:
            U.l r2 = (U.InterfaceC2412l) r2
            if (r2 == 0) goto L47
            int r5 = r2.a()
            return r5
        L47:
            return r3
        L48:
            int r5 = Bh.b.l(r1)
            int r1 = r0.h()
            int r6 = r6 - r1
            int r6 = r6 * r5
            int r5 = r0.i()
            int r6 = r6 - r5
            return r6
    }

    @Override // O.O0
    public final float c(float r1) {
            r0 = this;
            O.O0 r0 = r0.f21592a
            float r0 = r0.c(r1)
            return r0
    }

    @Override // W.InterfaceC2648j0
    public final void d(int r3) {
            r2 = this;
            U.L r2 = r2.f21593b
            r0 = 1
            r1 = 0
            r2.l(r3, r1, r0)
            return
    }

    @Override // W.InterfaceC2648j0
    public final int getItemCount() {
            r0 = this;
            U.L r0 = r0.f21593b
            U.w r0 = r0.j()
            int r0 = r0.k()
            return r0
    }

    @Override // W.InterfaceC2648j0
    public final int t() {
            r0 = this;
            U.L r0 = r0.f21593b
            int r0 = r0.i()
            return r0
    }

    @Override // W.InterfaceC2648j0
    public final int u() {
            r0 = this;
            U.L r0 = r0.f21593b
            int r0 = r0.h()
            return r0
    }
}
