package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H {
    public static final p311p0.D a(p311p0.d0 r5, p311p0.InterfaceC5629l r6) {
            p0.n r0 = r5.a()
            p0.n r1 = p311p0.EnumC5631n.CROSSED
            r2 = 1
            r3 = 0
            if (r0 != r1) goto Lc
            r0 = r2
            goto Ld
        Lc:
            r0 = r3
        Ld:
            p0.D r1 = new p0.D
            p0.B r5 = r5.f67589c
            p0.D$a r4 = c(r5, r0, r2, r2, r6)
            p0.D$a r5 = c(r5, r0, r3, r2, r6)
            r1.<init>(r4, r5, r0)
            return r1
    }

    public static final p0.D.a b(p311p0.d0 r10, p311p0.B r11, p0.D.a r12) {
            boolean r0 = r10.f67587a
            if (r0 == 0) goto L8
            int r1 = r11.f67491a
        L6:
            r4 = r1
            goto Lb
        L8:
            int r1 = r11.f67492b
            goto L6
        Lb:
            r11.getClass()
            ai.m r1 = p020ai.m.NONE
            p0.F r2 = new p0.F
            r2.<init>(r11, r4)
            ai.k r7 = p020ai.l.a(r1, r2)
            int r8 = r11.f67491a
            int r9 = r11.f67492b
            if (r0 == 0) goto L21
            r5 = r9
            goto L22
        L21:
            r5 = r8
        L22:
            p0.G r2 = new p0.G
            r6 = r10
            r3 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            ai.k r10 = p020ai.l.a(r1, r2)
            long r1 = r12.f67502c
            r5 = 1
            int r11 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r11 == 0) goto L3c
            java.lang.Object r10 = r10.getValue()
            p0.D$a r10 = (p0.D.a) r10
            return r10
        L3c:
            int r11 = r3.f67493c
            if (r4 != r11) goto L41
            return r12
        L41:
            z1.Q r1 = r3.f67494d
            z1.s r2 = r1.f86314b
            int r2 = r2.d(r11)
            java.lang.Object r5 = r7.getValue()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            if (r5 == r2) goto L5c
            java.lang.Object r10 = r10.getValue()
            p0.D$a r10 = (p0.D.a) r10
            return r10
        L5c:
            int r12 = r12.f67501b
            long r1 = r1.k(r12)
            r5 = -1
            if (r11 != r5) goto L66
            goto L84
        L66:
            if (r4 != r11) goto L69
            goto La4
        L69:
            if (r8 >= r9) goto L6e
            p0.n r5 = p311p0.EnumC5631n.NOT_CROSSED
            goto L75
        L6e:
            if (r8 <= r9) goto L73
            p0.n r5 = p311p0.EnumC5631n.CROSSED
            goto L75
        L73:
            p0.n r5 = p311p0.EnumC5631n.COLLAPSED
        L75:
            p0.n r6 = p311p0.EnumC5631n.CROSSED
            if (r5 != r6) goto L7b
            r5 = 1
            goto L7c
        L7b:
            r5 = 0
        L7c:
            r0 = r0 ^ r5
            if (r0 == 0) goto L82
            if (r4 >= r11) goto La4
            goto L84
        L82:
            if (r4 <= r11) goto La4
        L84:
            int r11 = p507z1.W.f86328c
            r11 = 32
            long r5 = r1 >> r11
            int r11 = (int) r5
            if (r12 == r11) goto L9d
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r1 & r5
            int r11 = (int) r0
            if (r12 != r11) goto L98
            goto L9d
        L98:
            p0.D$a r10 = r3.a(r4)
            return r10
        L9d:
            java.lang.Object r10 = r10.getValue()
            p0.D$a r10 = (p0.D.a) r10
            return r10
        La4:
            p0.D$a r10 = r3.a(r4)
            return r10
    }

    public static final p0.D.a c(p311p0.B r2, boolean r3, boolean r4, int r5, p311p0.InterfaceC5629l r6) {
            if (r4 == 0) goto L5
            int r0 = r2.f67491a
            goto L7
        L5:
            int r0 = r2.f67492b
        L7:
            r2.getClass()
            r1 = 1
            if (r5 == r1) goto L12
            p0.D$a r2 = r2.a(r0)
            return r2
        L12:
            long r5 = r6.a(r2, r0)
            r3 = r3 ^ r4
            if (r3 == 0) goto L21
            int r3 = p507z1.W.f86328c
            r3 = 32
            long r3 = r5 >> r3
        L1f:
            int r3 = (int) r3
            goto L2a
        L21:
            int r3 = p507z1.W.f86328c
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            goto L1f
        L2a:
            p0.D$a r2 = r2.a(r3)
            return r2
    }

    public static final p0.D.a d(p0.D.a r2, p311p0.B r3, int r4) {
            z1.Q r3 = r3.f67494d
            K1.g r3 = r3.a(r4)
            long r0 = r2.f67502c
            p0.D$a r2 = new p0.D$a
            r2.<init>(r3, r4, r0)
            return r2
    }

    public static final p311p0.D e(p311p0.D r9, p311p0.d0 r10) {
            r0 = 0
            r1 = 1
            p0.B r2 = r10.f67589c
            if (r9 != 0) goto L8
        L6:
            r3 = r1
            goto L45
        L8:
            p0.D$a r3 = r9.f67497a
            long r4 = r3.f67502c
            p0.D$a r6 = r9.f67498b
            long r7 = r6.f67502c
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 != 0) goto L1d
            int r3 = r3.f67501b
            int r4 = r6.f67501b
            if (r3 != r4) goto L1b
            goto L6
        L1b:
            r3 = r0
            goto L45
        L1d:
            boolean r4 = r9.f67499c
            if (r4 == 0) goto L23
            r5 = r3
            goto L24
        L23:
            r5 = r6
        L24:
            int r5 = r5.f67501b
            if (r5 == 0) goto L29
        L28:
            goto L1b
        L29:
            if (r4 == 0) goto L2c
            r3 = r6
        L2c:
            z1.Q r4 = r2.f67494d
            z1.P r4 = r4.f86313a
            z1.c r4 = r4.f86303a
            java.lang.String r4 = r4.f86347b
            int r4 = r4.length()
            int r3 = r3.f67501b
            if (r4 == r3) goto L3d
            goto L28
        L3d:
            kotlin.jvm.internal.B r3 = new kotlin.jvm.internal.B
            r3.<init>()
            r3.f62965a = r1
            goto L6
        L45:
            if (r3 != 0) goto L49
            goto Ldb
        L49:
            z1.Q r3 = r2.f67494d
            z1.P r3 = r3.f86313a
            z1.c r3 = r3.f86303a
            java.lang.String r3 = r3.f86347b
            p0.D r4 = r10.f67588b
            if (r4 == 0) goto Ldb
            int r3 = r3.length()
            if (r3 != 0) goto L5d
            r3 = r1
            goto L5e
        L5d:
            r3 = r0
        L5e:
            if (r3 == 0) goto L62
            goto Ldb
        L62:
            z1.Q r3 = r2.f67494d
            z1.P r3 = r3.f86313a
            z1.c r3 = r3.f86303a
            java.lang.String r3 = r3.f86347b
            int r5 = r3.length()
            r6 = 2
            r7 = 0
            boolean r10 = r10.f67587a
            int r8 = r2.f67491a
            if (r8 != 0) goto L92
            int r3 = Fi.i.g(r0, r3)
            if (r10 == 0) goto L87
            p0.D$a r10 = r9.f67497a
            p0.D$a r10 = d(r10, r2, r3)
            p0.D r9 = p311p0.D.a(r9, r10, r7, r1, r6)
            return r9
        L87:
            p0.D$a r10 = r9.f67498b
            p0.D$a r10 = d(r10, r2, r3)
            p0.D r9 = p311p0.D.a(r9, r7, r10, r0, r1)
            return r9
        L92:
            if (r8 != r5) goto Lb0
            int r3 = Fi.i.h(r5, r3)
            if (r10 == 0) goto La5
            p0.D$a r10 = r9.f67497a
            p0.D$a r10 = d(r10, r2, r3)
            p0.D r9 = p311p0.D.a(r9, r10, r7, r0, r6)
            return r9
        La5:
            p0.D$a r10 = r9.f67498b
            p0.D$a r10 = d(r10, r2, r3)
            p0.D r9 = p311p0.D.a(r9, r7, r10, r1, r1)
            return r9
        Lb0:
            if (r4 == 0) goto Lb7
            boolean r4 = r4.f67499c
            if (r4 != r1) goto Lb7
            r0 = r1
        Lb7:
            r4 = r10 ^ r0
            if (r4 == 0) goto Lc0
            int r3 = Fi.i.h(r8, r3)
            goto Lc4
        Lc0:
            int r3 = Fi.i.g(r8, r3)
        Lc4:
            if (r10 == 0) goto Ld1
            p0.D$a r10 = r9.f67497a
            p0.D$a r10 = d(r10, r2, r3)
            p0.D r9 = p311p0.D.a(r9, r10, r7, r0, r6)
            return r9
        Ld1:
            p0.D$a r10 = r9.f67498b
            p0.D$a r10 = d(r10, r2, r3)
            p0.D r9 = p311p0.D.a(r9, r7, r10, r0, r1)
        Ldb:
            return r9
    }
}
