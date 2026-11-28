package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2322a;

    public /* synthetic */ f0(int r1) {
            r0 = this;
            r0.f2322a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            int r4 = r4.f2322a
            switch(r4) {
                case 0: goto L3e;
                default: goto L5;
            }
        L5:
            L0.w r5 = (L0.w) r5
            O1.p r6 = (O1.p) r6
            long r0 = O1.p.f14409c
            if (r6 != 0) goto Lf
            r4 = 0
            goto L15
        Lf:
            long r2 = r6.f14410a
            boolean r4 = O1.p.a(r2, r0)
        L15:
            if (r4 == 0) goto L1a
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            goto L3d
        L1a:
            long r0 = r6.f14410a
            float r4 = O1.p.c(r0)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            long r0 = r6.f14410a
            long r0 = O1.p.b(r0)
            O1.r r6 = new O1.r
            r6.<init>(r0)
            z1.I r0 = p507z1.H.f86269y
            java.lang.Object r5 = p507z1.H.a(r6, r0, r5)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}
            java.util.ArrayList r4 = p042bi.o.p(r4)
        L3d:
            return r4
        L3e:
            U0.d r5 = (U0.d) r5
            U0.d r6 = (U0.d) r6
            java.lang.String r4 = "draggingItem"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "item"
            kotlin.jvm.internal.l.g(r6, r4)
            long r0 = r6.d()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r4 = (int) r0
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r6 = r5.f21746b
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 < 0) goto L69
            float r5 = r5.f21748d
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto L69
            r4 = 1
            goto L6a
        L69:
            r4 = 0
        L6a:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
    }
}
