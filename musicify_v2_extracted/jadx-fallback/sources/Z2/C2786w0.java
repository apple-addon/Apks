package Z2;

/* JADX INFO: renamed from: Z2.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2786w0 {

    /* JADX INFO: renamed from: Z2.w0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<Z2.O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a f27921a;

        public a(p308oi.a r1) {
                r0 = this;
                r0.f27921a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final Z2.O invoke() {
                r0 = this;
                oi.a r0 = r0.f27921a
                java.lang.Object r0 = r0.invoke()
                return r0
        }
    }

    /* JADX INFO: renamed from: Z2.w0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b extends kotlin.jvm.internal.C5267k implements p308oi.a<Z2.O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Z2.C2786w0.b f27922a = null;

        static {
                Z2.w0$b r0 = new Z2.w0$b
                java.lang.String r4 = "<init>()V"
                r5 = 0
                r1 = 0
                java.lang.Class<Z2.O> r2 = Z2.O.class
                java.lang.String r3 = "<init>"
                r0.<init>(r1, r2, r3, r4, r5)
                Z2.C2786w0.b.f27922a = r0
                return
        }

        @Override // p308oi.a
        public final Z2.O invoke() {
                r0 = this;
                Z2.O r0 = new Z2.O
                r0.<init>()
                return r0
        }
    }

    public static final void a(p506z0.InterfaceC6988n r2, int r3) {
            r0 = 1257244356(0x4af006c4, float:7865186.0)
            z0.q r2 = r2.i(r0)
            if (r3 != 0) goto L14
            boolean r0 = r2.j()
            if (r0 != 0) goto L10
            goto L14
        L10:
            r2.I()
            goto L4f
        L14:
            java.lang.Object r0 = r2.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L21
            Z2.w0$b r0 = Z2.C2786w0.b.f27922a
            r2.t(r0)
        L21:
            vi.g r0 = (p445vi.g) r0
            oi.a r0 = (p308oi.a) r0
            r1 = -1115894518(0xffffffffbd7ccd0a, float:-0.061718978)
            r2.z(r1)
            r1 = 1886828752(0x7076b8d0, float:3.0542695E29)
            r2.z(r1)
            p.b r1 = r2.f86142a
            boolean r1 = r1 instanceof X2.C2700b
            if (r1 == 0) goto L5d
            r2.l()
            boolean r1 = r2.f86139S
            if (r1 == 0) goto L47
            Z2.w0$a r1 = new Z2.w0$a
            r1.<init>(r0)
            r2.H(r1)
            goto L4a
        L47:
            r2.r()
        L4a:
            r0 = 1
            r1 = 0
            F9.k.g(r2, r0, r1, r1)
        L4f:
            z0.S0 r2 = r2.a0()
            if (r2 == 0) goto L5c
            Z2.v0 r0 = new Z2.v0
            r0.<init>(r3)
            r2.f85921d = r0
        L5c:
            return
        L5d:
            Nj.K.g()
            r2 = 0
            throw r2
    }

    public static final boolean b(X2.k r2) {
            boolean r0 = r2 instanceof Z2.O
            r1 = 1
            if (r0 == 0) goto L6
            return r1
        L6:
            boolean r0 = r2 instanceof X2.p
            if (r0 == 0) goto L2e
            X2.p r2 = (X2.p) r2
            java.util.ArrayList r2 = r2.f25531c
            if (r2 == 0) goto L17
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L17
            goto L2e
        L17:
            java.util.Iterator r2 = r2.iterator()
        L1b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r2.next()
            X2.k r0 = (X2.k) r0
            boolean r0 = b(r0)
            if (r0 == 0) goto L1b
            return r1
        L2e:
            r2 = 0
            return r2
    }
}
