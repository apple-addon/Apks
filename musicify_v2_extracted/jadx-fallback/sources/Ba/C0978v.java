package Ba;

/* JADX INFO: renamed from: Ba.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0978v implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f1197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f1198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1201f;

    public /* synthetic */ C0978v(Ba.C r1, O0.i r2, S.R0 r3, p025b1.d r4, p308oi.a r5, int r6) {
            r0 = this;
            r6 = 0
            r0.f1196a = r6
            r0.<init>()
            r0.f1199d = r1
            r0.f1197b = r2
            r0.f1200e = r3
            r0.f1201f = r4
            r0.f1198c = r5
            return
    }

    public /* synthetic */ C0978v(O0.i r1, Sb.C2332z5 r2, java.lang.String r3, java.lang.String r4, p308oi.a r5, int r6) {
            r0 = this;
            r6 = 1
            r0.f1196a = r6
            r0.<init>()
            r0.f1197b = r1
            r0.f1199d = r2
            r0.f1200e = r3
            r0.f1201f = r4
            r0.f1198c = r5
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            int r0 = r8.f1196a
            switch(r0) {
                case 0: goto L2c;
                default: goto L5;
            }
        L5:
            r6 = r9
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            r9 = 49
            int r7 = com.apple.android.music.library3.librarypin.o.m(r9)
            java.lang.Object r9 = r8.f1200e
            r3 = r9
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r9 = r8.f1201f
            r4 = r9
            java.lang.String r4 = (java.lang.String) r4
            oi.a r5 = r8.f1198c
            O0.i r1 = r8.f1197b
            java.lang.Object r8 = r8.f1199d
            r2 = r8
            Sb.z5 r2 = (Sb.C2332z5) r2
            Sb.g6.a(r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L2c:
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            r9 = 24577(0x6001, float:3.444E-41)
            int r6 = com.apple.android.music.library3.librarypin.o.m(r9)
            java.lang.Object r9 = r8.f1201f
            r3 = r9
            b1.d r3 = (p025b1.d) r3
            oi.a r4 = r8.f1198c
            java.lang.Object r9 = r8.f1199d
            r0 = r9
            Ba.C r0 = (Ba.C) r0
            O0.i r1 = r8.f1197b
            java.lang.Object r8 = r8.f1200e
            r2 = r8
            S.R0 r2 = (S.R0) r2
            r0.c(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
