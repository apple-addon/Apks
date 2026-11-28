package K;

/* JADX INFO: renamed from: K.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1522a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9575c;

    public /* synthetic */ C1522a(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f9573a = r2
            r0.f9574b = r1
            r0.f9575c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            java.lang.Object r3 = r8.f9575c
            java.lang.Object r4 = r8.f9574b
            int r8 = r8.f9573a
            switch(r8) {
                case 0: goto Lbf;
                case 1: goto La6;
                case 2: goto L97;
                case 3: goto L86;
                default: goto Lc;
            }
        Lc:
            z1.c r9 = (p507z1.C7015c) r9
            l0.t r4 = (p233l0.C5305t) r4
            r4.getClass()
            boolean r8 = r4.f63371V
            if (r8 != 0) goto L19
            r1 = r2
            goto L81
        L19:
            b0.U0 r8 = r4.f63370U
            E1.X r8 = r8.f34394e
            if (r8 == 0) goto L45
            E1.n r3 = new E1.n
            r3.<init>()
            E1.b r5 = new E1.b
            r5.<init>(r9, r1)
            r9 = 2
            E1.j[] r9 = new E1.InterfaceC1051j[r9]
            r9[r2] = r3
            r9[r1] = r5
            java.util.List r9 = p042bi.o.t(r9)
            b0.U0 r2 = r4.f63370U
            E1.l r3 = r2.f34393d
            E1.L r9 = r3.a(r9)
            r8.a(r0, r9)
            U5.V r8 = r2.f34410v
            r8.invoke(r9)
            goto L81
        L45:
            E1.L r8 = r4.f63369T
            z1.c r0 = r8.f3071a
            java.lang.String r0 = r0.f86347b
            int r2 = p507z1.W.f86328c
            long r2 = r8.f3072b
            r8 = 32
            long r5 = r2 >> r8
            int r5 = (int) r5
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r6
            int r2 = (int) r2
            java.lang.StringBuilder r0 = Gj.A.X(r0, r5, r2, r9)
            java.lang.String r0 = r0.toString()
            E1.L r2 = r4.f63369T
            long r2 = r2.f3072b
            long r2 = r2 >> r8
            int r8 = (int) r2
            java.lang.String r9 = r9.f86347b
            int r9 = r9.length()
            int r9 = r9 + r8
            long r8 = Nj.C1727u0.d(r9, r9)
            b0.U0 r2 = r4.f63370U
            U5.V r2 = r2.f34410v
            E1.L r3 = new E1.L
            r4 = 4
            r3.<init>(r4, r8, r0)
            r2.invoke(r3)
        L81:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r1)
            return r8
        L86:
            U0.c r9 = (U0.c) r9
            p1.a1 r4 = (p312p1.InterfaceC5645a1) r4
            if (r4 == 0) goto L8f
            r4.b()
        L8f:
            T0.o r3 = (T0.InterfaceC2347o) r3
            r3.x(r2)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L97:
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            Zj.c$a r3 = (Zj.c.a) r3
            r3.getClass()
            Zj.c r4 = (Zj.c) r4
            r4.b(r0)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        La6:
            java.lang.Float r9 = (java.lang.Float) r9
            float r8 = r9.floatValue()
            kotlin.jvm.internal.C r4 = (kotlin.jvm.internal.C) r4
            float r9 = r4.f62966a
            float r9 = r9 - r8
            r4.f62966a = r9
            java.lang.Float r8 = java.lang.Float.valueOf(r9)
            oi.l r3 = (p308oi.l) r3
            r3.invoke(r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lbf:
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            Q.m$a r3 = (Q.m.a) r3
            Q.k r4 = (Q.k) r4
            r4.a(r3)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
