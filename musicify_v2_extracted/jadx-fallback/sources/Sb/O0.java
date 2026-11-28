package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class O0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f19665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19666c;

    public /* synthetic */ O0(java.lang.Object r1, int r2, int r3, long r4) {
            r0 = this;
            r0.f19664a = r3
            r0.f19666c = r1
            r0.f19665b = r4
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f19664a
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            switch(r0) {
                case 0: goto L1d;
                default: goto Lc;
            }
        Lc:
            r5 = 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r5)
            java.lang.Object r0 = r3.f19666c
            java.lang.String r0 = (java.lang.String) r0
            long r1 = r3.f19665b
            p453w7.Z.a(r1, r0, r4, r5)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L1d:
            r5 = 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r5)
            java.lang.Object r0 = r3.f19666c
            O0.i r0 = (O0.i) r0
            long r1 = r3.f19665b
            Sb.P0.a(r0, r1, r4, r5)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
