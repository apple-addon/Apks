package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Z1 {
    public static final void a(O0.i r11, long r12, float r14, p506z0.InterfaceC6988n r15, int r16) {
            r0 = 2073821948(0x7b9c02fc, float:1.6201177E36)
            z0.q r7 = r15.i(r0)
            boolean r0 = r7.O(r11)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r16 | r0
            boolean r4 = r7.f(r12)
            if (r4 == 0) goto L1b
            r4 = 32
            goto L1d
        L1b:
            r4 = 16
        L1d:
            r0 = r0 | r4
            r0 = r0 | 128(0x80, float:1.8E-43)
            r4 = r0 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            if (r4 != r5) goto L32
            boolean r4 = r7.j()
            if (r4 != 0) goto L2d
            goto L32
        L2d:
            r7.I()
            r4 = r14
            goto L78
        L32:
            r7.z0()
            r4 = r16 & 1
            if (r4 == 0) goto L48
            boolean r4 = r7.g0()
            if (r4 == 0) goto L40
            goto L48
        L40:
            r7.I()
            r0 = r0 & (-897(0xfffffffffffffc7f, float:NaN))
            r4 = r0
            r0 = r14
            goto L53
        L48:
            float r4 = Sb.X1.f19939a
            float r4 = com.apple.android.music.utils.ExtensionsKt.h(r4, r7)
            r0 = r0 & (-897(0xfffffffffffffc7f, float:NaN))
            r10 = r4
            r4 = r0
            r0 = r10
        L53:
            r7.Z()
            r5 = r4
            O0.i r4 = S.C2062f1.n(r11, r0)
            r6 = 2131232385(0x7f080681, float:1.8080878E38)
            r8 = 6
            Z0.c r6 = p411u1.c.a(r6, r7, r8)
            r9 = 2132020172(0x7f140bcc, float:1.96787E38)
            java.lang.String r9 = O1.q.s(r7, r9)
            int r5 = r5 << r8
            r5 = r5 & 7168(0x1c00, float:1.0045E-41)
            r8 = 8
            r8 = r8 | r5
            r3 = r9
            r9 = 0
            r2 = r6
            r5 = r12
            p446w0.R1.b(r2, r3, r4, r5, r7, r8, r9)
            r4 = r0
        L78:
            z0.S0 r6 = r7.a0()
            if (r6 == 0) goto L89
            Sb.Y1 r0 = new Sb.Y1
            r1 = r11
            r2 = r12
            r5 = r16
            r0.<init>(r1, r2, r4, r5)
            r6.f85921d = r0
        L89:
            return
    }
}
