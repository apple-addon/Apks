package L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11355a;

    public /* synthetic */ t(int r1) {
            r0 = this;
            r0.f11355a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r3 = r3.f11355a
            switch(r3) {
                case 0: goto L7b;
                case 1: goto L5e;
                case 2: goto L51;
                case 3: goto L32;
                default: goto L5;
            }
        L5:
            L0.w r4 = (L0.w) r4
            V0.e0 r5 = (V0.e0) r5
            long r0 = r5.f23246a
            V0.y r3 = new V0.y
            r3.<init>(r0)
            z1.I r0 = p507z1.H.f86263r
            java.lang.Object r3 = p507z1.H.a(r3, r0, r4)
            U0.c r0 = new U0.c
            long r1 = r5.f23247b
            r0.<init>(r1)
            z1.I r1 = p507z1.H.f86270z
            java.lang.Object r4 = p507z1.H.a(r0, r1, r4)
            float r5 = r5.f23248c
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r5}
            java.util.ArrayList r3 = p042bi.o.p(r3)
            return r3
        L32:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r3 = r5.intValue()
            r5 = r3 & 3
            r0 = 2
            r1 = 1
            if (r5 == r0) goto L42
            r5 = r1
            goto L43
        L42:
            r5 = 0
        L43:
            r3 = r3 & r1
            boolean r3 = r4.s(r3, r5)
            if (r3 == 0) goto L4b
            goto L4e
        L4b:
            r4.I()
        L4e:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L51:
            b3.c r4 = (p027b3.c) r4
            java.lang.Long r5 = (java.lang.Long) r5
            long r0 = r5.longValue()
            r4.f35004f = r0
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L5e:
            L0.w r4 = (L0.w) r4
            V.Z r5 = (V.Z) r5
            int r3 = r5.g()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r5.h()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Integer[] r3 = new java.lang.Integer[]{r3, r4}
            java.util.List r3 = p042bi.o.t(r3)
            return r3
        L7b:
            L0.w r4 = (L0.w) r4
            return r5
    }
}
