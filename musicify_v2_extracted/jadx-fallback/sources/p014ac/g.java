package p014ac;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final void a(O0.i.a r25, java.lang.String r26, p507z1.X r27, long r28, p506z0.InterfaceC6988n r30, int r31) {
            r0 = r26
            java.lang.String r1 = "text"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = 2068604171(0x7b4c650b, float:1.06127795E36)
            r2 = r30
            z0.q r1 = r2.i(r1)
            r2 = r31 | 6
            boolean r3 = r1.O(r0)
            if (r3 == 0) goto L1b
            r3 = 32
            goto L1d
        L1b:
            r3 = 16
        L1d:
            r2 = r2 | r3
            r2 = r2 | 1152(0x480, float:1.614E-42)
            r3 = r2 & 1171(0x493, float:1.641E-42)
            r4 = 1170(0x492, float:1.64E-42)
            if (r3 != r4) goto L39
            boolean r3 = r1.j()
            if (r3 != 0) goto L2d
            goto L39
        L2d:
            r1.I()
            r3 = r27
            r4 = r28
            r21 = r1
            r1 = r25
            goto L97
        L39:
            r1.z0()
            r3 = r31 & 1
            if (r3 == 0) goto L53
            boolean r3 = r1.g0()
            if (r3 == 0) goto L47
            goto L53
        L47:
            r1.I()
            r2 = r2 & (-8065(0xffffffffffffe07f, float:NaN))
            r3 = r25
            r20 = r27
            r5 = r28
            goto L6b
        L53:
            O0.i$a r3 = O0.i.a.f14365a
            z0.E1 r4 = Rb.n.f17010e
            java.lang.Object r4 = r1.y(r4)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.l
            z1.X r4 = r4.d(r1)
            long r5 = Rb.C1872a.f(r1)
            r2 = r2 & (-8065(0xffffffffffffe07f, float:NaN))
            r20 = r4
        L6b:
            r1.Z()
            int r2 = r2 >> 3
            r2 = r2 & 14
            r22 = r2 | 48
            r18 = 0
            r19 = 0
            r21 = r1
            r1 = r3
            r2 = r5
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
            r17 = 0
            r23 = 0
            r24 = 131064(0x1fff8, float:1.8366E-40)
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r4 = r2
            r3 = r20
        L97:
            z0.S0 r7 = r21.a0()
            if (r7 == 0) goto La8
            ac.f r0 = new ac.f
            r2 = r26
            r6 = r31
            r0.<init>(r1, r2, r3, r4, r6)
            r7.f85921d = r0
        La8:
            return
    }
}
