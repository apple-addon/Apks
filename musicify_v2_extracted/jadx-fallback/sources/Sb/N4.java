package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class N4 {
    public static final void a(O0.i r16, boolean r17, java.lang.String r18, java.lang.String r19, boolean r20, p308oi.l r21, p506z0.InterfaceC6988n r22, int r23) {
            r1 = r16
            r2 = r17
            r3 = r18
            r5 = r20
            r0 = r21
            r4 = r23
            java.lang.String r6 = "title"
            kotlin.jvm.internal.l.g(r3, r6)
            java.lang.String r6 = "onValueChange"
            kotlin.jvm.internal.l.g(r0, r6)
            r6 = 628410288(0x2574c7b0, float:2.1231283E-16)
            r7 = r22
            z0.q r13 = r7.i(r6)
            r6 = r4 & 6
            if (r6 != 0) goto L2e
            boolean r6 = r13.O(r1)
            if (r6 == 0) goto L2b
            r6 = 4
            goto L2c
        L2b:
            r6 = 2
        L2c:
            r6 = r6 | r4
            goto L2f
        L2e:
            r6 = r4
        L2f:
            r7 = r4 & 48
            r8 = 32
            if (r7 != 0) goto L40
            boolean r7 = r13.c(r2)
            if (r7 == 0) goto L3d
            r7 = r8
            goto L3f
        L3d:
            r7 = 16
        L3f:
            r6 = r6 | r7
        L40:
            r7 = r4 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L50
            boolean r7 = r13.O(r3)
            if (r7 == 0) goto L4d
            r7 = 256(0x100, float:3.59E-43)
            goto L4f
        L4d:
            r7 = 128(0x80, float:1.8E-43)
        L4f:
            r6 = r6 | r7
        L50:
            r7 = r4 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L63
            r7 = r19
            boolean r9 = r13.O(r7)
            if (r9 == 0) goto L5f
            r9 = 2048(0x800, float:2.87E-42)
            goto L61
        L5f:
            r9 = 1024(0x400, float:1.435E-42)
        L61:
            r6 = r6 | r9
            goto L65
        L63:
            r7 = r19
        L65:
            r9 = r4 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L75
            boolean r9 = r13.c(r5)
            if (r9 == 0) goto L72
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L74
        L72:
            r9 = 8192(0x2000, float:1.148E-41)
        L74:
            r6 = r6 | r9
        L75:
            r9 = 196608(0x30000, float:2.75506E-40)
            r9 = r9 & r4
            r10 = 131072(0x20000, float:1.83671E-40)
            if (r9 != 0) goto L87
            boolean r9 = r13.C(r0)
            if (r9 == 0) goto L84
            r9 = r10
            goto L86
        L84:
            r9 = 65536(0x10000, float:9.1835E-41)
        L86:
            r6 = r6 | r9
        L87:
            r9 = 74899(0x12493, float:1.04956E-40)
            r9 = r9 & r6
            r11 = 74898(0x12492, float:1.04954E-40)
            if (r9 != r11) goto L9c
            boolean r9 = r13.j()
            if (r9 != 0) goto L97
            goto L9c
        L97:
            r13.I()
            goto L12c
        L9c:
            r9 = 0
            if (r2 == 0) goto Laa
            r11 = 585131510(0x22e065f6, float:6.0823277E-18)
            r12 = 2132018062(0x7f14038e, float:1.967442E38)
        La5:
            java.lang.String r11 = I.W.c(r13, r11, r12, r13, r9)
            goto Lb1
        Laa:
            r11 = 585222805(0x22e1ca95, float:6.1200864E-18)
            r12 = 2132018061(0x7f14038d, float:1.9674418E38)
            goto La5
        Lb1:
            r12 = -2059316203(0xffffffff85415415, float:-9.09026E-36)
            r13.P(r12)
            boolean r12 = r13.O(r11)
            java.lang.Object r14 = r13.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != 0) goto Lc5
            if (r14 != r15) goto Lce
        Lc5:
            Sb.J4 r14 = new Sb.J4
            r12 = 0
            r14.<init>(r11, r12)
            r13.t(r14)
        Lce:
            oi.l r14 = (p308oi.l) r14
            r13.Y(r9)
            O0.i r11 = p447w1.v.b(r1, r9, r14)
            r12 = -2059312593(0xffffffff8541622f, float:-9.09285E-36)
            r13.P(r12)
            r12 = 458752(0x70000, float:6.42848E-40)
            r12 = r12 & r6
            r14 = 1
            if (r12 != r10) goto Le5
            r10 = r14
            goto Le6
        Le5:
            r10 = r9
        Le6:
            r12 = r6 & 112(0x70, float:1.57E-43)
            if (r12 != r8) goto Lec
            r8 = r14
            goto Led
        Lec:
            r8 = r9
        Led:
            r8 = r8 | r10
            java.lang.Object r10 = r13.A()
            if (r8 != 0) goto Lf6
            if (r10 != r15) goto Lfe
        Lf6:
            Sb.K4 r10 = new Sb.K4
            r10.<init>(r0, r2)
            r13.t(r10)
        Lfe:
            oi.a r10 = (p308oi.a) r10
            r13.Y(r9)
            Sb.M4 r8 = new Sb.M4
            r8.<init>(r0, r2, r5)
            r9 = -1343345331(0xffffffffafee2d4d, float:-4.3324136E-10)
            H0.h r12 = H0.i.c(r9, r14, r8, r13)
            int r6 = r6 >> 3
            r8 = r6 & 112(0x70, float:1.57E-43)
            r9 = 805306368(0x30000000, float:4.656613E-10)
            r8 = r8 | r9
            r9 = r6 & 896(0x380, float:1.256E-42)
            r8 = r8 | r9
            r6 = r6 & 7168(0x1c00, float:1.0045E-41)
            r14 = r8 | r6
            r9 = 0
            r3 = r11
            r11 = 0
            r7 = 0
            r8 = 0
            r15 = 368(0x170, float:5.16E-43)
            r4 = r18
            r6 = r5
            r5 = r19
            Sb.S4.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L12c:
            z0.S0 r8 = r13.a0()
            if (r8 == 0) goto L143
            Sb.L4 r0 = new Sb.L4
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L143:
            return
    }
}
