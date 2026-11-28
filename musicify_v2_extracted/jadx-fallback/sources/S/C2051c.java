package S;

/* JADX INFO: renamed from: S.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2051c implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18726a;

    public /* synthetic */ C2051c(int r1) {
            r0 = this;
            r0.f18726a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ C2051c(int r1, int r2) {
            r0 = this;
            r0.f18726a = r2
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r2 = r2.f18726a
            switch(r2) {
                case 0: goto L4b;
                case 1: goto L39;
                case 2: goto L2e;
                case 3: goto L1c;
                default: goto L5;
            }
        L5:
            L0.w r3 = (L0.w) r3
            z1.o$a r4 = (p507z1.AbstractC7027o.a) r4
            java.lang.String r2 = r4.f86384a
            L0.u r0 = p507z1.H.f86256j
            z1.S r4 = r4.f86385b
            java.lang.Object r3 = p507z1.H.a(r4, r0, r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.util.ArrayList r2 = p042bi.o.p(r2)
            return r2
        L1c:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            r2 = 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            p456wa.y0.c(r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L2e:
            Z2.S r3 = (Z2.S) r3
            O1.h r4 = (O1.h) r4
            long r0 = r4.f14399a
            r3.f27680d = r0
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L39:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            r2 = 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            Sb.C2193f5.e(r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L4b:
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r2 = r3.intValue()
            O1.n r4 = (O1.n) r4
            int r2 = r2 + 0
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            O1.n r3 = O1.n.Ltr
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r4 != r3) goto L60
            goto L63
        L60:
            r3 = -1
            float r3 = (float) r3
            float r0 = r0 * r3
        L63:
            r3 = 1
            float r3 = (float) r3
            float r3 = r3 + r0
            float r3 = r3 * r2
            int r2 = java.lang.Math.round(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
    }
}
