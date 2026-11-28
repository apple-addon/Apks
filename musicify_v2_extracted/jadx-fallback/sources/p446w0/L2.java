package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L2 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6461n4 f78348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f78349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.G f78350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f78351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f78352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f78353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f78354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f78355h;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78356a = null;

        static {
                w0.o4[] r0 = p446w0.EnumC6468o4.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                w0.o4 r1 = p446w0.EnumC6468o4.Expanded     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                w0.o4 r1 = p446w0.EnumC6468o4.PartiallyExpanded     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                w0.L2.a.f78356a = r0
                return
        }
    }

    public L2(p446w0.C6461n4 r1, p308oi.a<kotlin.Unit> r2, Nj.G r3, boolean r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r8) {
            r0 = this;
            r0.<init>()
            r0.f78348a = r1
            r0.f78349b = r2
            r0.f78350c = r3
            r0.f78351d = r4
            r0.f78352e = r5
            r0.f78353f = r6
            r0.f78354g = r7
            r0.f78355h = r8
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r12 = this;
            z0.n r13 = (p506z0.InterfaceC6988n) r13
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            r0 = r14 & 3
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L11
            r0 = r3
            goto L12
        L11:
            r0 = r2
        L12:
            r14 = r14 & r3
            boolean r14 = r13.s(r14, r0)
            if (r14 == 0) goto L105
            O0.i$a r14 = O0.i.a.f14365a
            w0.n4 r6 = r12.f78348a
            boolean r0 = r13.O(r6)
            oi.a<kotlin.Unit> r1 = r12.f78349b
            boolean r4 = r13.O(r1)
            r0 = r0 | r4
            Nj.G r4 = r12.f78350c
            boolean r5 = r13.C(r4)
            r0 = r0 | r5
            java.lang.Object r5 = r13.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != 0) goto L39
            if (r5 != r7) goto L42
        L39:
            N5.e0 r5 = new N5.e0
            r0 = 1
            r5.<init>(r6, r1, r4, r0)
            r13.t(r5)
        L42:
            oi.a r5 = (p308oi.a) r5
            p1.G0$a r0 = p312p1.G0.f67799a
            K.Q r8 = new K.Q
            r8.<init>(r5)
            O0.i r14 = O0.h.a(r14, r0, r8)
            boolean r0 = r12.f78351d
            boolean r0 = r13.c(r0)
            boolean r5 = r13.O(r6)
            r0 = r0 | r5
            java.lang.String r5 = r12.f78352e
            boolean r5 = r13.O(r5)
            r0 = r0 | r5
            boolean r1 = r13.O(r1)
            r0 = r0 | r1
            java.lang.String r1 = r12.f78353f
            boolean r1 = r13.O(r1)
            r0 = r0 | r1
            boolean r1 = r13.C(r4)
            r0 = r0 | r1
            java.lang.String r1 = r12.f78354g
            boolean r1 = r13.O(r1)
            r0 = r0 | r1
            java.lang.Object r1 = r13.A()
            if (r0 != 0) goto L81
            if (r1 != r7) goto L96
        L81:
            w0.G2 r4 = new w0.G2
            java.lang.String r8 = r12.f78353f
            java.lang.String r9 = r12.f78354g
            boolean r5 = r12.f78351d
            java.lang.String r7 = r12.f78352e
            oi.a<kotlin.Unit> r10 = r12.f78349b
            Nj.G r11 = r12.f78350c
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r13.t(r4)
            r1 = r4
        L96:
            oi.l r1 = (p308oi.l) r1
            O0.i r14 = p447w1.v.b(r14, r3, r1)
            O0.e r0 = O0.c.a.f14339a
            m1.a0 r0 = S.C2076l.d(r0, r2)
            int r1 = r13.K()
            z0.J0 r3 = r13.q()
            O0.i r14 = O0.h.c(r14, r13)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r5 = r13.k()
            if (r5 == 0) goto L100
            r13.G()
            boolean r5 = r13.g()
            if (r5 == 0) goto Lc8
            r13.H(r4)
            goto Lcb
        Lc8:
            r13.r()
        Lcb:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r4, r13)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r0, r13)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            boolean r3 = r13.g()
            if (r3 != 0) goto Leb
            java.lang.Object r3 = r13.A()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto Lee
        Leb:
            F9.f.d(r1, r13, r1, r0)
        Lee:
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r14, r0, r13)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r2)
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r12 = r12.f78355h
            r12.invoke(r13, r14)
            r13.u()
            goto L108
        L100:
            Nj.K.g()
            r12 = 0
            throw r12
        L105:
            r13.I()
        L108:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
