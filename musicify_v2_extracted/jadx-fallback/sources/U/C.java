package U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f21585b;

    public /* synthetic */ C(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f21584a = r2
            r0.f21585b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
            r3 = this;
            int r0 = r3.f21584a
            switch(r0) {
                case 0: goto L50;
                default: goto L5;
            }
        L5:
            m1.d0 r4 = (p252m1.InterfaceC5440d0) r4
            m1.Z r5 = (p252m1.Z) r5
            O1.a r6 = (O1.a) r6
            long r0 = r6.f14391a
            m1.y0 r5 = r5.z(r0)
            r6 = 2143289344(0x7fc00000, float:NaN)
            boolean r0 = O1.f.e(r6, r6)
            if (r0 == 0) goto L2d
            java.lang.Object r3 = r3.f21585b
            w0.M4 r3 = (p446w0.M4) r3
            O.D0 r3 = r3.f78395m
            O.D0 r6 = O.D0.Vertical
            if (r3 != r6) goto L28
            int r3 = r5.f65019a
            int r3 = r3 / 2
            goto L31
        L28:
            int r3 = r5.f65020b
            int r3 = r3 / 2
            goto L31
        L2d:
            int r3 = r4.x0(r6)
        L31:
            int r6 = r5.f65019a
            int r0 = r5.f65020b
            m1.Q0 r1 = p446w0.D4.f78061f
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r1, r3)
            java.util.Map r3 = p042bi.G.o(r2)
            U5.G r1 = new U5.G
            r2 = 12
            r1.<init>(r5, r2)
            m1.b0 r3 = r4.G0(r6, r0, r3, r1)
            return r3
        L50:
            U.d r4 = (U.InterfaceC2404d) r4
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r0 = r6 & 6
            if (r0 != 0) goto L68
            boolean r0 = r5.O(r4)
            if (r0 == 0) goto L66
            r0 = 4
            goto L67
        L66:
            r0 = 2
        L67:
            r6 = r6 | r0
        L68:
            r0 = r6 & 19
            r1 = 18
            r2 = 0
            if (r0 == r1) goto L71
            r0 = 1
            goto L72
        L71:
            r0 = r2
        L72:
            r1 = r6 & 1
            boolean r0 = r5.s(r1, r0)
            if (r0 == 0) goto L8e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r6 = r6 & 14
            r6 = r6 | 48
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r3 = r3.f21585b
            H0.h r3 = (H0.h) r3
            r3.invoke(r4, r0, r5, r6)
            goto L91
        L8e:
            r5.I()
        L91:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
