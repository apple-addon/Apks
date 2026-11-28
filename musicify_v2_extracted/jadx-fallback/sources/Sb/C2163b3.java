package Sb;

/* JADX INFO: renamed from: Sb.b3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2163b3 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f20051b;

    public /* synthetic */ C2163b3(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.f20050a = r3
            r0.f20051b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f20050a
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
            java.lang.String r1 = r1.f20051b
            Xb.q.a(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L19:
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.String r1 = r1.f20051b
            Sb.C2191f3.b(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
