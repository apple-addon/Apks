package p446w0;

/* JADX INFO: renamed from: w0.k4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6440k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f79331a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I.R0 f79332b = null;

    static {
            r0 = 22
            float r0 = (float) r0
            p446w0.C6440k4.f79331a = r0
            I.w r0 = I.D.f6594a
            r1 = 300(0x12c, float:4.2E-43)
            r2 = 0
            r3 = 2
            I.R0 r0 = I.C1251m.f(r1, r2, r0, r3)
            p446w0.C6440k4.f79332b = r0
            return
    }

    public static final void a(H0.h r9, p506z0.InterfaceC6988n r10, int r11) {
            r0 = 1033612924(0x3d9bae7c, float:0.0760164)
            z0.q r7 = r10.i(r0)
            r10 = r11 & 19
            r0 = 1
            r1 = 18
            r2 = 0
            if (r10 == r1) goto L11
            r10 = r0
            goto L12
        L11:
            r10 = r2
        L12:
            r1 = r11 & 1
            boolean r10 = r7.s(r1, r10)
            if (r10 == 0) goto L96
            r10 = 2132018794(0x7f14066a, float:1.9675905E38)
            java.lang.String r10 = B3.h.l(r7, r10)
            O0.e$a r1 = O0.c.a.f14351n
            S.e0 r3 = new S.e0
            r3.<init>(r1)
            O0.e r1 = O0.c.a.f14339a
            m1.a0 r1 = S.C2076l.d(r1, r2)
            int r2 = r7.K()
            z0.J0 r4 = r7.T()
            O0.i r3 = O0.h.c(r3, r7)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            r7.G()
            boolean r6 = r7.f86139S
            if (r6 == 0) goto L4c
            r7.H(r5)
            goto L4f
        L4c:
            r7.r()
        L4f:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r5, r7)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r1, r7)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            boolean r4 = r7.f86139S
            if (r4 != 0) goto L6d
            java.lang.Object r4 = r7.A()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L70
        L6d:
            F9.b.b(r2, r7, r2, r1)
        L70:
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r1, r7)
            w0.d6 r1 = p446w0.V5.a(r7)
            w0.j4 r2 = new w0.j4
            r2.<init>(r10)
            r10 = 2059851063(0x7ac6d537, float:5.1619964E35)
            H0.h r2 = H0.i.c(r10, r0, r2, r7)
            w0.i6 r3 = p446w0.c6.c(r7)
            r4 = 0
            r5 = 0
            r8 = 100663344(0x6000030, float:2.4074262E-35)
            r6 = r9
            p446w0.c6.b(r1, r2, r3, r4, r5, r6, r7, r8)
            r7.Y(r0)
            goto L9a
        L96:
            r6 = r9
            r7.I()
        L9a:
            z0.S0 r9 = r7.a0()
            if (r9 == 0) goto La7
            q0.b0 r10 = new q0.b0
            r10.<init>(r6, r11)
            r9.f85921d = r10
        La7:
            return
    }
}
