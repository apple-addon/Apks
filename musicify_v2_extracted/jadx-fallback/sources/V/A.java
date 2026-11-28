package V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A extends I.Q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V.InterfaceC2524o f22966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W.X f22967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W.X f22969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ V.Z f22970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f22971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f22972h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f22973j;

    public A(V.InterfaceC2524o r1, W.X r2, int r3, V.Z r4, int r5, int r6, long r7) {
            r0 = this;
            r0.f22969e = r2
            r0.f22970f = r4
            r0.f22971g = r5
            r0.f22972h = r6
            r0.f22973j = r7
            r4 = 2
            r0.<init>(r4)
            r0.f22966b = r1
            r0.f22967c = r2
            r0.f22968d = r3
            return
    }

    public final V.I C(int r18, int r19, int r20, int r21, long r22) {
            r17 = this;
            r0 = r17
            r1 = r18
            V.o r2 = r0.f22966b
            java.lang.Object r3 = r2.f(r1)
            java.lang.Object r11 = r2.d(r1)
            W.X r2 = r0.f22967c
            r13 = r22
            java.util.List r8 = r0.u(r2, r1, r13)
            boolean r2 = O1.a.f(r13)
            if (r2 == 0) goto L21
            int r2 = O1.a.j(r13)
            goto L30
        L21:
            boolean r2 = O1.a.e(r13)
            if (r2 != 0) goto L2c
            java.lang.String r2 = "does not have fixed height"
            R.d.a(r2)
        L2c:
            int r2 = O1.a.i(r13)
        L30:
            W.X r4 = r0.f22969e
            m1.N0 r4 = r4.f24445b
            O1.n r5 = r4.getLayoutDirection()
            V.Z r4 = r0.f22970f
            W.A<V.I> r12 = r4.f23091m
            V.I r4 = new V.I
            int r6 = r0.f22971g
            int r7 = r0.f22972h
            long r9 = r0.f22973j
            r0 = r3
            r3 = r2
            r2 = r0
            r15 = r19
            r16 = r20
            r0 = r4
            r4 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r13, r15, r16)
            return r0
    }

    @Override // I.Q0
    public final W.Y s(int r8, int r9, long r10, int r12) {
            r7 = this;
            int r4 = r7.f22968d
            r0 = r7
            r1 = r8
            r2 = r9
            r5 = r10
            r3 = r12
            V.I r7 = r0.C(r1, r2, r3, r4, r5)
            return r7
    }
}
