package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f24642b;

    public /* synthetic */ x0(H0.h r1, int r2, int r3) {
            r0 = this;
            r0.f24641a = r3
            r0.f24642b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f24641a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            switch(r0) {
                case 0: goto L19;
                default: goto Lc;
            }
        Lc:
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            H0.h r1 = r1.f24642b
            p331q0.W0.d(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L19:
            r3 = 7
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            H0.h r1 = r1.f24642b
            C3.C0984b.c(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
