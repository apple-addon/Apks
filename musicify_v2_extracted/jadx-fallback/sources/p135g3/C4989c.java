package p135g3;

/* JADX INFO: renamed from: g3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4989c implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58557a;

    public /* synthetic */ C4989c(int r1) {
            r0 = this;
            r0.f58557a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r2 = r2.f58557a
            switch(r2) {
                case 0: goto L2f;
                case 1: goto L10;
                default: goto L5;
            }
        L5:
            L0.w r3 = (L0.w) r3
            K1.a r4 = (K1.a) r4
            float r2 = r4.f9856a
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            return r2
        L10:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r2 = r4.intValue()
            r4 = r2 & 3
            r0 = 2
            r1 = 1
            if (r4 == r0) goto L20
            r4 = r1
            goto L21
        L20:
            r4 = 0
        L21:
            r2 = r2 & r1
            boolean r2 = r3.s(r2, r4)
            if (r2 == 0) goto L29
            goto L2c
        L29:
            r3.I()
        L2c:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L2f:
            g3.n r3 = (p135g3.n) r3
            g3.a r4 = (p135g3.C4987a) r4
            r3.f58573e = r4
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
