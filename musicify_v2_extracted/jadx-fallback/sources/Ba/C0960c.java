package Ba;

/* JADX INFO: renamed from: Ba.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0960c implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f1083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1087f;

    public /* synthetic */ C0960c(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, p308oi.a r4, int r5, int r6) {
            r0 = this;
            r0.f1082a = r6
            r0.f1085d = r1
            r0.f1086e = r2
            r0.f1087f = r3
            r0.f1083b = r4
            r0.f1084c = r5
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f1082a
            switch(r0) {
                case 0: goto L2c;
                default: goto L5;
            }
        L5:
            r5 = r8
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            int r8 = r7.f1084c
            r8 = r8 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r8)
            java.lang.Object r8 = r7.f1087f
            r3 = r8
            mh.w r3 = (p268mh.C5525w) r3
            oi.a r4 = r7.f1083b
            java.lang.Object r8 = r7.f1085d
            r1 = r8
            O0.i$a r1 = (O0.i.a) r1
            java.lang.Object r7 = r7.f1086e
            r2 = r7
            java.lang.String r2 = (java.lang.String) r2
            p242la.C5376t0.c(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L2c:
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            int r8 = r7.f1084c
            r8 = r8 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r8)
            java.lang.Object r8 = r7.f1087f
            r2 = r8
            S.R0 r2 = (S.R0) r2
            oi.a r3 = r7.f1083b
            java.lang.Object r8 = r7.f1085d
            r0 = r8
            Ba.C r0 = (Ba.C) r0
            java.lang.Object r7 = r7.f1086e
            r1 = r7
            O0.i r1 = (O0.i) r1
            r0.g(r1, r2, r3, r4, r5)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
