package p024b0;

/* JADX INFO: renamed from: b0.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3029o0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f34621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34622c;

    public /* synthetic */ C3029o0(p311p0.p0 r1, boolean r2, int r3) {
            r0 = this;
            r3 = 0
            r0.f34620a = r3
            r0.<init>()
            r0.f34622c = r1
            r0.f34621b = r2
            return
    }

    public /* synthetic */ C3029o0(boolean r1, p308oi.a r2, int r3) {
            r0 = this;
            r3 = 1
            r0.f34620a = r3
            r0.<init>()
            r0.f34621b = r1
            r0.f34622c = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f34620a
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
            boolean r0 = r1.f34621b
            java.lang.Object r1 = r1.f34622c
            oi.a r1 = (p308oi.a) r1
            p453w7.I.d(r0, r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1d:
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f34622c
            p0.p0 r0 = (p311p0.p0) r0
            boolean r1 = r1.f34621b
            p024b0.B0.c(r0, r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
