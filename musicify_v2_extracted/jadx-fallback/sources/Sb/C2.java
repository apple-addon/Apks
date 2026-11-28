package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2 {
    public static final void a(O0.i r16, java.lang.String r17, java.lang.String r18, boolean r19, boolean r20, p308oi.a r21, p506z0.InterfaceC6988n r22, int r23) {
            r1 = r16
            r2 = r17
            r0 = r19
            r5 = r20
            r15 = r21
            r3 = r23
            java.lang.String r4 = "title"
            kotlin.jvm.internal.l.g(r2, r4)
            java.lang.String r4 = "onSelected"
            kotlin.jvm.internal.l.g(r15, r4)
            r4 = -1591866621(0xffffffffa11e0b03, float:-5.3547056E-19)
            r6 = r22
            z0.q r12 = r6.i(r4)
            r4 = r3 & 6
            if (r4 != 0) goto L2e
            boolean r4 = r12.O(r1)
            if (r4 == 0) goto L2b
            r4 = 4
            goto L2c
        L2b:
            r4 = 2
        L2c:
            r4 = r4 | r3
            goto L2f
        L2e:
            r4 = r3
        L2f:
            r6 = r3 & 48
            if (r6 != 0) goto L3f
            boolean r6 = r12.O(r2)
            if (r6 == 0) goto L3c
            r6 = 32
            goto L3e
        L3c:
            r6 = 16
        L3e:
            r4 = r4 | r6
        L3f:
            r6 = r3 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L52
            r6 = r18
            boolean r7 = r12.O(r6)
            if (r7 == 0) goto L4e
            r7 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r7 = 128(0x80, float:1.8E-43)
        L50:
            r4 = r4 | r7
            goto L54
        L52:
            r6 = r18
        L54:
            r7 = r3 & 3072(0xc00, float:4.305E-42)
            r8 = 2048(0x800, float:2.87E-42)
            if (r7 != 0) goto L65
            boolean r7 = r12.c(r0)
            if (r7 == 0) goto L62
            r7 = r8
            goto L64
        L62:
            r7 = 1024(0x400, float:1.435E-42)
        L64:
            r4 = r4 | r7
        L65:
            r7 = r3 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L75
            boolean r7 = r12.c(r5)
            if (r7 == 0) goto L72
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L74
        L72:
            r7 = 8192(0x2000, float:1.148E-41)
        L74:
            r4 = r4 | r7
        L75:
            r7 = 196608(0x30000, float:2.75506E-40)
            r7 = r7 & r3
            r9 = 131072(0x20000, float:1.83671E-40)
            if (r7 != 0) goto L87
            boolean r7 = r12.C(r15)
            if (r7 == 0) goto L84
            r7 = r9
            goto L86
        L84:
            r7 = 65536(0x10000, float:9.1835E-41)
        L86:
            r4 = r4 | r7
        L87:
            r7 = 74899(0x12493, float:1.04956E-40)
            r7 = r7 & r4
            r10 = 74898(0x12492, float:1.04954E-40)
            if (r7 != r10) goto L9c
            boolean r7 = r12.j()
            if (r7 != 0) goto L97
            goto L9c
        L97:
            r12.I()
            goto L12b
        L9c:
            r7 = 0
            if (r0 == 0) goto Laa
            r10 = 1866815947(0x6f4559cb, float:6.10771E28)
            r11 = 2132019472(0x7f140910, float:1.967728E38)
        La5:
            java.lang.String r10 = I.W.c(r12, r10, r11, r12, r7)
            goto Lb1
        Laa:
            r10 = 1866883465(0x6f466189, float:6.1395945E28)
            r11 = 2132020095(0x7f140b7f, float:1.9678543E38)
            goto La5
        Lb1:
            r11 = 1999897341(0x773402fd, float:3.6510705E33)
            r12.P(r11)
            boolean r11 = r12.O(r10)
            java.lang.Object r13 = r12.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r11 != 0) goto Lc5
            if (r13 != r14) goto Lce
        Lc5:
            Ba.a0 r13 = new Ba.a0
            r11 = 1
            r13.<init>(r10, r11)
            r12.t(r13)
        Lce:
            oi.l r13 = (p308oi.l) r13
            r12.Y(r7)
            O0.i r10 = p447w1.v.b(r1, r7, r13)
            r11 = 1999901114(0x773411ba, float:3.6522382E33)
            r12.P(r11)
            r11 = r4 & 7168(0x1c00, float:1.0045E-41)
            r13 = 1
            if (r11 != r8) goto Le4
            r8 = r13
            goto Le5
        Le4:
            r8 = r7
        Le5:
            r11 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r4
            if (r11 != r9) goto Lec
            r9 = r13
            goto Led
        Lec:
            r9 = r7
        Led:
            r8 = r8 | r9
            java.lang.Object r9 = r12.A()
            if (r8 != 0) goto Lf6
            if (r9 != r14) goto Lfe
        Lf6:
            Sb.y2 r9 = new Sb.y2
            r9.<init>(r15, r0)
            r12.t(r9)
        Lfe:
            oi.a r9 = (p308oi.a) r9
            r12.Y(r7)
            Sb.B2 r7 = new Sb.B2
            r7.<init>(r0, r5)
            r8 = 587084768(0x22fe33e0, float:6.8901763E-18)
            H0.h r11 = H0.i.c(r8, r13, r7, r12)
            r7 = r4 & 112(0x70, float:1.57E-43)
            r8 = 805306368(0x30000000, float:4.656613E-10)
            r7 = r7 | r8
            r8 = r4 & 896(0x380, float:1.256E-42)
            r7 = r7 | r8
            int r4 = r4 >> 3
            r4 = r4 & 7168(0x1c00, float:1.0045E-41)
            r13 = r7 | r4
            r8 = 0
            r2 = r10
            r10 = 0
            r6 = 0
            r7 = 0
            r14 = 368(0x170, float:5.16E-43)
            r3 = r17
            r4 = r18
            Sb.S4.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
        L12b:
            z0.S0 r8 = r12.a0()
            if (r8 == 0) goto L143
            Sb.z2 r0 = new Sb.z2
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r7 = r23
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L143:
            return
    }
}
