package Sb;

/* JADX INFO: renamed from: Sb.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2155a2 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20027c;

    public /* synthetic */ C2155a2(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f20025a = r2
            r0.f20026b = r3
            r0.f20027c = r4
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f20025a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            switch(r0) {
                case 0: goto L59;
                case 1: goto L46;
                case 2: goto L32;
                case 3: goto L1f;
                default: goto Lc;
            }
        Lc:
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f20026b
            O0.i$a r0 = (O0.i.a) r0
            java.lang.Object r1 = r1.f20027c
            java.lang.String r1 = (java.lang.String) r1
            p456wa.C6703v.a(r3, r0, r1, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1f:
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f20027c
            mh.w r0 = (p268mh.C5525w) r0
            java.lang.Object r1 = r1.f20026b
            la.M1 r1 = (p242la.M1) r1
            p242la.B1.a(r1, r0, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L32:
            r3 = 49
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f20026b
            g0.B r0 = (p132g0.B) r0
            java.lang.Object r1 = r1.f20027c
            android.graphics.drawable.Icon r1 = (android.graphics.drawable.Icon) r1
            r0.b(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L46:
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f20026b
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r1.f20027c
            oi.a r1 = (p308oi.a) r1
            com.apple.android.music.ui.modal.A0.a(r0, r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L59:
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f20026b
            Sa.M r0 = (Sa.M) r0
            java.lang.Object r1 = r1.f20027c
            O0.i r1 = (O0.i) r1
            Sb.C2162b2.a(r0, r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
