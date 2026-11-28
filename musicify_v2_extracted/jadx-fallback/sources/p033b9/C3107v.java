package p033b9;

/* JADX INFO: renamed from: b9.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3107v implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f35568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f35569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35571e;

    public /* synthetic */ C3107v(O0.i r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, int r5) {
            r0 = this;
            r5 = 1
            r0.f35567a = r5
            r0.<init>()
            r0.f35570d = r1
            r0.f35568b = r2
            r0.f35569c = r3
            r0.f35571e = r4
            return
    }

    public /* synthetic */ C3107v(java.lang.String r1, java.lang.String r2, p308oi.l r3, p308oi.a r4, int r5) {
            r0 = this;
            r5 = 0
            r0.f35567a = r5
            r0.<init>()
            r0.f35568b = r1
            r0.f35569c = r2
            r0.f35570d = r3
            r0.f35571e = r4
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f35567a
            switch(r0) {
                case 0: goto L26;
                default: goto L5;
            }
        L5:
            r5 = r8
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            r8 = 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r8)
            java.lang.String r3 = r7.f35569c
            java.lang.Object r8 = r7.f35571e
            r4 = r8
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r8 = r7.f35570d
            r1 = r8
            O0.i r1 = (O0.i) r1
            java.lang.String r2 = r7.f35568b
            p456wa.C6703v.e(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L26:
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            r8 = 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r8)
            java.lang.String r1 = r7.f35569c
            java.lang.Object r8 = r7.f35570d
            r2 = r8
            oi.l r2 = (p308oi.l) r2
            java.lang.Object r8 = r7.f35571e
            r3 = r8
            oi.a r3 = (p308oi.a) r3
            java.lang.String r0 = r7.f35568b
            p033b9.C3108w.a(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
