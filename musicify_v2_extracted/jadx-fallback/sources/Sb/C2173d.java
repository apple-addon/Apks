package Sb;

/* JADX INFO: renamed from: Sb.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2173d {
    public static final void a(U0.d r18, p308oi.a r19, java.lang.String r20, java.lang.String r21, O0.i r22, Sb.U4 r23, V0.C2558y r24, O1.h r25, p003a0.g r26, p506z0.InterfaceC6988n r27, int r28) {
            r2 = r19
            r0 = r22
            r1 = r28
            r3 = 1
            r4 = 2131231988(0x7f0804f4, float:1.8080073E38)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r5 = "onDismiss"
            kotlin.jvm.internal.l.g(r2, r5)
            r5 = -1117953932(0xffffffffbd5d6074, float:-0.054047063)
            r6 = r27
            z0.q r5 = r6.i(r5)
            r6 = r1 & 6
            r7 = r18
            if (r6 != 0) goto L2d
            boolean r6 = r5.O(r7)
            if (r6 == 0) goto L2a
            r6 = 4
            goto L2b
        L2a:
            r6 = 2
        L2b:
            r6 = r6 | r1
            goto L2e
        L2d:
            r6 = r1
        L2e:
            r8 = r1 & 48
            if (r8 != 0) goto L3e
            boolean r8 = r5.C(r2)
            if (r8 == 0) goto L3b
            r8 = 32
            goto L3d
        L3b:
            r8 = 16
        L3d:
            r6 = r6 | r8
        L3e:
            r8 = r1 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L51
            r8 = r20
            boolean r9 = r5.O(r8)
            if (r9 == 0) goto L4d
            r9 = 256(0x100, float:3.59E-43)
            goto L4f
        L4d:
            r9 = 128(0x80, float:1.8E-43)
        L4f:
            r6 = r6 | r9
            goto L53
        L51:
            r8 = r20
        L53:
            r9 = r1 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L66
            r9 = r21
            boolean r10 = r5.O(r9)
            if (r10 == 0) goto L62
            r10 = 2048(0x800, float:2.87E-42)
            goto L64
        L62:
            r10 = 1024(0x400, float:1.435E-42)
        L64:
            r6 = r6 | r10
            goto L68
        L66:
            r9 = r21
        L68:
            r10 = r1 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L78
            boolean r4 = r5.O(r4)
            if (r4 == 0) goto L75
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L77
        L75:
            r4 = 8192(0x2000, float:1.148E-41)
        L77:
            r6 = r6 | r4
        L78:
            r4 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 & r1
            if (r4 != 0) goto L89
            boolean r4 = r5.O(r0)
            if (r4 == 0) goto L86
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L88
        L86:
            r4 = 65536(0x10000, float:9.1835E-41)
        L88:
            r6 = r6 | r4
        L89:
            r4 = 1572864(0x180000, float:2.204052E-39)
            r4 = r4 & r1
            r14 = r23
            if (r4 != 0) goto L9c
            boolean r4 = r5.O(r14)
            if (r4 == 0) goto L99
            r4 = 1048576(0x100000, float:1.469368E-39)
            goto L9b
        L99:
            r4 = 524288(0x80000, float:7.34684E-40)
        L9b:
            r6 = r6 | r4
        L9c:
            r4 = 12582912(0xc00000, float:1.7632415E-38)
            r4 = r4 & r1
            r11 = r24
            if (r4 != 0) goto Laf
            boolean r4 = r5.O(r11)
            if (r4 == 0) goto Lac
            r4 = 8388608(0x800000, float:1.1754944E-38)
            goto Lae
        Lac:
            r4 = 4194304(0x400000, float:5.877472E-39)
        Lae:
            r6 = r6 | r4
        Laf:
            r4 = 100663296(0x6000000, float:2.4074124E-35)
            r4 = r4 & r1
            r12 = r25
            if (r4 != 0) goto Lc2
            boolean r4 = r5.O(r12)
            if (r4 == 0) goto Lbf
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc1
        Lbf:
            r4 = 33554432(0x2000000, float:9.403955E-38)
        Lc1:
            r6 = r6 | r4
        Lc2:
            r4 = 805306368(0x30000000, float:4.656613E-10)
            r4 = r4 & r1
            r13 = r26
            if (r4 != 0) goto Ld5
            boolean r4 = r5.O(r13)
            if (r4 == 0) goto Ld2
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld4
        Ld2:
            r4 = 268435456(0x10000000, float:2.524355E-29)
        Ld4:
            r6 = r6 | r4
        Ld5:
            r4 = 306783379(0x12492493, float:6.34695E-28)
            r4 = r4 & r6
            r6 = 306783378(0x12492492, float:6.3469493E-28)
            if (r4 != r6) goto Leb
            boolean r4 = r5.j()
            if (r4 != 0) goto Le5
            goto Leb
        Le5:
            r5.I()
            r9 = r5
            goto L192
        Leb:
            r5.z0()
            r4 = r1 & 1
            if (r4 == 0) goto Lfc
            boolean r4 = r5.g0()
            if (r4 == 0) goto Lf9
            goto Lfc
        Lf9:
            r5.I()
        Lfc:
            r5.Z()
            r4 = 2131166696(0x7f0705e8, float:1.7947645E38)
            float r4 = E1.M.f(r5, r4)
            r6 = 2131166695(0x7f0705e7, float:1.7947643E38)
            float r6 = E1.M.f(r5, r6)
            r10 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r10 = E1.M.f(r5, r10)
            r15 = 2131166698(0x7f0705ea, float:1.7947649E38)
            float r15 = E1.M.f(r5, r15)
            z0.J r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r3 = r5.y(r3)
            android.content.res.Resources r3 = (android.content.res.Resources) r3
            r1 = -1882311903(0xffffffff8fce3321, float:-2.0332862E-29)
            r5.P(r1)
            boolean r1 = r5.O(r3)
            r27 = r1
            java.lang.Object r1 = r5.A()
            if (r27 != 0) goto L139
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L149
        L139:
            java.lang.ThreadLocal<android.util.TypedValue> r1 = p253m2.g.f65057a
            r1 = 2131166716(0x7f0705fc, float:1.7947685E38)
            float r1 = r3.getFloat(r1)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r5.t(r1)
        L149:
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r2 = 0
            r5.Y(r2)
            z0.E1 r2 = p312p1.C5675o0.f67966h
            java.lang.Object r2 = r5.y(r2)
            r3 = r2
            O1.c r3 = (O1.c) r3
            z0.E1 r2 = p312p1.C5675o0.f67971n
            java.lang.Object r2 = r5.y(r2)
            O1.n r2 = (O1.n) r2
            r27 = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r16 = S.C2062f1.e(r0, r1)
            Sb.c r0 = new Sb.c
            r1 = r15
            r15 = r2
            r2 = r10
            r10 = r1
            r1 = r27
            r17 = r5
            r5 = r8
            r8 = r6
            r6 = r9
            r9 = r4
            r4 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1 = 1256864586(0x4aea3b4a, float:7675301.0)
            r9 = r17
            r2 = 1
            H0.h r8 = H0.i.c(r1, r2, r0, r9)
            r11 = 6
            r7 = 0
            r10 = 3072(0xc00, float:4.305E-42)
            r6 = r16
            S.C2093u.a(r6, r7, r8, r9, r10, r11)
        L192:
            z0.S0 r11 = r9.a0()
            if (r11 == 0) goto L1b3
            Sb.a r0 = new Sb.a
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            r7 = r24
            r8 = r25
            r9 = r26
            r10 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L1b3:
            return
    }
}
