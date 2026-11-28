package p014ac;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final void a(O0.i.a r25, java.lang.String r26, p507z1.X r27, long r28, int r30, p506z0.InterfaceC6988n r31, int r32, int r33) {
            r0 = r26
            java.lang.String r1 = "text"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = -349114722(0xffffffffeb30ee9e, float:-2.1389778E26)
            r2 = r31
            z0.q r1 = r2.i(r1)
            r2 = r32 | 6
            boolean r3 = r1.O(r0)
            if (r3 == 0) goto L1b
            r3 = 32
            goto L1d
        L1b:
            r3 = 16
        L1d:
            r2 = r2 | r3
            r2 = r2 | 128(0x80, float:1.8E-43)
            r3 = r33 & 8
            if (r3 != 0) goto L2f
            r3 = r28
            boolean r5 = r1.f(r3)
            if (r5 == 0) goto L31
            r5 = 2048(0x800, float:2.87E-42)
            goto L33
        L2f:
            r3 = r28
        L31:
            r5 = 1024(0x400, float:1.435E-42)
        L33:
            r2 = r2 | r5
            r2 = r2 | 24576(0x6000, float:3.4438E-41)
            r5 = r2 & 9363(0x2493, float:1.312E-41)
            r6 = 9362(0x2492, float:1.3119E-41)
            if (r5 != r6) goto L51
            boolean r5 = r1.j()
            if (r5 != 0) goto L43
            goto L51
        L43:
            r1.I()
            r6 = r30
            r21 = r1
            r4 = r3
            r1 = r25
            r3 = r27
            goto Lcb
        L51:
            r1.z0()
            r5 = r32 & 1
            if (r5 == 0) goto L73
            boolean r5 = r1.g0()
            if (r5 == 0) goto L5f
            goto L73
        L5f:
            r1.I()
            r5 = r2 & (-897(0xfffffffffffffc7f, float:NaN))
            r6 = r33 & 8
            if (r6 == 0) goto L6a
            r5 = r2 & (-8065(0xffffffffffffe07f, float:NaN))
        L6a:
            r20 = r27
            r18 = r30
            r2 = r3
            r7 = r5
            r5 = r25
            goto L9c
        L73:
            O0.i$a r5 = O0.i.a.f14365a
            z0.E1 r6 = Rb.n.f17010e
            java.lang.Object r6 = r1.y(r6)
            bc.g r6 = (p036bc.g) r6
            g8.a r6 = r6.f35716t
            z1.X r6 = r6.d(r1)
            r7 = r2 & (-897(0xfffffffffffffc7f, float:NaN))
            r8 = r33 & 8
            if (r8 == 0) goto L96
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r1.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.f35667z
            r2 = r2 & (-8065(0xffffffffffffe07f, float:NaN))
            r7 = r2
        L96:
            r2 = 1
            r18 = r2
            r2 = r3
            r20 = r6
        L9c:
            r1.Z()
            int r4 = r7 >> 3
            r6 = r4 & 14
            r6 = r6 | 48
            r4 = r4 & 896(0x380, float:1.256E-42)
            r22 = r6 | r4
            r17 = 0
            r19 = 0
            r21 = r1
            r1 = r5
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r23 = 196608(0x30000, float:2.75506E-40)
            r24 = 98296(0x17ff8, float:1.37742E-40)
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r4 = r2
            r6 = r18
            r3 = r20
        Lcb:
            z0.S0 r9 = r21.a0()
            if (r9 == 0) goto Lde
            ac.d r0 = new ac.d
            r2 = r26
            r7 = r32
            r8 = r33
            r0.<init>(r1, r2, r3, r4, r6, r7, r8)
            r9.f85921d = r0
        Lde:
            return
    }
}
