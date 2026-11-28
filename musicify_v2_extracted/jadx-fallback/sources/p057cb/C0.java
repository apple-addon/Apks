package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f36682b;

    public /* synthetic */ C0(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f36681a = r2
            r0.f36682b = r3
            r0.<init>()
            return
    }

    public /* synthetic */ C0(H0.h r1, int r2) {
            r0 = this;
            r2 = 2
            r0.f36681a = r2
            float r2 = p446w0.C6442l.f79334a
            float r2 = p446w0.C6442l.f79334a
            r0.<init>()
            r0.f36682b = r1
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            r0 = 1
            java.lang.Object r1 = r2.f36682b
            int r2 = r2.f36681a
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            switch(r2) {
                case 0: goto L2d;
                case 1: goto L21;
                default: goto Lf;
            }
        Lf:
            r2 = 439(0x1b7, float:6.15E-43)
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            float r4 = p446w0.C6442l.f79334a
            float r4 = p446w0.C6442l.f79334a
            H0.h r1 = (H0.h) r1
            p446w0.C6442l.b(r1, r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L21:
            int r2 = com.apple.android.music.library3.librarypin.o.m(r0)
            Q7.e r1 = (Q7.e) r1
            com.apple.android.music.library3.C3716v0.i(r1, r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L2d:
            int r2 = com.apple.android.music.library3.librarypin.o.m(r0)
            oi.a r1 = (p308oi.a) r1
            p057cb.L0.a(r1, r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
