package p493y7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D7.n f84889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Sb.C2332z5 f84890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f84891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Sb.B5 f84892d;

    public B(D7.n r1, Sb.C2332z5 r2, boolean r3, Sb.B5 r4) {
            r0 = this;
            r0.<init>()
            r0.f84889a = r1
            r0.f84890b = r2
            r0.f84891c = r3
            r0.f84892d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r20, java.lang.Integer r21) {
            r19 = this;
            r0 = r19
            r5 = r20
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            r1 = r21
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1f
            boolean r1 = r5.j()
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            r5.I()
            goto L130
        L1f:
            O0.i$a r7 = O0.i.a.f14365a
            S.e$k r1 = S.C2057e.f18731a
            O0.e$b r2 = O0.c.a.f14348j
            r3 = 0
            S.a1 r1 = S.Y0.a(r1, r2, r5, r3)
            long r2 = r5.m()
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r5.q()
            O0.i r4 = O0.h.c(r7, r5)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r8 = r5.k()
            if (r8 == 0) goto L133
            r5.G()
            boolean r8 = r5.g()
            if (r8 == 0) goto L54
            r5.H(r6)
            goto L57
        L54:
            r5.r()
        L57:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r6, r5)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r1, r5)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r1, r5)
            r1 = -1720701045(0xffffffff99702f8b, float:-1.24173104E-23)
            r5.P(r1)
            D7.n r8 = r0.f84889a
            boolean r1 = r8.f2717g
            Sb.z5 r9 = r0.f84890b
            boolean r10 = r0.f84891c
            if (r1 == 0) goto Laf
            m1.o r1 = com.apple.android.music.utils.ExtensionsKt.f51081a
            S.D1 r11 = new S.D1
            r11.<init>(r1)
            float r14 = p493y7.G.f84921p
            r12 = 0
            r16 = 11
            r13 = 0
            r15 = 0
            O0.i r1 = S.O0.j(r11, r12, r13, r14, r15, r16)
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r1, r2)
            com.apple.android.music.utils.d0 r2 = new com.apple.android.music.utils.d0
            r2.<init>()
            O0.i r1 = p252m1.O.a(r1, r2)
            bc.s r2 = r9.f20612b
            long r2 = r2.a(r10)
            r4 = 0
            r6 = 0
            Sb.Z1.a(r1, r2, r4, r5, r6)
        Laf:
            r5.J()
            r1 = 1065353216(0x3f800000, float:1.0)
            double r2 = (double) r1
            r11 = 0
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 <= 0) goto Lbc
            goto Lc1
        Lbc:
            java.lang.String r2 = "invalid weight; must be greater than zero"
            T.a.a(r2)
        Lc1:
            S.x0 r2 = new S.x0
            r3 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 <= 0) goto Lcb
            r1 = r3
        Lcb:
            r3 = 1
            r2.<init>(r1, r3)
            m1.o r1 = com.apple.android.music.utils.ExtensionsKt.f51081a
            S.D1 r3 = new S.D1
            r3.<init>(r1)
            O0.i r1 = r2.d1(r3)
            java.lang.String r2 = "com.apple.android.music:id/title"
            O0.i r2 = com.apple.android.music.utils.ExtensionsKt.b(r7, r2, r5)
            Sb.X5 r3 = new Sb.X5
            bc.s r4 = r9.f20611a
            long r13 = r4.a(r10)
            Sb.B5 r0 = r0.f84892d
            z1.X r15 = r0.c()
            int r16 = r0.e()
            java.lang.String r12 = r8.f2713c
            r11 = r3
            r11.<init>(r12, r13, r15, r16)
            bc.s r4 = r9.f20612b
            r6 = r5
            r5 = 0
            java.lang.String r12 = r8.f2714d
            if (r12 == 0) goto L113
            Sb.X5 r11 = new Sb.X5
            long r13 = r4.a(r10)
            z1.X r15 = r0.b()
            int r16 = r0.d()
            r11.<init>(r12, r13, r15, r16)
            r4 = r11
            goto L114
        L113:
            r4 = r5
        L114:
            bc.s r7 = r9.f20614d
            long r9 = r7.a(r10)
            boolean r8 = r8.f2718h
            r17 = r9
            r9 = r6
            r6 = r17
            r10 = 0
            r11 = 0
            r17 = r2
            r2 = r0
            r0 = r1
            r1 = r17
            Sb.W5.e(r0, r1, r2, r3, r4, r5, r6, r8, r9, r10, r11)
            r5 = r9
            r5.u()
        L130:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L133:
            Nj.K.g()
            r0 = 0
            throw r0
    }
}
