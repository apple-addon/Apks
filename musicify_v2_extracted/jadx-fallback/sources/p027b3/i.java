package p027b3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35011c;

    public /* synthetic */ i(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f35009a = r2
            r0.f35010b = r1
            r0.f35011c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r12, java.lang.Object r13) {
            r11 = this;
            int r0 = r11.f35009a
            switch(r0) {
                case 0: goto L7a;
                default: goto L5;
            }
        L5:
            z0.n r12 = (p506z0.InterfaceC6988n) r12
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            r0 = r13 & 3
            r1 = 2
            r2 = 1
            if (r0 == r1) goto L15
            r0 = r2
            goto L16
        L15:
            r0 = 0
        L16:
            r13 = r13 & r2
            boolean r13 = r12.s(r13, r0)
            if (r13 == 0) goto L74
            z0.T r13 = p331q0.C5790w.f69320a
            z0.T r0 = p331q0.C5792x.f69329a
            java.lang.Object r0 = r12.y(r0)
            V0.y r0 = (V0.C2558y) r0
            long r0 = r0.f23313a
            z0.E1 r3 = p331q0.C5777p.f69253a
            java.lang.Object r3 = r12.y(r3)
            q0.o r3 = (p331q0.C5775o) r3
            boolean r3 = r3.d()
            r4 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            if (r3 == 0) goto L43
            float r0 = F3.m.D(r0)
            double r0 = (double) r0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L4f
            goto L4c
        L43:
            float r0 = F3.m.D(r0)
            double r0 = (double) r0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 >= 0) goto L4f
        L4c:
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L52
        L4f:
            r0 = 1063172178(0x3f5eb852, float:0.87)
        L52:
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            z0.P0 r13 = r13.b(r0)
            q0.O0 r0 = new q0.O0
            java.lang.Object r1 = r11.f35011c
            H0.h r1 = (H0.h) r1
            java.lang.Object r11 = r11.f35010b
            H0.h r11 = (H0.h) r11
            r0.<init>(r11, r1)
            r11 = 1236486620(0x49b349dc, float:1468731.5)
            H0.h r11 = H0.i.c(r11, r2, r0, r12)
            r0 = 56
            p506z0.F.a(r13, r11, r12, r0)
            goto L77
        L74:
            r12.I()
        L77:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L7a:
            r4 = r12
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r12 = r13.intValue()
            r12 = r12 & 3
            r13 = 2
            if (r12 != r13) goto L94
            boolean r12 = r4.j()
            if (r12 != 0) goto L8f
            goto L94
        L8f:
            r4.I()
            goto Lfe
        L94:
            java.lang.Object r12 = r11.f35010b
            java.util.ArrayList r12 = (java.util.ArrayList) r12
            java.util.Iterator r12 = r12.iterator()
            r13 = 0
        L9d:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto Lfe
            java.lang.Object r0 = r12.next()
            int r6 = r13 + 1
            r1 = 0
            if (r13 < 0) goto Lfa
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r2 = r0.component1()
            java.lang.Long r2 = (java.lang.Long) r2
            java.lang.Object r0 = r0.component2()
            oi.q r0 = (p308oi.q) r0
            r7 = -9223372036854775808
            if (r2 != 0) goto Lbf
            goto Lc7
        Lbf:
            long r9 = r2.longValue()
            int r3 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r3 == 0) goto Lc8
        Lc7:
            r1 = r2
        Lc8:
            if (r1 == 0) goto Lcf
            long r1 = r1.longValue()
            goto Ld3
        Lcf:
            r1 = -4611686018427387904(0xc000000000000000, double:-2.0)
            long r9 = (long) r13
            long r1 = r1 - r9
        Ld3:
            int r13 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r13 == 0) goto Lf2
            b3.j r13 = new b3.j
            r3 = 0
            r13.<init>(r0, r3)
            r0 = 1419565165(0x549cd86d, float:5.3891674E12)
            r3 = 1
            H0.h r3 = H0.i.c(r0, r3, r13, r4)
            java.lang.Object r13 = r11.f35011c
            g3.a r13 = (p135g3.C4987a) r13
            r5 = 384(0x180, float:5.38E-43)
            r0 = r1
            r2 = r13
            p027b3.t.b(r0, r2, r3, r4, r5)
            r13 = r6
            goto L9d
        Lf2:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "Implicit list item ids exhausted."
            r11.<init>(r12)
            throw r11
        Lfa:
            p042bi.o.z()
            throw r1
        Lfe:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
