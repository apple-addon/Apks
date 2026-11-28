package U;

/* JADX INFO: renamed from: U.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2414n implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f21673c;

    public /* synthetic */ C2414n(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f21671a = r2
            r0.f21673c = r3
            r0.f21672b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            int r0 = r4.f21671a
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            switch(r0) {
                case 0: goto L1e;
                default: goto L9;
            }
        L9:
            r6.intValue()
            int r6 = r4.f21672b
            r6 = r6 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r6)
            java.lang.Object r4 = r4.f21673c
            java.lang.String r4 = (java.lang.String) r4
            Vb.X.c(r4, r5, r6)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L1e:
            int r6 = r6.intValue()
            r0 = r6 & 3
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L2b
            r0 = r3
            goto L2c
        L2b:
            r0 = r2
        L2c:
            r6 = r6 & r3
            boolean r6 = r5.s(r6, r0)
            if (r6 == 0) goto L58
            java.lang.Object r6 = r4.f21673c
            U.p r6 = (U.C2416p) r6
            U.k r0 = r6.f21678b
            W.y0<U.h> r0 = r0.f21669a
            int r4 = r4.f21672b
            W.g r0 = r0.b(r4)
            int r1 = r0.f24503a
            int r4 = r4 - r1
            W.r$a r0 = r0.f24505c
            U.h r0 = (U.C2408h) r0
            H0.h r0 = r0.f21665c
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            U.e r6 = r6.f21679c
            r0.invoke(r6, r4, r5, r1)
            goto L5b
        L58:
            r5.I()
        L5b:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
