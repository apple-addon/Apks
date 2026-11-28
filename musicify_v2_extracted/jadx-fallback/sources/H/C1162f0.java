package H;

/* JADX INFO: renamed from: H.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1162f0 extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5791b;

    public /* synthetic */ C1162f0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5790a = r2
            r0.f5791b = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f5790a
            switch(r0) {
                case 0: goto L40;
                default: goto L5;
            }
        L5:
            e.b r4 = (p089e.C4946b) r4
            java.lang.String r0 = "backEvent"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Object r3 = r3.f5791b
            e.y r3 = (p089e.y) r3
            bi.l<e.t> r0 = r3.f57047b
            int r1 = r0.d()
            java.util.ListIterator r0 = r0.listIterator(r1)
        L1a:
            boolean r1 = r0.hasPrevious()
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r0.previous()
            r2 = r1
            e.t r2 = (p089e.t) r2
            boolean r2 = r2.f57039a
            if (r2 == 0) goto L1a
            goto L2d
        L2c:
            r1 = 0
        L2d:
            e.t r1 = (p089e.t) r1
            e.t r0 = r3.f57048c
            if (r0 == 0) goto L36
            r3.c()
        L36:
            r3.f57048c = r1
            if (r1 == 0) goto L3d
            r1.d(r4)
        L3d:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L40:
            V0.M r4 = (V0.M) r4
            java.lang.Object r3 = r3.f5791b
            I.C0$d r3 = (I.C0.d) r3
            z0.C0 r3 = r3.f6585h
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r4.r(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
