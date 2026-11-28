package O0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<O0.i.b, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final O0.h.a f14363a = null;

        static {
                O0.h$a r0 = new O0.h$a
                r1 = 1
                r0.<init>(r1)
                O0.h.a.f14363a = r0
                return
        }

        @Override // p308oi.l
        public final java.lang.Boolean invoke(O0.i.b r1) {
                r0 = this;
                O0.i$b r1 = (O0.i.b) r1
                boolean r0 = r1 instanceof O0.g
                r0 = r0 ^ 1
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.p<O0.i, O0.i.b, O0.i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6988n f14364a;

        public b(p506z0.InterfaceC6988n r1) {
                r0 = this;
                r0.f14364a = r1
                r1 = 2
                r0.<init>(r1)
                return
        }

        @Override // p308oi.p
        public final O0.i invoke(O0.i r3, O0.i.b r4) {
                r2 = this;
                O0.i r3 = (O0.i) r3
                O0.i$b r4 = (O0.i.b) r4
                boolean r0 = r4 instanceof O0.g
                if (r0 == 0) goto L23
                O0.g r4 = (O0.g) r4
                oi.q<O0.i, z0.n, java.lang.Integer, O0.i> r4 = r4.f14362b
                r0 = 3
                kotlin.jvm.internal.J.d(r0, r4)
                O0.i$a r0 = O0.i.a.f14365a
                r1 = 0
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                z0.n r2 = r2.f14364a
                java.lang.Object r4 = r4.invoke(r0, r2, r1)
                O0.i r4 = (O0.i) r4
                O0.i r4 = O0.h.b(r4, r2)
            L23:
                O0.i r2 = r3.d1(r4)
                return r2
        }
    }

    public static final O0.i a(O0.i r1, p1.G0.a r2, p308oi.q r3) {
            O0.g r0 = new O0.g
            r0.<init>(r2, r3)
            O0.i r1 = r1.d1(r0)
            return r1
    }

    public static final O0.i b(O0.i r2, p506z0.InterfaceC6988n r3) {
            O0.h$a r0 = O0.h.a.f14363a
            boolean r0 = r2.l(r0)
            if (r0 == 0) goto L9
            return r2
        L9:
            r0 = 1219399079(0x48ae8da7, float:357485.22)
            r3.z(r0)
            O0.i$a r0 = O0.i.a.f14365a
            O0.h$b r1 = new O0.h$b
            r1.<init>(r3)
            java.lang.Object r2 = r2.b(r0, r1)
            O0.i r2 = (O0.i) r2
            r3.N()
            return r2
    }

    public static final O0.i c(O0.i r1, p506z0.InterfaceC6988n r2) {
            r0 = 439770924(0x1a365f2c, float:3.7713597E-23)
            r2.P(r0)
            O0.i r1 = b(r1, r2)
            r2.J()
            return r1
    }
}
