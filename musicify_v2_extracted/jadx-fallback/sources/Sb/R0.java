package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class R0 {
    public static final void a(O0.i r20, java.lang.String r21, Sb.C2332z5 r22, p308oi.a r23, p506z0.InterfaceC6988n r24, int r25) {
            r1 = r20
            r2 = r21
            r0 = r22
            r8 = r23
            java.lang.String r3 = "text"
            kotlin.jvm.internal.l.g(r2, r3)
            r3 = -1654962183(0xffffffff9d5b47f9, float:-2.9021618E-21)
            r4 = r24
            z0.q r9 = r4.i(r3)
            boolean r3 = r9.O(r1)
            r10 = 2
            if (r3 == 0) goto L1f
            r3 = 4
            goto L20
        L1f:
            r3 = r10
        L20:
            r3 = r25 | r3
            boolean r4 = r9.O(r2)
            if (r4 == 0) goto L2b
            r4 = 32
            goto L2d
        L2b:
            r4 = 16
        L2d:
            r3 = r3 | r4
            boolean r4 = r9.O(r0)
            if (r4 == 0) goto L37
            r4 = 256(0x100, float:3.59E-43)
            goto L39
        L37:
            r4 = 128(0x80, float:1.8E-43)
        L39:
            r3 = r3 | r4
            boolean r4 = r9.C(r8)
            if (r4 == 0) goto L43
            r4 = 2048(0x800, float:2.87E-42)
            goto L45
        L43:
            r4 = 1024(0x400, float:1.435E-42)
        L45:
            r11 = r3 | r4
            r3 = r11 & 1171(0x493, float:1.641E-42)
            r4 = 1170(0x492, float:1.64E-42)
            if (r3 != r4) goto L5b
            boolean r3 = r9.j()
            if (r3 != 0) goto L54
            goto L5b
        L54:
            r9.I()
            r17 = r9
            goto Ldd
        L5b:
            r9.z0()
            r3 = r25 & 1
            if (r3 == 0) goto L6c
            boolean r3 = r9.g0()
            if (r3 == 0) goto L69
            goto L6c
        L69:
            r9.I()
        L6c:
            r9.Z()
            Sb.X5 r14 = new Sb.X5
            bc.s r3 = r0.f20611a
            z0.E1 r4 = Rb.n.f17010e
            java.lang.Object r4 = r9.y(r4)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.f35715s
            z1.X r6 = r4.d(r9)
            r4 = 343757927(0x147d5467, float:1.2789881E-26)
            r9.P(r4)
            boolean r4 = com.apple.android.music.utils.ExtensionsKt.n(r9)
            if (r4 == 0) goto L8f
            r7 = r10
            goto L91
        L8f:
            r4 = 1
            r7 = r4
        L91:
            r4 = 0
            r9.Y(r4)
            long r4 = r3.f35858a
            r3 = r2
            r2 = r14
            r2.<init>(r3, r4, r6, r7)
            bc.s r2 = r0.f20614d
            float r3 = p493y7.G.f84907a
            r4 = 0
            O0.i r3 = S.C2062f1.h(r1, r3, r4, r10)
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r3, r4)
            int r4 = r11 >> 3
            r4 = r4 & 1008(0x3f0, float:1.413E-42)
            O0.i r3 = p493y7.E.e(r3, r0, r8, r9, r4)
            boolean r4 = com.apple.android.music.utils.ExtensionsKt.n(r9)
            float r5 = p493y7.G.f84911e
            if (r4 == 0) goto Lbe
            float r4 = p493y7.G.f84912f
            float r5 = r5 + r4
        Lbe:
            z0.E1 r4 = Rb.n.f17008c
            java.lang.Object r4 = r9.y(r4)
            bc.l r4 = (p036bc.l) r4
            float r4 = r4.f35817b
            O0.i r3 = S.O0.g(r3, r4, r5)
            r15 = 0
            r16 = 0
            r10 = 0
            r11 = 0
            long r12 = r2.f35858a
            r18 = 384(0x180, float:5.38E-43)
            r19 = 98
            r17 = r9
            r9 = r3
            Sb.W5.b(r9, r10, r11, r12, r14, r15, r16, r17, r18, r19)
        Ldd:
            z0.S0 r6 = r17.a0()
            if (r6 == 0) goto Lf1
            Sb.Q0 r0 = new Sb.Q0
            r2 = r21
            r3 = r22
            r5 = r25
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        Lf1:
            return
    }
}
