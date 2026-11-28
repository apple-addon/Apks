package p439vc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k {
    @p020ai.InterfaceC2824d
    public static final void a(java.util.ArrayList r8, p506z0.InterfaceC6988n r9, int r10) {
            r0 = -23940818(0xfffffffffe92b12e, float:-9.749363E37)
            z0.q r5 = r9.i(r0)
            r9 = r10 & 1
            if (r9 != 0) goto L16
            boolean r9 = r5.j()
            if (r9 != 0) goto L12
            goto L16
        L12:
            r5.I()
            goto L2a
        L16:
            X2.s$a r9 = X2.s.a.f25535a
            X2.s r9 = p135g3.B.g(r9)
            X2.s r1 = p135g3.B.c(r9)
            H0.h r4 = p439vc.c.f77603a
            r2 = 0
            r3 = 0
            r6 = 3072(0xc00, float:4.305E-42)
            r7 = 6
            p135g3.y.a(r1, r2, r3, r4, r5, r6, r7)
        L2a:
            z0.S0 r9 = r5.a0()
            if (r9 == 0) goto L37
            l0.W0 r0 = new l0.W0
            r0.<init>(r10, r8)
            r9.f85921d = r0
        L37:
            return
    }

    public static final void b(boolean r16, java.lang.String r17, java.util.ArrayList r18, java.lang.String r19, p506z0.InterfaceC6988n r20, int r21, int r22) {
            r3 = r18
            r5 = r21
            r0 = 1031744611(0x3d7f2c63, float:0.06229819)
            r1 = r20
            z0.q r13 = r1.i(r0)
            r1 = r16
            boolean r0 = r13.c(r1)
            if (r0 == 0) goto L17
            r0 = 4
            goto L18
        L17:
            r0 = 2
        L18:
            r0 = r0 | r5
            r2 = r17
            boolean r4 = r13.O(r2)
            if (r4 == 0) goto L24
            r4 = 32
            goto L26
        L24:
            r4 = 16
        L26:
            r0 = r0 | r4
            r4 = r5 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L37
            boolean r4 = r13.C(r3)
            if (r4 == 0) goto L34
            r4 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r4 = 128(0x80, float:1.8E-43)
        L36:
            r0 = r0 | r4
        L37:
            r4 = r22 & 8
            if (r4 == 0) goto L40
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r6 = r19
            goto L4e
        L40:
            r6 = r19
            boolean r7 = r13.O(r6)
            if (r7 == 0) goto L4b
            r7 = 2048(0x800, float:2.87E-42)
            goto L4d
        L4b:
            r7 = 1024(0x400, float:1.435E-42)
        L4d:
            r0 = r0 | r7
        L4e:
            r7 = r0 & 1171(0x493, float:1.641E-42)
            r8 = 1170(0x492, float:1.64E-42)
            if (r7 != r8) goto L60
            boolean r7 = r13.j()
            if (r7 != 0) goto L5b
            goto L60
        L5b:
            r13.I()
            r4 = r6
            goto L8d
        L60:
            if (r4 == 0) goto L65
            r4 = 0
            r11 = r4
            goto L66
        L65:
            r11 = r6
        L66:
            vc.j r4 = new vc.j
            r4.<init>(r11, r3)
            r6 = 1937286888(0x7378a6e8, float:1.9700239E31)
            r7 = 1
            H0.h r12 = H0.i.c(r6, r7, r4, r13)
            r4 = r0 & 14
            r6 = 1572864(0x180000, float:2.204052E-39)
            r4 = r4 | r6
            r6 = r0 & 112(0x70, float:1.57E-43)
            r4 = r4 | r6
            int r0 = r0 << 6
            r6 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r6
            r14 = r4 | r0
            r9 = 0
            r10 = 0
            r8 = 0
            r15 = 28
            r6 = r1
            r7 = r2
            p322pc.C5708l.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r4 = r11
        L8d:
            z0.S0 r7 = r13.a0()
            if (r7 == 0) goto La0
            vc.i r0 = new vc.i
            r1 = r16
            r2 = r17
            r6 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        La0:
            return
    }

    public static final void c(java.util.ArrayList r7, p506z0.InterfaceC6988n r8, int r9) {
            r0 = -1050836609(0xffffffffc15d817f, float:-13.844115)
            z0.q r5 = r8.i(r0)
            boolean r8 = r5.C(r7)
            r0 = 2
            if (r8 == 0) goto L10
            r8 = 4
            goto L11
        L10:
            r8 = r0
        L11:
            r8 = r8 | r9
            r1 = r8 & 3
            if (r1 != r0) goto L21
            boolean r0 = r5.j()
            if (r0 != 0) goto L1d
            goto L21
        L1d:
            r5.I()
            goto L67
        L21:
            r0 = 0
            if (r7 == 0) goto L41
            boolean r1 = r7.isEmpty()
            if (r1 == 0) goto L2b
            goto L41
        L2b:
            r1 = 1096159488(0x41561100, float:13.37915)
            r5.P(r1)
            H0.h r4 = p439vc.c.f77605c
            r8 = r8 & 14
            r6 = r8 | 24576(0x6000, float:3.4438E-41)
            r2 = 0
            r3 = 0
            r1 = r7
            p322pc.c0.a(r1, r2, r3, r4, r5, r6)
            r5.Y(r0)
            goto L67
        L41:
            r8 = 1095971101(0x4153311d, float:13.199491)
            r5.P(r8)
            java.util.ArrayList r1 = new java.util.ArrayList
            r8 = 8
            r1.<init>(r8)
            r2 = r0
        L4f:
            if (r2 >= r8) goto L5b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r1.add(r3)
            int r2 = r2 + 1
            goto L4f
        L5b:
            H0.h r4 = p439vc.c.f77604b
            r2 = 0
            r3 = 0
            r6 = 24576(0x6000, float:3.4438E-41)
            p322pc.c0.a(r1, r2, r3, r4, r5, r6)
            r5.Y(r0)
        L67:
            z0.S0 r8 = r5.a0()
            if (r8 == 0) goto L74
            b0.P r0 = new b0.P
            r0.<init>(r9, r7)
            r8.f85921d = r0
        L74:
            return
    }
}
