package S;

/* JADX INFO: renamed from: S.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2090s0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p252m1.y0 f18850b;

    public /* synthetic */ C2090s0(int r1, p252m1.y0 r2) {
            r0 = this;
            r0.f18849a = r1
            r0.f18850b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            int r0 = r8.f18849a
            m1.y0$a r9 = (m1.y0.a) r9
            switch(r0) {
                case 0: goto L10;
                default: goto L7;
            }
        L7:
            m1.y0 r8 = r8.f18850b
            r0 = 0
            m1.y0.a.i(r9, r8, r0, r0)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L10:
            O1.n r0 = r9.f()
            O1.n r1 = O1.n.Ltr
            m1.y0 r8 = r8.f18850b
            r2 = 0
            r4 = 0
            r5 = 0
            if (r0 == r1) goto L47
            int r0 = r9.g()
            if (r0 != 0) goto L25
            goto L47
        L25:
            int r0 = r9.g()
            int r1 = r8.f65019a
            int r0 = r0 - r1
            int r1 = (int) r2
            int r0 = r0 - r1
            long r2 = (long) r0
            r0 = 32
            long r2 = r2 << r0
            long r0 = (long) r1
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r6
            long r0 = r0 | r2
            m1.y0.a.b(r9, r8)
            long r2 = r8.f65023e
            long r0 = O1.j.d(r0, r2)
            r8.X(r0, r4, r5)
            goto L53
        L47:
            m1.y0.a.b(r9, r8)
            long r0 = r8.f65023e
            long r0 = O1.j.d(r2, r0)
            r8.X(r0, r4, r5)
        L53:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
