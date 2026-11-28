package p506z0;

/* JADX INFO: renamed from: z0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6974h implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86032a;

    public /* synthetic */ C6974h(int r1) {
            r0 = this;
            r0.f86032a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r2 = r2.f86032a
            switch(r2) {
                case 0: goto L27;
                default: goto L5;
            }
        L5:
            L0.w r3 = (L0.w) r3
            z1.B r4 = (p507z1.B) r4
            boolean r2 = r4.f86236a
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            L0.u r0 = p507z1.H.f86247a
            z1.m r0 = new z1.m
            int r4 = r4.f86237b
            r0.<init>(r4)
            L0.u r4 = p507z1.K.f86277b
            java.lang.Object r3 = p507z1.H.a(r0, r4, r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.util.ArrayList r2 = p042bi.o.p(r2)
            return r2
        L27:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r2 = r4.intValue()
            r4 = r2 & 3
            r0 = 2
            r1 = 1
            if (r4 == r0) goto L37
            r4 = r1
            goto L38
        L37:
            r4 = 0
        L38:
            r2 = r2 & r1
            boolean r2 = r3.s(r2, r4)
            if (r2 == 0) goto L40
            goto L43
        L40:
            r3.I()
        L43:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
