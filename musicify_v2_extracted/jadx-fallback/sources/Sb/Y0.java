package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Y0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19962c;

    public /* synthetic */ Y0(int r1, int r2, p308oi.a r3) {
            r0 = this;
            r2 = 1
            r0.f19960a = r2
            r0.<init>()
            r0.f19961b = r1
            r0.f19962c = r3
            return
    }

    public /* synthetic */ Y0(O0.i r2, int r3) {
            r1 = this;
            r0 = 0
            r1.f19960a = r0
            r1.<init>()
            r1.f19962c = r2
            r1.f19961b = r3
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f19960a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            switch(r0) {
                case 0: goto L1d;
                default: goto Lc;
            }
        Lc:
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            int r0 = r1.f19961b
            java.lang.Object r1 = r1.f19962c
            oi.a r1 = (p308oi.a) r1
            p057cb.L0.b(r1, r0, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1d:
            int r3 = r1.f19961b
            r3 = r3 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r1 = r1.f19962c
            O0.i r1 = (O0.i) r1
            Sb.Z0.a(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
