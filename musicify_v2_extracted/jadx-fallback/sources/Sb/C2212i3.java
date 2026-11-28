package Sb;

/* JADX INFO: renamed from: Sb.i3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2212i3 {
    public static final void a(float r17, p446w0.M4 r18, O0.i.a r19, p446w0.C6488r4 r20, boolean r21, p506z0.InterfaceC6988n r22, int r23) {
            r1 = r17
            r2 = r18
            r7 = r20
            r8 = r21
            r9 = r23
            java.lang.String r0 = "sliderState"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = -1014171344(0xffffffffc38cf930, float:-281.94678)
            r3 = r22
            z0.q r10 = r3.i(r0)
            r0 = r9 & 6
            r3 = 4
            if (r0 != 0) goto L28
            boolean r0 = r10.d(r1)
            if (r0 == 0) goto L25
            r0 = r3
            goto L26
        L25:
            r0 = 2
        L26:
            r0 = r0 | r9
            goto L29
        L28:
            r0 = r9
        L29:
            r4 = r9 & 48
            r5 = 32
            if (r4 != 0) goto L43
            r4 = r9 & 64
            if (r4 != 0) goto L38
            boolean r4 = r10.O(r2)
            goto L3c
        L38:
            boolean r4 = r10.C(r2)
        L3c:
            if (r4 == 0) goto L40
            r4 = r5
            goto L42
        L40:
            r4 = 16
        L42:
            r0 = r0 | r4
        L43:
            r0 = r0 | 384(0x180, float:5.38E-43)
            r4 = r9 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L55
            boolean r4 = r10.O(r7)
            if (r4 == 0) goto L52
            r4 = 2048(0x800, float:2.87E-42)
            goto L54
        L52:
            r4 = 1024(0x400, float:1.435E-42)
        L54:
            r0 = r0 | r4
        L55:
            r4 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto L65
            boolean r4 = r10.c(r8)
            if (r4 == 0) goto L62
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L64
        L62:
            r4 = 8192(0x2000, float:1.148E-41)
        L64:
            r0 = r0 | r4
        L65:
            r4 = r0 & 9363(0x2493, float:1.312E-41)
            r6 = 9362(0x2492, float:1.3119E-41)
            if (r4 != r6) goto L79
            boolean r4 = r10.j()
            if (r4 != 0) goto L72
            goto L79
        L72:
            r10.I()
            r3 = r19
            goto Lf0
        L79:
            r10.z0()
            r4 = r9 & 1
            if (r4 == 0) goto L8d
            boolean r4 = r10.g0()
            if (r4 == 0) goto L87
            goto L8d
        L87:
            r10.I()
            r11 = r19
            goto L90
        L8d:
            O0.i$a r4 = O0.i.a.f14365a
            r11 = r4
        L90:
            r10.Z()
            r12 = 0
            long r13 = r7.a(r8, r12)
            r4 = 1
            r15 = r13
            long r12 = r7.a(r8, r4)
            r6 = 1065353216(0x3f800000, float:1.0)
            O0.i r6 = S.C2062f1.e(r11, r6)
            O0.i r14 = S.C2062f1.f(r6, r1)
            r6 = 1033890440(0x3d9fea88, float:0.07808405)
            r10.P(r6)
            r6 = r0 & 14
            if (r6 != r3) goto Lb4
            r3 = r4
            goto Lb5
        Lb4:
            r3 = 0
        Lb5:
            r6 = r0 & 112(0x70, float:1.57E-43)
            if (r6 == r5) goto Lc5
            r0 = r0 & 64
            if (r0 == 0) goto Lc4
            boolean r0 = r10.C(r2)
            if (r0 == 0) goto Lc4
            goto Lc5
        Lc4:
            r4 = 0
        Lc5:
            r0 = r3 | r4
            r3 = r15
            boolean r5 = r10.f(r3)
            r0 = r0 | r5
            boolean r5 = r10.f(r12)
            r0 = r0 | r5
            java.lang.Object r5 = r10.A()
            if (r0 != 0) goto Ldc
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r0) goto Le6
        Ldc:
            Sb.g3 r0 = new Sb.g3
            r5 = r12
            r0.<init>(r1, r2, r3, r5)
            r10.t(r0)
            r5 = r0
        Le6:
            oi.l r5 = (p308oi.l) r5
            r0 = 0
            r10.Y(r0)
            H1.n.c(r14, r5, r10, r0)
            r3 = r11
        Lf0:
            z0.S0 r10 = r10.a0()
            if (r10 == 0) goto L104
            Sb.h3 r0 = new Sb.h3
            r1 = r17
            r2 = r18
            r4 = r7
            r5 = r8
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r10.f85921d = r0
        L104:
            return
    }
}
