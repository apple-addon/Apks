package X2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f25496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f25497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f25498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25501g;

    public /* synthetic */ B(int r2, int r3, java.lang.String r4, java.util.ArrayList r5, java.util.List r6, p308oi.a r7) {
            r1 = this;
            r0 = 1
            r1.f25495a = r0
            r1.<init>()
            r1.f25496b = r4
            r1.f25499e = r5
            r1.f25497c = r2
            r1.f25500f = r6
            r1.f25501g = r7
            r1.f25498d = r3
            return
    }

    public /* synthetic */ B(X2.E r2, java.lang.String r3, X2.s r4, int r5, X2.C2704f r6, int r7) {
            r1 = this;
            r0 = 0
            r1.f25495a = r0
            r1.<init>()
            r1.f25499e = r2
            r1.f25496b = r3
            r1.f25500f = r4
            r1.f25497c = r5
            r1.f25501g = r6
            r1.f25498d = r7
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            int r0 = r8.f25495a
            switch(r0) {
                case 0: goto L2e;
                default: goto L5;
            }
        L5:
            r7 = r9
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            int r9 = r8.f25498d
            r9 = r9 | 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r9)
            java.lang.Object r9 = r8.f25499e
            r4 = r9
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            java.lang.Object r9 = r8.f25500f
            r5 = r9
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r9 = r8.f25501g
            r6 = r9
            oi.a r6 = (p308oi.a) r6
            java.lang.String r3 = r8.f25496b
            int r1 = r8.f25497c
            p456wa.N0.a(r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L2e:
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            int r9 = r8.f25498d
            r9 = r9 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r9)
            java.lang.Object r9 = r8.f25499e
            r0 = r9
            X2.E r0 = (X2.E) r0
            int r3 = r8.f25497c
            java.lang.Object r9 = r8.f25501g
            r4 = r9
            X2.f r4 = (X2.C2704f) r4
            java.lang.String r1 = r8.f25496b
            java.lang.Object r8 = r8.f25500f
            r2 = r8
            X2.s r2 = (X2.s) r2
            X2.D.b(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
