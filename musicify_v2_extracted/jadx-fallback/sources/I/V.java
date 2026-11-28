package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V {
    public static final I.O.a a(I.O r9, float r10, float r11, I.M r12, java.lang.String r13, p506z0.InterfaceC6988n r14, int r15, int r16) {
            r1 = r16 & 8
            if (r1 == 0) goto L6
            java.lang.String r13 = "FloatAnimation"
        L6:
            r5 = r13
            java.lang.Float r1 = java.lang.Float.valueOf(r10)
            java.lang.Float r2 = java.lang.Float.valueOf(r11)
            I.T0 r3 = I.i1.f6768a
            r10 = r15 & 1022(0x3fe, float:1.432E-42)
            int r11 = r15 << 3
            r13 = 32768(0x8000, float:4.5918E-41)
            r10 = r10 | r13
            r13 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r13
            r7 = r10 | r11
            r8 = 0
            r0 = r9
            r4 = r12
            r6 = r14
            I.O$a r9 = b(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    public static final I.O.a b(I.O r7, java.lang.Number r8, java.lang.Number r9, I.T0 r10, I.M r11, java.lang.String r12, p506z0.InterfaceC6988n r13, int r14, int r15) {
            r12 = 0
            java.lang.Object r15 = r13.A()
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r15 != r0) goto L18
            I.O$a r1 = new I.O$a
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            r13.t(r1)
            r15 = r1
            goto L1c
        L18:
            r2 = r7
            r3 = r8
            r4 = r9
            r6 = r11
        L1c:
            I.O$a r15 = (I.O.a) r15
            r7 = r14 & 112(0x70, float:1.57E-43)
            r7 = r7 ^ 48
            r8 = 32
            r9 = 1
            if (r7 <= r8) goto L2d
            boolean r7 = r13.C(r3)
            if (r7 != 0) goto L31
        L2d:
            r7 = r14 & 48
            if (r7 != r8) goto L33
        L31:
            r7 = r9
            goto L34
        L33:
            r7 = r12
        L34:
            r8 = r14 & 896(0x380, float:1.256E-42)
            r8 = r8 ^ 384(0x180, float:5.38E-43)
            r10 = 256(0x100, float:3.59E-43)
            if (r8 <= r10) goto L42
            boolean r8 = r13.C(r4)
            if (r8 != 0) goto L46
        L42:
            r8 = r14 & 384(0x180, float:5.38E-43)
            if (r8 != r10) goto L48
        L46:
            r8 = r9
            goto L49
        L48:
            r8 = r12
        L49:
            r7 = r7 | r8
            r8 = 57344(0xe000, float:8.0356E-41)
            r8 = r8 & r14
            r8 = r8 ^ 24576(0x6000, float:3.4438E-41)
            r10 = 16384(0x4000, float:2.2959E-41)
            if (r8 <= r10) goto L5a
            boolean r8 = r13.C(r6)
            if (r8 != 0) goto L60
        L5a:
            r8 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r8 != r10) goto L5f
            goto L60
        L5f:
            r9 = r12
        L60:
            r7 = r7 | r9
            java.lang.Object r8 = r13.A()
            if (r7 != 0) goto L69
            if (r8 != r0) goto L71
        L69:
            I.S r8 = new I.S
            r8.<init>(r3, r15, r4, r6)
            r13.t(r8)
        L71:
            oi.a r8 = (p308oi.a) r8
            z0.S r7 = p506z0.V.f85954a
            r13.D(r8)
            boolean r7 = r13.C(r2)
            java.lang.Object r8 = r13.A()
            if (r7 != 0) goto L84
            if (r8 != r0) goto L8c
        L84:
            I.T r8 = new I.T
            r8.<init>(r2, r12, r15)
            r13.t(r8)
        L8c:
            oi.l r8 = (p308oi.l) r8
            p506z0.V.c(r15, r8, r13)
            return r15
    }

    public static final I.O c(java.lang.String r0, p506z0.InterfaceC6988n r1, int r2) {
            java.lang.Object r0 = r1.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r2) goto L10
            I.O r0 = new I.O
            r0.<init>()
            r1.t(r0)
        L10:
            I.O r0 = (I.O) r0
            r2 = 0
            r0.a(r1, r2)
            return r0
    }
}
