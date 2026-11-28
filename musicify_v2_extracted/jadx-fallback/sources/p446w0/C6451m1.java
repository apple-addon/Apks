package p446w0;

/* JADX INFO: renamed from: w0.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6451m1 implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p466x0.M f79384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p466x0.P f79385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Long f79386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Long f79387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Long, kotlin.Unit> f79388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p466x0.L f79389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p446w0.H0 f79390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p446w0.Z3 f79391h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p446w0.F0 f79392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ java.util.List<p447w1.C6552g> f79393k;

    public C6451m1(p466x0.M r1, p466x0.P r2, java.lang.Long r3, java.lang.Long r4, p308oi.l<? super java.lang.Long, kotlin.Unit> r5, p466x0.L r6, p446w0.H0 r7, p446w0.Z3 r8, p446w0.F0 r9, java.util.List<p447w1.C6552g> r10) {
            r0 = this;
            r0.<init>()
            r0.f79384a = r1
            r0.f79385b = r2
            r0.f79386c = r3
            r0.f79387d = r4
            r0.f79388e = r5
            r0.f79389f = r6
            r0.f79390g = r7
            r0.f79391h = r8
            r0.f79392j = r9
            r0.f79393k = r10
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r31, java.lang.Integer r32, p506z0.InterfaceC6988n r33, java.lang.Integer r34) {
            r30 = this;
            r0 = r30
            r1 = r31
            U.d r1 = (U.InterfaceC2404d) r1
            r2 = r32
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r14 = r33
            z0.n r14 = (p506z0.InterfaceC6988n) r14
            r3 = r34
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r4 = r3 & 6
            if (r4 != 0) goto L29
            boolean r4 = r14.O(r1)
            if (r4 == 0) goto L26
            r4 = 4
            goto L27
        L26:
            r4 = 2
        L27:
            r4 = r4 | r3
            goto L2a
        L29:
            r4 = r3
        L2a:
            r5 = 48
            r3 = r3 & r5
            if (r3 != 0) goto L3b
            boolean r3 = r14.e(r2)
            if (r3 == 0) goto L38
            r3 = 32
            goto L3a
        L38:
            r3 = 16
        L3a:
            r4 = r4 | r3
        L3b:
            r3 = r4 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            r8 = 0
            r9 = 1
            if (r3 == r7) goto L45
            r3 = r9
            goto L46
        L45:
            r3 = r8
        L46:
            r4 = r4 & r9
            boolean r3 = r14.s(r4, r3)
            if (r3 == 0) goto L1bd
            x0.M r3 = r0.f79384a
            x0.P r4 = r0.f79385b
            x0.P r17 = r3.j(r4, r2)
            O0.i r1 = r1.d()
            S.e$l r2 = S.C2057e.f18733c
            O0.e$a r3 = O0.c.a.f14350m
            S.z r2 = S.C2099x.a(r2, r3, r14, r8)
            int r3 = r14.K()
            z0.J0 r4 = r14.q()
            O0.i r1 = O0.h.c(r1, r14)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r10 = r14.k()
            if (r10 == 0) goto L1b7
            r14.G()
            boolean r10 = r14.g()
            if (r10 == 0) goto L87
            r14.H(r7)
            goto L8a
        L87:
            r14.r()
        L8a:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r7, r14)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r2, r14)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            boolean r4 = r14.g()
            if (r4 != 0) goto Laa
            java.lang.Object r4 = r14.A()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.l.c(r4, r7)
            if (r4 != 0) goto Lad
        Laa:
            F9.f.d(r3, r14, r3, r2)
        Lad:
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r2, r14)
            y0.V r1 = p486y0.C6894n.f84663v
            z1.X r1 = p446w0.o6.a(r1, r14)
            w0.l1 r15 = new w0.l1
            java.util.List<w1.g> r2 = r0.f79393k
            w0.F0 r12 = r0.f79392j
            w0.H0 r10 = r0.f79390g
            x0.M r3 = r0.f79384a
            r19 = r2
            r18 = r3
            r16 = r10
            r20 = r12
            r15.<init>(r16, r17, r18, r19, r20)
            r3 = r17
            r2 = r18
            r4 = -577031469(0xffffffffdd9b32d3, float:-1.3979041E18)
            H0.h r4 = H0.i.c(r4, r9, r15, r14)
            p446w0.S5.a(r1, r4, r14, r5)
            java.lang.Long r7 = r0.f79386c
            r1 = r8
            java.lang.Long r8 = r0.f79387d
            if (r7 == 0) goto L18b
            if (r8 == 0) goto L18b
            r4 = 185956701(0xb15795d, float:2.878766E-32)
            r14.P(r4)
            boolean r4 = r14.O(r7)
            boolean r5 = r14.O(r8)
            r4 = r4 | r5
            java.lang.Object r5 = r14.A()
            if (r4 != 0) goto L106
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r4) goto Lfe
            goto L106
        Lfe:
            r18 = r2
            r11 = r5
            r5 = r7
            r20 = r12
            goto L184
        L106:
            long r4 = r7.longValue()
            x0.L r4 = r2.b(r4)
            r5 = r7
            r31 = 32
            long r6 = r8.longValue()
            x0.L r6 = r2.b(r6)
            r32 = r9
            long r9 = r3.f82557f
            r20 = r12
            r33 = 0
            long r11 = r4.f82545d
            int r7 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            r18 = r2
            if (r7 > 0) goto L17f
            long r1 = r6.f82545d
            r21 = r1
            long r1 = r3.f82556e
            int r7 = (r21 > r1 ? 1 : (r21 == r1 ? 0 : -1))
            if (r7 >= 0) goto L134
            goto L17f
        L134:
            int r1 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r1 < 0) goto L13b
            r28 = r32
            goto L13d
        L13b:
            r28 = 0
        L13d:
            int r1 = (r21 > r9 ? 1 : (r21 == r9 ? 0 : -1))
            if (r1 > 0) goto L144
            r29 = r32
            goto L146
        L144:
            r29 = 0
        L146:
            int r1 = r3.f82555d
            if (r28 == 0) goto L150
            int r2 = r4.f82544c
            int r2 = r2 + r1
            int r2 = r2 + (-1)
            goto L151
        L150:
            r2 = r1
        L151:
            if (r29 == 0) goto L159
            int r4 = r6.f82544c
        L155:
            int r1 = r1 + r4
            int r1 = r1 + (-1)
            goto L15c
        L159:
            int r4 = r3.f82554c
            goto L155
        L15c:
            int r4 = r2 % 7
            int r2 = r2 / 7
            long r6 = (long) r4
            long r6 = r6 << r31
            long r9 = (long) r2
            r11 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r9 = r9 & r11
            long r24 = r6 | r9
            int r2 = r1 % 7
            int r1 = r1 / 7
            long r6 = (long) r2
            long r6 = r6 << r31
            long r1 = (long) r1
            long r1 = r1 & r11
            long r26 = r6 | r1
            w0.a4 r23 = new w0.a4
            r23.<init>(r24, r26, r28, r29)
            r11 = r23
            goto L181
        L17f:
            r11 = r33
        L181:
            r14.t(r11)
        L184:
            w0.a4 r11 = (p446w0.C6370a4) r11
            r14.J()
            r9 = r11
            goto L19d
        L18b:
            r18 = r2
            r5 = r7
            r20 = r12
            r33 = 0
            r1 = 186488258(0xb1d95c2, float:3.0349765E-32)
            r14.P(r1)
            r14.J()
            r9 = r33
        L19d:
            x0.L r1 = r0.f79389f
            long r1 = r1.f82545d
            r4 = r18
            java.util.Locale r13 = r4.f82546a
            w0.Z3 r11 = r0.f79391h
            r15 = 0
            oi.l<java.lang.Long, kotlin.Unit> r4 = r0.f79388e
            r7 = r5
            r10 = r16
            r12 = r20
            r5 = r1
            p446w0.U0.f(r3, r4, r5, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r14.u()
            goto L1c0
        L1b7:
            r33 = 0
            Nj.K.g()
            throw r33
        L1bd:
            r14.I()
        L1c0:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
