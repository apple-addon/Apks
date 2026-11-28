package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1081b;

    public /* synthetic */ b0(Ba.j0 r1, int r2) {
            r0 = this;
            r2 = 0
            r0.f1080a = r2
            r0.<init>()
            r0.f1081b = r1
            return
    }

    public /* synthetic */ b0(O0.c.b r2) {
            r1 = this;
            r0 = 1
            r1.f1080a = r0
            r1.<init>()
            r1.f1081b = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            int r0 = r4.f1080a
            switch(r0) {
                case 0: goto L29;
                default: goto L5;
            }
        L5:
            O1.l r5 = (O1.l) r5
            O1.n r6 = (O1.n) r6
            long r0 = r5.f14406a
            r5 = 32
            long r0 = r0 >> r5
            int r0 = (int) r0
            java.lang.Object r4 = r4.f1081b
            O0.c$b r4 = (O0.c.b) r4
            r1 = 0
            int r4 = r4.a(r1, r0, r6)
            long r2 = (long) r4
            long r4 = r2 << r5
            long r0 = (long) r1
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r4 = r4 | r0
            O1.j r6 = new O1.j
            r6.<init>(r4)
            return r6
        L29:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            r6 = 7
            int r6 = com.apple.android.music.library3.librarypin.o.m(r6)
            java.lang.Object r4 = r4.f1081b
            Ba.j0 r4 = (Ba.j0) r4
            r4.a(r5, r6)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
