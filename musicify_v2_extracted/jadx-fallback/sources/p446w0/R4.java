package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R4 implements p308oi.q<p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit>, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.N4 f78556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.N4 f78557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p446w0.F1<p446w0.N4> f78558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f78559d;

    public R4(p446w0.N4 r1, p446w0.N4 r2, p446w0.F1<p446w0.N4> r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f78556a = r1
            r0.f78557b = r2
            r0.f78558c = r3
            r0.f78559d = r4
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit> r23, p506z0.InterfaceC6988n r24, java.lang.Integer r25) {
            r22 = this;
            r0 = r22
            r1 = r23
            oi.p r1 = (p308oi.p) r1
            r2 = r24
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            r3 = r25
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r4 = r3 & 6
            if (r4 != 0) goto L20
            boolean r4 = r2.C(r1)
            if (r4 == 0) goto L1e
            r4 = 4
            goto L1f
        L1e:
            r4 = 2
        L1f:
            r3 = r3 | r4
        L20:
            r4 = r3 & 19
            r5 = 18
            r6 = 0
            if (r4 == r5) goto L29
            r4 = 1
            goto L2a
        L29:
            r4 = r6
        L2a:
            r5 = r3 & 1
            boolean r4 = r2.s(r5, r4)
            if (r4 == 0) goto L1ac
            w0.N4 r4 = r0.f78557b
            w0.N4 r5 = r0.f78556a
            boolean r9 = kotlin.jvm.internal.l.c(r5, r4)
            y0.A r4 = p486y0.A.FastEffects
            I.E r10 = p446w0.U2.b(r4, r2)
            boolean r4 = r2.O(r5)
            w0.F1<w0.N4> r7 = r0.f78558c
            boolean r8 = r2.C(r7)
            r4 = r4 | r8
            java.lang.Object r8 = r2.A()
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != 0) goto L55
            if (r8 != r13) goto L5e
        L55:
            c9.b r8 = new c9.b
            r4 = 4
            r8.<init>(r5, r4, r7)
            r2.t(r8)
        L5e:
            r11 = r8
            oi.a r11 = (p308oi.a) r11
            java.lang.Object r4 = r2.A()
            r14 = 1065353216(0x3f800000, float:1.0)
            if (r4 != r13) goto L75
            if (r9 != 0) goto L6d
            r4 = r14
            goto L6e
        L6d:
            r4 = 0
        L6e:
            I.c r4 = I.C1235e.a(r4)
            r2.t(r4)
        L75:
            r8 = r4
            I.c r8 = (I.C1231c) r8
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r9)
            boolean r7 = r2.C(r8)
            boolean r12 = r2.c(r9)
            r7 = r7 | r12
            boolean r12 = r2.C(r10)
            r7 = r7 | r12
            boolean r12 = r2.O(r11)
            r7 = r7 | r12
            java.lang.Object r12 = r2.A()
            if (r7 != 0) goto L97
            if (r12 != r13) goto La1
        L97:
            w0.U4 r7 = new w0.U4
            r12 = 0
            r7.<init>(r8, r9, r10, r11, r12)
            r2.t(r7)
            r12 = r7
        La1:
            oi.p r12 = (p308oi.p) r12
            p506z0.V.g(r4, r12, r2)
            I.n<T, V extends I.s> r4 = r8.f6717c
            y0.A r7 = p486y0.A.FastSpatial
            I.E r7 = p446w0.U2.b(r7, r2)
            java.lang.Object r8 = r2.A()
            if (r8 != r13) goto Lc1
            if (r9 != 0) goto Lb7
            goto Lba
        Lb7:
            r14 = 1061997773(0x3f4ccccd, float:0.8)
        Lba:
            I.c r8 = I.C1235e.a(r14)
            r2.t(r8)
        Lc1:
            I.c r8 = (I.C1231c) r8
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r9)
            boolean r11 = r2.C(r8)
            boolean r12 = r2.c(r9)
            r11 = r11 | r12
            boolean r12 = r2.C(r7)
            r11 = r11 | r12
            java.lang.Object r12 = r2.A()
            r14 = 0
            if (r11 != 0) goto Lde
            if (r12 != r13) goto Le6
        Lde:
            w0.V4 r12 = new w0.V4
            r12.<init>(r8, r9, r7, r14)
            r2.t(r12)
        Le6:
            oi.p r12 = (p308oi.p) r12
            p506z0.V.g(r10, r12, r2)
            I.n<T, V extends I.s> r7 = r8.f6717c
            O0.i$a r15 = O0.i.a.f14365a
            z0.C0 r8 = r7.f6803b
            java.lang.Object r8 = r8.getValue()
            java.lang.Number r8 = (java.lang.Number) r8
            float r16 = r8.floatValue()
            z0.C0 r7 = r7.f6803b
            java.lang.Object r7 = r7.getValue()
            java.lang.Number r7 = (java.lang.Number) r7
            float r17 = r7.floatValue()
            z0.C0 r4 = r4.f6803b
            java.lang.Object r4 = r4.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            float r18 = r4.floatValue()
            r20 = 0
            r21 = 131064(0x1fff8, float:1.8366E-40)
            r19 = 0
            O0.i r4 = V0.L.b(r15, r16, r17, r18, r19, r20, r21)
            boolean r7 = r2.c(r9)
            boolean r8 = r2.O(r5)
            r7 = r7 | r8
            java.lang.String r0 = r0.f78559d
            boolean r8 = r2.O(r0)
            r7 = r7 | r8
            java.lang.Object r8 = r2.A()
            if (r7 != 0) goto L136
            if (r8 != r13) goto L13e
        L136:
            w0.Q4 r8 = new w0.Q4
            r8.<init>(r9, r0, r5)
            r2.t(r8)
        L13e:
            oi.l r8 = (p308oi.l) r8
            O0.i r0 = p447w1.v.b(r4, r6, r8)
            O0.e r4 = O0.c.a.f14339a
            m1.a0 r4 = S.C2076l.d(r4, r6)
            int r5 = r2.K()
            z0.J0 r6 = r2.q()
            O0.i r0 = O0.h.c(r0, r2)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r8 = r2.k()
            if (r8 == 0) goto L1a8
            r2.G()
            boolean r8 = r2.g()
            if (r8 == 0) goto L170
            r2.H(r7)
            goto L173
        L170:
            r2.r()
        L173:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r7, r2)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r4, r2)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            boolean r6 = r2.g()
            if (r6 != 0) goto L193
            java.lang.Object r6 = r2.A()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 != 0) goto L196
        L193:
            F9.f.d(r5, r2, r5, r4)
        L196:
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r4, r2)
            r0 = r3 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.invoke(r2, r0)
            r2.u()
            goto L1af
        L1a8:
            Nj.K.g()
            throw r14
        L1ac:
            r2.I()
        L1af:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
