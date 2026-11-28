package I;

/* JADX INFO: renamed from: I.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1239g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I.C1250l0<java.lang.Float> f6765a = null;

    static {
            r0 = 0
            r1 = 0
            r2 = 7
            I.l0 r0 = I.C1251m.e(r1, r1, r0, r2)
            I.C1239g.f6765a = r0
            java.lang.Object r0 = I.x1.f6938a
            O1.f r0 = new O1.f
            r1 = 1053609165(0x3ecccccd, float:0.4)
            r0.<init>(r1)
            r0 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float.floatToRawIntBits(r0)
            java.lang.Float.floatToRawIntBits(r0)
            java.lang.Float.floatToRawIntBits(r0)
            java.lang.Float.floatToRawIntBits(r0)
            return
    }

    public static final p506z0.D1 a(float r8, I.E r9, java.lang.String r10, p506z0.InterfaceC6988n r11, int r12, int r13) {
            r13 = r13 & 4
            if (r13 == 0) goto L6
            java.lang.String r10 = "DpAnimation"
        L6:
            r4 = r10
            O1.f r0 = new O1.f
            r0.<init>(r8)
            I.T0 r1 = I.i1.f6770c
            int r8 = r12 << 3
            r8 = r8 & 896(0x380, float:1.256E-42)
            int r10 = r12 << 6
            r12 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r12
            r6 = r8 | r10
            r7 = 8
            r3 = 0
            r2 = r9
            r5 = r11
            z0.D1 r8 = c(r0, r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    public static final p506z0.D1 b(float r10, I.E r11, java.lang.String r12, p506z0.InterfaceC6988n r13, int r14, int r15) {
            r0 = r15 & 2
            I.l0<java.lang.Float> r1 = I.C1239g.f6765a
            if (r0 == 0) goto L7
            r11 = r1
        L7:
            r15 = r15 & 8
            if (r15 == 0) goto Ld
            java.lang.String r12 = "FloatAnimation"
        Ld:
            r6 = r12
            r12 = 1008981770(0x3c23d70a, float:0.01)
            r15 = 3
            if (r11 != r1) goto L4d
            r11 = 1144089983(0x44316d7f, float:709.7109)
            r13.P(r11)
            r11 = r14 & 896(0x380, float:1.256E-42)
            r11 = r11 ^ 384(0x180, float:5.38E-43)
            r0 = 256(0x100, float:3.59E-43)
            if (r11 <= r0) goto L28
            boolean r11 = r13.d(r12)
            if (r11 != 0) goto L2c
        L28:
            r11 = r14 & 384(0x180, float:5.38E-43)
            if (r11 != r0) goto L2e
        L2c:
            r11 = 1
            goto L2f
        L2e:
            r11 = 0
        L2f:
            java.lang.Object r0 = r13.A()
            if (r11 != 0) goto L39
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r11) goto L45
        L39:
            java.lang.Float r11 = java.lang.Float.valueOf(r12)
            r0 = 0
            I.l0 r0 = I.C1251m.e(r0, r0, r11, r15)
            r13.t(r0)
        L45:
            r11 = r0
            I.l0 r11 = (I.C1250l0) r11
            r13.J()
        L4b:
            r4 = r11
            goto L57
        L4d:
            r0 = 1144199909(0x44331ae5, float:716.4202)
            r13.P(r0)
            r13.J()
            goto L4b
        L57:
            java.lang.Float r2 = java.lang.Float.valueOf(r10)
            I.T0 r3 = I.i1.f6768a
            java.lang.Float r5 = java.lang.Float.valueOf(r12)
            r10 = r14 & 14
            int r11 = r14 << 3
            r12 = r11 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r12
            r12 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r11
            r10 = r10 | r12
            r12 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r12
            r8 = r10 | r11
            r9 = 0
            r7 = r13
            z0.D1 r10 = c(r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public static final p506z0.D1 c(java.lang.Object r14, I.S0 r15, I.E r16, java.lang.Float r17, java.lang.String r18, p506z0.InterfaceC6988n r19, int r20, int r21) {
            r0 = r16
            r1 = r19
            r2 = 1
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            r4 = r21 & 8
            r5 = 0
            if (r4 == 0) goto Le
            r4 = r5
            goto L10
        Le:
            r4 = r17
        L10:
            java.lang.Object r6 = r1.A()
            if (r6 != r3) goto L1d
            z0.C0 r6 = C4.f.h(r5)
            r1.t(r6)
        L1d:
            z0.t0 r6 = (p506z0.InterfaceC7000t0) r6
            java.lang.Object r7 = r1.A()
            if (r7 != r3) goto L2d
            I.c r7 = new I.c
            r7.<init>(r14, r15, r4)
            r1.t(r7)
        L2d:
            r10 = r7
            I.c r10 = (I.C1231c) r10
            z0.t0 r12 = C4.f.j(r5, r1)
            if (r4 == 0) goto L4e
            boolean r7 = r0 instanceof I.C1250l0
            if (r7 == 0) goto L4e
            r7 = r0
            I.l0 r7 = (I.C1250l0) r7
            T r8 = r7.f6795c
            boolean r8 = kotlin.jvm.internal.l.c(r8, r4)
            if (r8 != 0) goto L4e
            I.l0 r0 = new I.l0
            float r8 = r7.f6793a
            float r7 = r7.f6794b
            r0.<init>(r8, r7, r4)
        L4e:
            z0.t0 r11 = C4.f.j(r0, r1)
            java.lang.Object r0 = r1.A()
            r4 = 6
            if (r0 != r3) goto L61
            r0 = -1
            Pj.c r0 = Pj.k.a(r0, r4, r5)
            r1.t(r0)
        L61:
            r9 = r0
            Pj.h r9 = (Pj.h) r9
            boolean r0 = r1.C(r9)
            r5 = r20 & 14
            r5 = r5 ^ r4
            r7 = 4
            if (r5 <= r7) goto L74
            boolean r5 = r1.C(r14)
            if (r5 != 0) goto L78
        L74:
            r4 = r20 & 6
            if (r4 != r7) goto L7a
        L78:
            r4 = r2
            goto L7b
        L7a:
            r4 = 0
        L7b:
            r0 = r0 | r4
            java.lang.Object r4 = r1.A()
            if (r0 != 0) goto L84
            if (r4 != r3) goto L8c
        L84:
            Gj.m r4 = new Gj.m
            r4.<init>(r9, r2, r14)
            r1.t(r4)
        L8c:
            oi.a r4 = (p308oi.a) r4
            z0.S r14 = p506z0.V.f85954a
            r1.D(r4)
            boolean r14 = r1.C(r9)
            boolean r0 = r1.C(r10)
            r14 = r14 | r0
            boolean r0 = r1.O(r11)
            r14 = r14 | r0
            boolean r0 = r1.O(r12)
            r14 = r14 | r0
            java.lang.Object r0 = r1.A()
            if (r14 != 0) goto Lae
            if (r0 != r3) goto Lb8
        Lae:
            I.f r8 = new I.f
            r13 = 0
            r8.<init>(r9, r10, r11, r12, r13)
            r1.t(r8)
            r0 = r8
        Lb8:
            oi.p r0 = (p308oi.p) r0
            p506z0.V.g(r9, r0, r1)
            java.lang.Object r14 = r6.getValue()
            z0.D1 r14 = (p506z0.D1) r14
            if (r14 != 0) goto Lc7
            I.n<T, V extends I.s> r14 = r10.f6717c
        Lc7:
            return r14
    }
}
