package Tb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static final void a(O0.i r18, long r19, long r21, X0.j r23, float r24, int r25, p506z0.InterfaceC6988n r26, int r27) {
            r1 = r18
            r6 = r23
            r0 = 161820036(0x9a52d84, float:3.9765108E-33)
            r2 = r26
            z0.q r12 = r2.i(r0)
            boolean r0 = r12.O(r1)
            r2 = 4
            r3 = 2
            if (r0 == 0) goto L17
            r0 = r2
            goto L18
        L17:
            r0 = r3
        L18:
            r0 = r27 | r0
            r4 = r19
            boolean r7 = r12.f(r4)
            if (r7 == 0) goto L25
            r7 = 32
            goto L27
        L25:
            r7 = 16
        L27:
            r0 = r0 | r7
            r7 = r21
            boolean r9 = r12.f(r7)
            r10 = 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L34
            r9 = r10
            goto L36
        L34:
            r9 = 128(0x80, float:1.8E-43)
        L36:
            r0 = r0 | r9
            boolean r9 = r12.C(r6)
            r11 = 2048(0x800, float:2.87E-42)
            if (r9 == 0) goto L41
            r9 = r11
            goto L43
        L41:
            r9 = 1024(0x400, float:1.435E-42)
        L43:
            r0 = r0 | r9
            r9 = 221184(0x36000, float:3.09945E-40)
            r0 = r0 | r9
            r9 = 74899(0x12493, float:1.04956E-40)
            r9 = r9 & r0
            r13 = 74898(0x12492, float:1.04954E-40)
            if (r9 != r13) goto L61
            boolean r9 = r12.j()
            if (r9 != 0) goto L58
            goto L61
        L58:
            r12.I()
            r7 = r24
            r8 = r25
            goto Le5
        L61:
            java.lang.String r9 = "downloadProgressLoop"
            r13 = 0
            I.O r9 = I.V.c(r9, r12, r13)
            I.C r14 = I.D.f6597d
            r15 = 500(0x1f4, float:7.0E-43)
            I.R0 r3 = I.C1251m.f(r15, r13, r14, r3)
            I.h0 r14 = I.EnumC1242h0.Restart
            I.M r2 = I.C1251m.a(r3, r14, r2)
            r7 = r9
            r9 = 1135869952(0x43b40000, float:360.0)
            r3 = r11
            java.lang.String r11 = "downloadRotation"
            r8 = 0
            r14 = r13
            r13 = 29112(0x71b8, float:4.0795E-41)
            r16 = r14
            r14 = 0
            r17 = r10
            r10 = r2
            r2 = r17
            I.O$a r9 = I.V.a(r7, r8, r9, r10, r11, r12, r13, r14)
            r7 = 243512581(0xe83b505, float:3.246831E-30)
            r12.P(r7)
            r7 = r0 & 7168(0x1c00, float:1.0045E-41)
            r13 = 1
            if (r7 == r3) goto La1
            boolean r3 = r12.C(r6)
            if (r3 == 0) goto L9e
            goto La1
        L9e:
            r3 = r16
            goto La2
        La1:
            r3 = r13
        La2:
            r7 = r0 & 112(0x70, float:1.57E-43)
            r8 = 32
            if (r7 != r8) goto Laa
            r7 = r13
            goto Lac
        Laa:
            r7 = r16
        Lac:
            r3 = r3 | r7
            r7 = r0 & 896(0x380, float:1.256E-42)
            if (r7 != r2) goto Lb2
            goto Lb4
        Lb2:
            r13 = r16
        Lb4:
            r2 = r3 | r13
            boolean r3 = r12.O(r9)
            r2 = r2 | r3
            java.lang.Object r3 = r12.A()
            r8 = 1119092736(0x42b40000, float:90.0)
            if (r2 != 0) goto Lcb
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r2) goto Lc8
            goto Lcb
        Lc8:
            r14 = r16
            goto Ld9
        Lcb:
            Tb.a r2 = new Tb.a
            r3 = r6
            r14 = r16
            r6 = r21
            r2.<init>(r3, r4, r6, r8, r9)
            r12.t(r2)
            r3 = r2
        Ld9:
            oi.l r3 = (p308oi.l) r3
            r12.Y(r14)
            r0 = r0 & 14
            H1.n.c(r1, r3, r12, r0)
            r7 = r8
            r8 = r15
        Le5:
            z0.S0 r10 = r12.a0()
            if (r10 == 0) goto Lfa
            Tb.b r0 = new Tb.b
            r2 = r19
            r4 = r21
            r6 = r23
            r9 = r27
            r0.<init>(r1, r2, r4, r6, r7, r8, r9)
            r10.f85921d = r0
        Lfa:
            return
    }
}
