package I;

/* JADX INFO: renamed from: I.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1277z0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6946d;

    public /* synthetic */ C1277z0(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f6943a = r2
            r0.f6945c = r3
            r0.f6946d = r4
            r0.f6944b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            java.lang.Object r0 = r3.f6946d
            java.lang.Object r1 = r3.f6945c
            int r2 = r3.f6944b
            int r3 = r3.f6943a
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.intValue()
            switch(r3) {
                case 0: goto L34;
                case 1: goto L22;
                default: goto L12;
            }
        L12:
            r3 = r2 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            U.L r1 = (U.L) r1
            Wb.s r0 = (Wb.s) r0
            p493y7.C6918o.a(r1, r0, r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L22:
            int r3 = com.apple.android.music.connect.fragments.ReportConcernFragment.f42932c
            r3 = r2 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            com.apple.android.music.connect.fragments.ReportConcernFragment r1 = (com.apple.android.music.connect.fragments.ReportConcernFragment) r1
            l8.b r0 = (p240l8.b) r0
            r1.s1(r0, r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L34:
            r3 = r2 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            I.C0 r1 = (I.C0) r1
            r1.a(r0, r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
