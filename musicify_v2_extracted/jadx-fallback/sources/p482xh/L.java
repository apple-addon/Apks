package p482xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f83953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f83954b;

    public L(H0.h r1, H0.h r2) {
            r0 = this;
            r0.f83953a = r1
            r0.f83954b = r2
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r18, java.lang.Integer r19) {
            r17 = this;
            r0 = r17
            r1 = r18
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r19
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r2 = r2 & 11
            r3 = 2
            if (r2 != r3) goto L1f
            boolean r2 = r1.j()
            if (r2 != 0) goto L1a
            goto L1f
        L1a:
            r1.I()
            goto L182
        L1f:
            O0.i$a r2 = O0.i.a.f14365a
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r2, r3)
            r4 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            r1.z(r4)
            S.e$l r4 = S.C2057e.f18733c
            O0.e$a r5 = O0.c.a.f14350m
            r6 = 0
            S.z r4 = S.C2099x.a(r4, r5, r1, r6)
            r5 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r1.z(r5)
            int r7 = r1.K()
            z0.J0 r8 = r1.q()
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            m1.K r10 = new m1.K
            r10.<init>(r3)
            H0.h r3 = new H0.h
            r11 = -511438721(0xffffffffe184107f, float:-3.0451986E20)
            r12 = 1
            r3.<init>(r11, r10, r12)
            z0.c r10 = r1.k()
            if (r10 == 0) goto L189
            r1.G()
            boolean r10 = r1.g()
            if (r10 == 0) goto L6c
            r1.H(r9)
            goto L6f
        L6c:
            r1.r()
        L6f:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r10, r1)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r4, r1)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            boolean r14 = r1.g()
            if (r14 != 0) goto L8f
            java.lang.Object r14 = r1.A()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r7)
            boolean r14 = kotlin.jvm.internal.l.c(r14, r15)
            if (r14 != 0) goto L92
        L8f:
            F9.f.d(r7, r1, r7, r8)
        L92:
            z0.j1 r7 = new z0.j1
            r7.<init>(r1)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r6)
            r3.invoke(r7, r1, r14)
            r3 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            r1.z(r3)
            S.B r7 = S.B.f18549a
            r14 = -215243235(0xfffffffff32ba61d, float:-1.3599425E31)
            r1.z(r14)
            H0.h r14 = r0.f83953a
            O0.e$a r15 = O0.c.a.f14351n
            O0.i r2 = r7.b(r2, r15)
            r15 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            r1.z(r15)
            O0.e r15 = O0.c.a.f14339a
            F.K<O0.c, m1.a0> r16 = S.C2076l.f18798a
            boolean r16 = r15.equals(r15)
            if (r16 == 0) goto Ld2
            r15 = 244332343(0xe903737, float:3.555191E-30)
            r1.P(r15)
            r1.J()
            S.o r15 = S.C2076l.f18800c
            r18 = 0
            goto Lfc
        Ld2:
            r18 = 0
            r13 = 244380021(0xe90f175, float:3.5731255E-30)
            r1.P(r13)
            boolean r13 = r1.O(r15)
            boolean r16 = r1.c(r6)
            r13 = r13 | r16
            java.lang.Object r3 = r1.A()
            if (r13 != 0) goto Lee
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r13) goto Lf6
        Lee:
            S.o r3 = new S.o
            r3.<init>(r15, r6)
            r1.t(r3)
        Lf6:
            r15 = r3
            S.o r15 = (S.C2082o) r15
            r1.J()
        Lfc:
            r1.z(r5)
            int r3 = r1.K()
            z0.J0 r5 = r1.q()
            m1.K r13 = new m1.K
            r13.<init>(r2)
            H0.h r2 = new H0.h
            r2.<init>(r11, r13, r12)
            z0.c r11 = r1.k()
            if (r11 == 0) goto L185
            r1.G()
            boolean r11 = r1.g()
            if (r11 == 0) goto L124
            r1.H(r9)
            goto L127
        L124:
            r1.r()
        L127:
            p506z0.H1.c(r15, r10, r1)
            p506z0.H1.c(r5, r4, r1)
            boolean r4 = r1.g()
            if (r4 != 0) goto L141
            java.lang.Object r4 = r1.A()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L144
        L141:
            F9.f.d(r3, r1, r3, r8)
        L144:
            z0.j1 r3 = new z0.j1
            r3.<init>(r1)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            r2.invoke(r3, r1, r4)
            r2 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            r1.z(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            r14.invoke(r1, r2)
            r1.N()
            r1.u()
            r1.N()
            r1.N()
            r1.N()
            r2 = 6
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            H0.h r0 = r0.f83954b
            r0.invoke(r7, r1, r2)
            r1.N()
            r1.u()
            r1.N()
            r1.N()
        L182:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L185:
            Nj.K.g()
            throw r18
        L189:
            r18 = 0
            Nj.K.g()
            throw r18
    }
}
