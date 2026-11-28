package Xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q {
    public static final void a(java.lang.String r25, p506z0.InterfaceC6988n r26, int r27) {
            r0 = r25
            java.lang.String r1 = "text"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = 766863300(0x2db567c4, float:2.0623399E-11)
            r2 = r26
            z0.q r1 = r2.i(r1)
            boolean r2 = r1.O(r0)
            r3 = 2
            if (r2 == 0) goto L19
            r2 = 4
            goto L1a
        L19:
            r2 = r3
        L1a:
            r2 = r27 | r2
            r4 = r2 & 3
            if (r4 != r3) goto L2d
            boolean r3 = r1.j()
            if (r3 != 0) goto L27
            goto L2d
        L27:
            r1.I()
            r21 = r1
            goto L71
        L2d:
            O0.i$a r3 = O0.i.a.f14365a
            float r4 = Xb.p.f26288b
            float r5 = Xb.p.f26287a
            O0.i r3 = S.O0.g(r3, r5, r4)
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r4 = r1.y(r4)
            bc.a r4 = (p036bc.a) r4
            long r4 = r4.f35614A
            z0.E1 r6 = Rb.n.f17010e
            java.lang.Object r6 = r1.y(r6)
            bc.g r6 = (p036bc.g) r6
            g8.a r6 = r6.w
            z1.X r20 = r6.d(r1)
            r22 = r2 & 14
            r18 = 0
            r19 = 0
            r21 = r1
            r1 = r3
            r2 = r4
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
        L71:
            z0.S0 r1 = r21.a0()
            if (r1 == 0) goto L81
            Sb.b3 r2 = new Sb.b3
            r3 = 1
            r4 = r27
            r2.<init>(r0, r4, r3)
            r1.f85921d = r2
        L81:
            return
    }
}
