package p132g0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f58428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f58429c;

    public /* synthetic */ n(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f58427a = r2
            r0.f58428b = r1
            r0.f58429c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12) {
            r10 = this;
            int r0 = r10.f58427a
            switch(r0) {
                case 0: goto L88;
                case 1: goto L34;
                default: goto L5;
            }
        L5:
            z0.n r11 = (p506z0.InterfaceC6988n) r11
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r0 = r12 & 3
            r1 = 2
            r2 = 1
            if (r0 == r1) goto L15
            r0 = r2
            goto L16
        L15:
            r0 = 0
        L16:
            r12 = r12 & r2
            boolean r12 = r11.s(r12, r0)
            if (r12 == 0) goto L2e
            r12 = 6
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object r0 = r10.f58428b
            H0.h r0 = (H0.h) r0
            java.lang.Object r10 = r10.f58429c
            q0.y0 r10 = (p331q0.C5795y0) r10
            r0.invoke(r10, r11, r12)
            goto L31
        L2e:
            r11.I()
        L31:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L34:
            r0 = r11
            d0.a r0 = (p068d0.a) r0
            r1 = r12
            android.content.Context r1 = (android.content.Context) r1
            java.lang.Object r11 = r10.f58428b
            p0.p0 r11 = (p311p0.p0) r11
            boolean r2 = r11.j()
            z1.c r12 = r11.m()
            r3 = 0
            if (r12 == 0) goto L4c
            java.lang.String r12 = r12.f86347b
            goto L4d
        L4c:
            r12 = r3
        L4d:
            z1.W r4 = r11.f67679x
            if (r4 == 0) goto L74
            E1.B r3 = r11.f67659b
            long r4 = r4.f86329a
            r6 = 32
            long r6 = r4 >> r6
            int r6 = (int) r6
            int r6 = r3.b(r6)
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r7
            int r4 = (int) r4
            int r3 = r3.b(r4)
            long r3 = Nj.C1727u0.d(r6, r3)
            z1.W r5 = new z1.W
            r5.<init>(r3)
            r4 = r5
            goto L75
        L74:
            r4 = r3
        L75:
            p0.s r5 = r11.f67667j
            b0.h0 r6 = new b0.h0
            java.lang.Object r10 = r10.f58429c
            Nj.G r10 = (Nj.G) r10
            r3 = 1
            r6.<init>(r11, r10, r1, r3)
            r3 = r12
            p311p0.C5642z.a(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L88:
            z0.n r11 = (p506z0.InterfaceC6988n) r11
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r0 = r12 & 3
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L99
            r0 = r3
            goto L9a
        L99:
            r0 = r2
        L9a:
            r12 = r12 & r3
            boolean r12 = r11.s(r12, r0)
            if (r12 == 0) goto Ld8
            java.lang.Object r12 = r10.f58428b
            r5 = r12
            i0.h r5 = (p172i0.h) r5
            boolean r12 = r11.O(r5)
            java.lang.Object r0 = r11.A()
            if (r12 != 0) goto Lb4
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r12) goto Lc8
        Lb4:
            g0.o$b r3 = new g0.o$b
            java.lang.String r8 = "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;"
            r9 = 0
            r4 = 0
            java.lang.Class<i0.h> r6 = p172i0.h.class
            java.lang.String r7 = "data"
            r3.<init>(r4, r5, r6, r7, r8, r9)
            z0.M r0 = C4.f.f(r3)
            r11.t(r0)
        Lc8:
            z0.D1 r0 = (p506z0.D1) r0
            java.lang.Object r12 = r0.getValue()
            e0.c r12 = (p090e0.c) r12
            java.lang.Object r10 = r10.f58429c
            e0.g r10 = (p090e0.g) r10
            p132g0.o.a(r10, r12, r11, r2)
            goto Ldb
        Ld8:
            r11.I()
        Ldb:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
