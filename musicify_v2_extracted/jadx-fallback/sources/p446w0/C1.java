package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1 {
    public static final void a(O0.i r16, float r17, long r18, p506z0.InterfaceC6988n r20, int r21, int r22) {
            r5 = r21
            r0 = 2
            r1 = 4
            r2 = 75144485(0x47a9d25, float:2.9459516E-36)
            r3 = r20
            z0.q r2 = r3.i(r2)
            r3 = 1
            r4 = r22 & 1
            if (r4 == 0) goto L18
            r6 = r5 | 6
            r7 = r6
            r6 = r16
            goto L2c
        L18:
            r6 = r5 & 6
            if (r6 != 0) goto L29
            r6 = r16
            boolean r7 = r2.O(r6)
            if (r7 == 0) goto L26
            r7 = r1
            goto L27
        L26:
            r7 = r0
        L27:
            r7 = r7 | r5
            goto L2c
        L29:
            r6 = r16
            r7 = r5
        L2c:
            r0 = r22 & 2
            r8 = 32
            if (r0 == 0) goto L37
            r7 = r7 | 48
        L34:
            r9 = r17
            goto L48
        L37:
            r9 = r5 & 48
            if (r9 != 0) goto L34
            r9 = r17
            boolean r10 = r2.d(r9)
            if (r10 == 0) goto L45
            r10 = r8
            goto L47
        L45:
            r10 = 16
        L47:
            r7 = r7 | r10
        L48:
            r10 = r5 & 384(0x180, float:5.38E-43)
            r11 = 256(0x100, float:3.59E-43)
            if (r10 != 0) goto L60
            r10 = r22 & 4
            r12 = r18
            if (r10 != 0) goto L5c
            boolean r10 = r2.f(r12)
            if (r10 == 0) goto L5c
            r10 = r11
            goto L5e
        L5c:
            r10 = 128(0x80, float:1.8E-43)
        L5e:
            r7 = r7 | r10
            goto L62
        L60:
            r12 = r18
        L62:
            r10 = r7 & 147(0x93, float:2.06E-43)
            r14 = 146(0x92, float:2.05E-43)
            r15 = 0
            if (r10 == r14) goto L6b
            r10 = r3
            goto L6c
        L6b:
            r10 = r15
        L6c:
            r14 = r7 & 1
            boolean r10 = r2.s(r14, r10)
            if (r10 == 0) goto Lea
            r2.z0()
            r10 = r5 & 1
            if (r10 == 0) goto L8d
            boolean r10 = r2.g0()
            if (r10 == 0) goto L82
            goto L8d
        L82:
            r2.I()
            r0 = r22 & 4
            if (r0 == 0) goto L8b
            r7 = r7 & (-897(0xfffffffffffffc7f, float:NaN))
        L8b:
            r4 = r6
            goto La7
        L8d:
            if (r4 == 0) goto L92
            O0.i$a r4 = O0.i.a.f14365a
            goto L93
        L92:
            r4 = r6
        L93:
            if (r0 == 0) goto L98
            float r0 = p446w0.C6541z1.f80028a
            r9 = r0
        L98:
            r0 = r22 & 4
            if (r0 == 0) goto La7
            float r0 = p446w0.C6541z1.f80028a
            y0.m r0 = p486y0.C6896p.f84676a
            long r0 = p446w0.C6478q0.e(r0, r2)
            r7 = r7 & (-897(0xfffffffffffffc7f, float:NaN))
            r12 = r0
        La7:
            r2.Z()
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.e(r4, r0)
            O0.i r0 = S.C2062f1.f(r0, r9)
            r1 = r7 & 112(0x70, float:1.57E-43)
            if (r1 != r8) goto Lba
            r1 = r3
            goto Lbb
        Lba:
            r1 = r15
        Lbb:
            r6 = r7 & 896(0x380, float:1.256E-42)
            r6 = r6 ^ 384(0x180, float:5.38E-43)
            if (r6 <= r11) goto Lc7
            boolean r6 = r2.f(r12)
            if (r6 != 0) goto Lcd
        Lc7:
            r6 = r7 & 384(0x180, float:5.38E-43)
            if (r6 != r11) goto Lcc
            goto Lcd
        Lcc:
            r3 = r15
        Lcd:
            r1 = r1 | r3
            java.lang.Object r3 = r2.A()
            if (r1 != 0) goto Ld8
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r1) goto Le0
        Ld8:
            w0.A1 r3 = new w0.A1
            r3.<init>(r12, r9)
            r2.t(r3)
        Le0:
            oi.l r3 = (p308oi.l) r3
            H1.n.c(r0, r3, r2, r15)
            r1 = r4
        Le6:
            r0 = r2
            r2 = r9
            r3 = r12
            goto Lef
        Lea:
            r2.I()
            r1 = r6
            goto Le6
        Lef:
            z0.S0 r7 = r0.a0()
            if (r7 == 0) goto Lfe
            w0.B1 r0 = new w0.B1
            r6 = r22
            r0.<init>(r1, r2, r3, r5, r6)
            r7.f85921d = r0
        Lfe:
            return
    }
}
