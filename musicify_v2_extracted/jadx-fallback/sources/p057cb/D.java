package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class D implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f36684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f36685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f36686d;

    public /* synthetic */ D(int r1, V0.C2558y r2, O0.i r3, int r4) {
            r0 = this;
            r4 = 2
            r0.f36683a = r4
            r0.<init>()
            r0.f36685c = r1
            r0.f36686d = r2
            r0.f36684b = r3
            return
    }

    public /* synthetic */ D(com.apple.android.music.model.SocialProfileStatus r2, p308oi.a r3, int r4) {
            r1 = this;
            r0 = 0
            r1.f36683a = r0
            r1.<init>()
            r1.f36686d = r2
            r1.f36684b = r3
            r1.f36685c = r4
            return
    }

    public /* synthetic */ D(p308oi.a r2, O0.i r3, int r4) {
            r1 = this;
            r0 = 1
            r1.f36683a = r0
            r1.<init>()
            r1.f36684b = r2
            r1.f36686d = r3
            r1.f36685c = r4
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f36683a
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            switch(r0) {
                case 0: goto L3a;
                case 1: goto L21;
                default: goto L9;
            }
        L9:
            r4.getClass()
            r4 = 7
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f36686d
            V0.y r0 = (V0.C2558y) r0
            java.lang.Object r1 = r2.f36684b
            O0.i r1 = (O0.i) r1
            int r2 = r2.f36685c
            p383sc.y.e(r2, r0, r1, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L21:
            r4.getClass()
            int r4 = r2.f36685c
            r4 = r4 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f36684b
            oi.a r0 = (p308oi.a) r0
            java.lang.Object r2 = r2.f36686d
            O0.i r2 = (O0.i) r2
            p057cb.C3194w0.c(r4, r2, r0, r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L3a:
            r4.intValue()
            int r4 = r2.f36685c
            r4 = r4 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f36686d
            com.apple.android.music.model.SocialProfileStatus r0 = (com.apple.android.music.model.SocialProfileStatus) r0
            java.lang.Object r2 = r2.f36684b
            oi.a r2 = (p308oi.a) r2
            p057cb.L.c(r0, r2, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
