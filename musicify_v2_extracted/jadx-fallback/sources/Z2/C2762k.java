package Z2;

/* JADX INFO: renamed from: Z2.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2762k implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f27790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f27791c;

    public /* synthetic */ C2762k(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f27789a = r2
            r0.f27790b = r3
            r0.f27791c = r4
            r0.<init>()
            return
    }

    public /* synthetic */ C2762k(Z2.C2764l r2, android.content.Context r3) {
            r1 = this;
            r0 = 0
            r1.f27789a = r0
            r1.<init>()
            r1.f27790b = r2
            r1.f27791c = r3
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11) {
            r9 = this;
            int r0 = r9.f27789a
            switch(r0) {
                case 0: goto L39;
                case 1: goto L1f;
                default: goto L5;
            }
        L5:
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            java.lang.Integer r11 = (java.lang.Integer) r11
            r11.getClass()
            r11 = 1
            int r11 = com.apple.android.music.library3.librarypin.o.m(r11)
            java.lang.Object r0 = r9.f27791c
            mh.w r0 = (p268mh.C5525w) r0
            java.lang.Object r9 = r9.f27790b
            la.M1 r9 = (p242la.M1) r9
            p242la.B1.a(r9, r0, r10, r11)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L1f:
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            java.lang.Integer r11 = (java.lang.Integer) r11
            r11.getClass()
            r11 = 1
            int r11 = com.apple.android.music.library3.librarypin.o.m(r11)
            java.lang.Object r0 = r9.f27790b
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r9 = r9.f27791c
            F7.g r9 = (F7.C1128g) r9
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.a(r0, r9, r10, r11)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L39:
            r3 = r10
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r10 = r11.intValue()
            r10 = r10 & 3
            r11 = 2
            if (r10 != r11) goto L53
            boolean r10 = r3.j()
            if (r10 != 0) goto L4e
            goto L53
        L4e:
            r3.I()
            goto L140
        L53:
            java.lang.Object r10 = r3.A()
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r11) goto L69
            O1.h r10 = new O1.h
            r0 = 0
            r10.<init>(r0)
            z0.C0 r10 = C4.f.h(r10)
            r3.t(r10)
        L69:
            z0.t0 r10 = (p506z0.InterfaceC7000t0) r10
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r1 = r9.f27790b
            r6 = r1
            Z2.l r6 = (Z2.C2764l) r6
            boolean r1 = r3.C(r6)
            java.lang.Object r9 = r9.f27791c
            android.content.Context r9 = (android.content.Context) r9
            boolean r2 = r3.C(r9)
            r1 = r1 | r2
            java.lang.Object r2 = r3.A()
            r7 = 0
            if (r1 != 0) goto L88
            if (r2 != r11) goto L90
        L88:
            Z2.o r2 = new Z2.o
            r2.<init>(r6, r9, r10, r7)
            r3.t(r2)
        L90:
            oi.p r2 = (p308oi.p) r2
            z0.t0 r0 = C4.f.i(r0, r2, r3)
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r8 = 0
            if (r0 == 0) goto L11a
            r0 = -1541018146(0xffffffffa425edde, float:-3.5980153E-17)
            r3.P(r0)
            java.lang.Object r0 = r3.A()
            if (r0 != r11) goto Lc5
            Z2.f0 r0 = r6.f27796e
            Z2.r r1 = new Z2.r
            Z2.i r2 = r6.f27797f
            r1.<init>(r0, r9, r2, r7)
            Qj.d r0 = new Qj.d
            ei.f r9 = p108ei.f.f57341a
            Pj.a r2 = Pj.a.SUSPEND
            r4 = -2
            r0.<init>(r1, r9, r4, r2)
            r3.t(r0)
        Lc5:
            Qj.g r0 = (Qj.InterfaceC1832g) r0
            r1 = 0
            r2 = 0
            r4 = 48
            r5 = 2
            z0.t0 r9 = C4.f.b(r0, r1, r2, r3, r4, r5)
            java.lang.Object r9 = r9.getValue()
            r4 = r9
            oi.p r4 = (p308oi.p) r4
            if (r4 != 0) goto Le3
            r9 = -1540889931(0xffffffffa427e2b5, float:-3.640438E-17)
            r3.P(r9)
            r3.J()
            goto Lfe
        Le3:
            r9 = -1540889930(0xffffffffa427e2b6, float:-3.6404384E-17)
            r3.P(r9)
            r5 = r3
            Z2.k1 r3 = r6.f27799h
            java.lang.Object r9 = r10.getValue()
            O1.h r9 = (O1.h) r9
            long r1 = r9.f14399a
            r0 = 0
            Z2.j1.a(r0, r1, r3, r4, r5)
            r3 = r5
            r3.J()
            kotlin.Unit r7 = kotlin.Unit.f62964a
        Lfe:
            if (r7 != 0) goto L10d
            r9 = -1296630672(0xffffffffb2b6fc70, float:-2.1302384E-8)
            r3.P(r9)
            Z2.C2786w0.a(r3, r8)
            r3.J()
            goto L116
        L10d:
            r9 = -1296636252(0xffffffffb2b6e6a4, float:-2.1292472E-8)
            r3.P(r9)
            r3.J()
        L116:
            r3.J()
            goto L126
        L11a:
            r9 = -1540810446(0xffffffffa4291932, float:-3.6667375E-17)
            r3.P(r9)
            Z2.C2786w0.a(r3, r8)
            r3.J()
        L126:
            boolean r9 = r3.C(r6)
            java.lang.Object r10 = r3.A()
            if (r9 != 0) goto L132
            if (r10 != r11) goto L13b
        L132:
            O4.B r10 = new O4.B
            r9 = 4
            r10.<init>(r6, r9)
            r3.t(r10)
        L13b:
            oi.a r10 = (p308oi.a) r10
            r3.D(r10)
        L140:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
