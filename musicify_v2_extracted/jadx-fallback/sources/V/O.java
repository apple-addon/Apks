package V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O implements W.InterfaceC2648j0, O.O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O.O0 f23048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V.Z f23049b;

    public O(O.O0 r1, V.Z r2) {
            r0 = this;
            r0.<init>()
            r0.f23049b = r2
            r0.f23048a = r1
            return
    }

    @Override // W.InterfaceC2648j0
    public final int a() {
            r0 = this;
            V.Z r0 = r0.f23049b
            V.E r0 = r0.i()
            java.util.List r0 = r0.h()
            java.lang.Object r0 = p042bi.v.m0(r0)
            V.n r0 = (V.InterfaceC2523n) r0
            if (r0 == 0) goto L17
            int r0 = r0.getIndex()
            return r0
        L17:
            r0 = 0
            return r0
    }

    @Override // W.InterfaceC2648j0
    public final int b(int r8) {
            r7 = this;
            V.Z r0 = r7.f23049b
            V.E r1 = r0.i()
            java.util.List r2 = r1.h()
            boolean r2 = r2.isEmpty()
            r3 = 0
            if (r2 == 0) goto L12
            goto L70
        L12:
            int r2 = r0.g()
            int r7 = r7.a()
            if (r8 > r7) goto L71
            if (r2 > r8) goto L71
            java.util.List r7 = r1.h()
            r0 = r7
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r2 = r3
        L2a:
            r4 = 0
            if (r2 >= r0) goto L3e
            java.lang.Object r5 = r7.get(r2)
            r6 = r5
            V.n r6 = (V.InterfaceC2523n) r6
            int r6 = r6.getIndex()
            if (r6 != r8) goto L3b
            goto L3f
        L3b:
            int r2 = r2 + 1
            goto L2a
        L3e:
            r5 = r4
        L3f:
            V.n r5 = (V.InterfaceC2523n) r5
            O.D0 r7 = r1.a()
            O.D0 r8 = O.D0.Vertical
            if (r7 != r8) goto L5b
            if (r5 == 0) goto L69
            long r7 = r5.d()
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r0
            int r7 = (int) r7
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
            goto L69
        L5b:
            if (r5 == 0) goto L69
            long r7 = r5.d()
            r0 = 32
            long r7 = r7 >> r0
            int r7 = (int) r7
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
        L69:
            if (r4 == 0) goto L70
            int r7 = r4.intValue()
            return r7
        L70:
            return r3
        L71:
            z0.C0 r7 = r0.f23084e
            java.lang.Object r7 = r7.getValue()
            V.H r7 = (V.H) r7
            int r7 = r7.f22999j
            int r1 = com.apple.android.music.library3.X0.i(r1)
            int r2 = r0.g()
            r4 = 1
            if (r8 >= r2) goto L87
            r3 = r4
        L87:
            int r2 = r0.g()
            int r8 = r8 - r2
            int r2 = r7 + (-1)
            if (r3 == 0) goto L91
            r4 = -1
        L91:
            int r2 = r2 * r4
            int r2 = r2 + r8
            int r2 = r2 / r7
            int r2 = r2 * r1
            int r7 = r0.h()
            int r2 = r2 - r7
            return r2
    }

    @Override // O.O0
    public final float c(float r1) {
            r0 = this;
            O.O0 r0 = r0.f23048a
            float r0 = r0.c(r1)
            return r0
    }

    @Override // W.InterfaceC2648j0
    public final void d(int r3) {
            r2 = this;
            V.Z r2 = r2.f23049b
            r0 = 1
            r1 = 0
            r2.j(r3, r1, r0)
            return
    }

    @Override // W.InterfaceC2648j0
    public final int getItemCount() {
            r0 = this;
            V.Z r0 = r0.f23049b
            V.E r0 = r0.i()
            int r0 = r0.k()
            return r0
    }

    @Override // W.InterfaceC2648j0
    public final int t() {
            r0 = this;
            V.Z r0 = r0.f23049b
            int r0 = r0.h()
            return r0
    }

    @Override // W.InterfaceC2648j0
    public final int u() {
            r0 = this;
            V.Z r0 = r0.f23049b
            int r0 = r0.g()
            return r0
    }
}
