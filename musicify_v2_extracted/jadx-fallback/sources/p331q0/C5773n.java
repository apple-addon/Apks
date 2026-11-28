package p331q0;

/* JADX INFO: renamed from: q0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5773n {
    public static final void a(p308oi.a r25, O0.i r26, R6.b r27, V0.f0 r28, p331q0.C5794y r29, S.R0 r30, H0.h r31, p506z0.InterfaceC6988n r32, int r33) {
            r2 = r26
            r3 = r27
            r0 = r29
            r1 = r30
            r4 = -1084573925(0xffffffffbf5ab71b, float:-0.85435647)
            r6 = r32
            z0.q r9 = r6.i(r4)
            r10 = r25
            boolean r4 = r9.C(r10)
            if (r4 == 0) goto L1b
            r4 = 4
            goto L1c
        L1b:
            r4 = 2
        L1c:
            r4 = r33 | r4
            boolean r7 = r9.O(r2)
            if (r7 == 0) goto L27
            r7 = 32
            goto L29
        L27:
            r7 = 16
        L29:
            r4 = r4 | r7
            r11 = 1
            boolean r7 = r9.c(r11)
            if (r7 == 0) goto L34
            r7 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r7 = 128(0x80, float:1.8E-43)
        L36:
            r4 = r4 | r7
            r7 = 0
            boolean r12 = r9.O(r7)
            if (r12 == 0) goto L41
            r12 = 2048(0x800, float:2.87E-42)
            goto L43
        L41:
            r12 = 1024(0x400, float:1.435E-42)
        L43:
            r4 = r4 | r12
            boolean r12 = r9.O(r3)
            if (r12 == 0) goto L4d
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L4f
        L4d:
            r12 = 8192(0x2000, float:1.148E-41)
        L4f:
            r4 = r4 | r12
            r12 = r28
            boolean r13 = r9.O(r12)
            if (r13 == 0) goto L5b
            r13 = 131072(0x20000, float:1.83671E-40)
            goto L5d
        L5b:
            r13 = 65536(0x10000, float:9.1835E-41)
        L5d:
            r4 = r4 | r13
            boolean r13 = r9.O(r7)
            if (r13 == 0) goto L67
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto L69
        L67:
            r13 = 524288(0x80000, float:7.34684E-40)
        L69:
            r4 = r4 | r13
            boolean r13 = r9.O(r0)
            if (r13 == 0) goto L73
            r13 = 8388608(0x800000, float:1.1754944E-38)
            goto L75
        L73:
            r13 = 4194304(0x400000, float:5.877472E-39)
        L75:
            r4 = r4 | r13
            boolean r13 = r9.O(r1)
            if (r13 == 0) goto L7f
            r13 = 67108864(0x4000000, float:1.5046328E-36)
            goto L81
        L7f:
            r13 = 33554432(0x2000000, float:9.403955E-38)
        L81:
            r13 = r13 | r4
            r4 = 306783379(0x12492493, float:6.34695E-28)
            r4 = r4 & r13
            r14 = 306783378(0x12492492, float:6.3469493E-28)
            r15 = 0
            if (r4 == r14) goto L8e
            r4 = r11
            goto L8f
        L8e:
            r4 = r15
        L8f:
            r14 = r13 & 1
            boolean r4 = r9.s(r14, r4)
            if (r4 == 0) goto L244
            r9.z0()
            r4 = r33 & 1
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 == 0) goto Laa
            boolean r4 = r9.g0()
            if (r4 == 0) goto La7
            goto Laa
        La7:
            r9.I()
        Laa:
            r9.Z()
            r4 = 497721888(0x1daaa220, float:4.516626E-21)
            r9.P(r4)
            java.lang.Object r4 = r9.A()
            if (r4 != r14) goto Lbd
            Q.l r4 = J3.C1344j.c(r9)
        Lbd:
            Q.k r4 = (Q.k) r4
            r9.Y(r15)
            int r8 = r13 >> 6
            r0.getClass()
            r11 = -2133647540(0xffffffff80d31f4c, float:-1.9388517E-38)
            r9.P(r11)
            V0.y r11 = new V0.y
            long r5 = r0.f69340b
            r11.<init>(r5)
            z0.t0 r11 = C4.f.j(r11, r9)
            r9.J()
            java.lang.Object r5 = r9.A()
            if (r5 != r14) goto Lea
            Aa.g r5 = new Aa.g
            r6 = 7
            r5.<init>(r6)
            r9.t(r5)
        Lea:
            oi.l r5 = (p308oi.l) r5
            O0.i r19 = p447w1.v.b(r2, r15, r5)
            r5 = -655254499(0xffffffffd8f19c1d, float:-2.1252224E15)
            r9.P(r5)
            V0.y r5 = new V0.y
            r20 = r8
            long r7 = r0.f69339a
            r5.<init>(r7)
            z0.t0 r5 = C4.f.j(r5, r9)
            r9.J()
            java.lang.Object r5 = r5.getValue()
            V0.y r5 = (V0.C2558y) r5
            long r7 = r5.f23313a
            java.lang.Object r5 = r11.getValue()
            V0.y r5 = (V0.C2558y) r5
            r21 = r7
            long r6 = r5.f23313a
            r5 = 1065353216(0x3f800000, float:1.0)
            long r23 = V0.C2558y.b(r6, r5)
            if (r3 != 0) goto L12f
            r5 = 498128545(0x1db0d6a1, float:4.6808733E-21)
            r9.P(r5)
            r9.Y(r15)
            r15 = r4
            r2 = r20
            r7 = 0
            goto L203
        L12f:
            r5 = 1401541984(0x5389d560, float:1.1839807E12)
            r9.P(r5)
            r5 = -1588756907(0xffffffffa14d7e55, float:-6.96239E-19)
            r9.P(r5)
            java.lang.Object r5 = r9.A()
            if (r5 != r14) goto L149
            M0.q r5 = new M0.q
            r5.<init>()
            r9.t(r5)
        L149:
            M0.q r5 = (M0.q) r5
            boolean r6 = r9.O(r4)
            java.lang.Object r7 = r9.A()
            if (r6 != 0) goto L157
            if (r7 != r14) goto L160
        L157:
            q0.z r7 = new q0.z
            r6 = 0
            r7.<init>(r4, r5, r6)
            r9.t(r7)
        L160:
            oi.p r7 = (p308oi.p) r7
            p506z0.V.g(r4, r7, r9)
            java.lang.Object r5 = p042bi.v.m0(r5)
            r7 = r5
            Q.j r7 = (Q.j) r7
            boolean r5 = r7 instanceof Q.m.b
            if (r5 == 0) goto L171
            goto L178
        L171:
            boolean r5 = r7 instanceof Q.g
            if (r5 == 0) goto L176
            goto L178
        L176:
            boolean r5 = r7 instanceof Q.d
        L178:
            java.lang.Object r5 = r9.A()
            if (r5 != r14) goto L191
            I.c r5 = new I.c
            O1.f r8 = new O1.f
            r6 = 0
            r8.<init>(r6)
            I.T0 r15 = I.i1.f6770c
            r6 = 12
            r0 = 0
            r5.<init>(r8, r15, r0, r6)
            r9.t(r5)
        L191:
            I.c r5 = (I.C1231c) r5
            O1.f r0 = new O1.f
            r6 = 0
            r0.<init>(r6)
            boolean r8 = r9.C(r5)
            boolean r15 = r9.d(r6)
            r8 = r8 | r15
            r15 = r20 & 14
            r15 = r15 ^ 6
            r6 = 4
            if (r15 <= r6) goto L1b0
            r15 = 1
            boolean r18 = r9.c(r15)
            if (r18 != 0) goto L1b4
        L1b0:
            r15 = r20 & 6
            if (r15 != r6) goto L1b6
        L1b4:
            r6 = 1
            goto L1b7
        L1b6:
            r6 = 0
        L1b7:
            r6 = r6 | r8
            r8 = r20
            r15 = r8 & 896(0x380, float:1.256E-42)
            r15 = r15 ^ 384(0x180, float:5.38E-43)
            r2 = 256(0x100, float:3.59E-43)
            if (r15 <= r2) goto L1c8
            boolean r15 = r9.O(r3)
            if (r15 != 0) goto L1cc
        L1c8:
            r15 = r8 & 384(0x180, float:5.38E-43)
            if (r15 != r2) goto L1ce
        L1cc:
            r2 = 1
            goto L1cf
        L1ce:
            r2 = 0
        L1cf:
            r2 = r2 | r6
            boolean r6 = r9.C(r7)
            r2 = r2 | r6
            java.lang.Object r6 = r9.A()
            if (r2 != 0) goto L1e2
            if (r6 != r14) goto L1de
            goto L1e2
        L1de:
            r15 = r4
            r4 = r5
            r2 = r8
            goto L1f5
        L1e2:
            q0.A r3 = new q0.A
            r20 = r8
            r8 = 0
            r6 = r27
            r15 = r4
            r4 = r5
            r2 = r20
            r5 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            r9.t(r3)
            r6 = r3
        L1f5:
            oi.p r6 = (p308oi.p) r6
            p506z0.V.g(r0, r6, r9)
            I.n<T, V extends I.s> r7 = r4.f6717c
            r9.J()
            r0 = 0
            r9.Y(r0)
        L203:
            if (r7 == 0) goto L211
            z0.C0 r0 = r7.f6803b
            java.lang.Object r0 = r0.getValue()
            O1.f r0 = (O1.f) r0
            float r0 = r0.f14397a
        L20f:
            r14 = r0
            goto L214
        L211:
            r0 = 0
            float r0 = (float) r0
            goto L20f
        L214:
            q0.l r0 = new q0.l
            r3 = r31
            r0.<init>(r11, r1, r3)
            r4 = -20345758(0xfffffffffec98c62, float:-1.3395187E38)
            r5 = 1
            H0.h r16 = H0.i.c(r4, r5, r0, r9)
            r0 = r13 & 14
            r4 = 805306368(0x30000000, float:4.656613E-10)
            r0 = r0 | r4
            r4 = r13 & 896(0x380, float:1.256E-42)
            r0 = r0 | r4
            r2 = r2 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r2
            r2 = 3670016(0x380000, float:5.142788E-39)
            r2 = r2 & r13
            r18 = r0 | r2
            r7 = r19
            r19 = 0
            r8 = 1
            r17 = r9
            r6 = r10
            r9 = r12
            r10 = r21
            r12 = r23
            p331q0.c1.b(r6, r7, r8, r9, r10, r12, r14, r15, r16, r17, r18, r19)
            goto L24b
        L244:
            r3 = r31
            r17 = r9
            r17.I()
        L24b:
            z0.S0 r9 = r17.a0()
            if (r9 == 0) goto L266
            q0.m r0 = new q0.m
            r2 = r26
            r4 = r28
            r5 = r29
            r8 = r33
            r6 = r1
            r7 = r3
            r1 = r25
            r3 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L266:
            return
    }
}
