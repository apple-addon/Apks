package Z2;

/* JADX INFO: renamed from: Z2.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2784v0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27910a;

    public /* synthetic */ C2784v0(int r1) {
            r0 = this;
            r1 = 0
            r0.f27910a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ C2784v0(int r1, byte r2) {
            r0 = this;
            r0.f27910a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r2 = r2.f27910a
            switch(r2) {
                case 0: goto L53;
                case 1: goto L48;
                case 2: goto L29;
                default: goto L5;
            }
        L5:
            L0.w r3 = (L0.w) r3
            z1.W r4 = (p507z1.W) r4
            long r2 = r4.f86329a
            r0 = 32
            long r2 = r2 >> r0
            int r2 = (int) r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r4.f86329a
            long r3 = r3 & r0
            int r3 = (int) r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer[] r2 = new java.lang.Integer[]{r2, r3}
            java.util.ArrayList r2 = p042bi.o.p(r2)
            return r2
        L29:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r2 = r4.intValue()
            r4 = r2 & 3
            r0 = 2
            r1 = 1
            if (r4 == r0) goto L39
            r4 = r1
            goto L3a
        L39:
            r4 = 0
        L3a:
            r2 = r2 & r1
            boolean r2 = r3.s(r2, r4)
            if (r2 == 0) goto L42
            goto L45
        L42:
            r3.I()
        L45:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L48:
            g3.o r3 = (p135g3.o) r3
            g3.a$a r4 = (p135g3.C4987a.C0691a) r4
            int r2 = r4.f58554a
            r3.f58576f = r2
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L53:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            r2 = 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            Z2.C2786w0.a(r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
