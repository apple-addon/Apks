package p011a9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o {
    public static final void a(java.lang.String r27, boolean r28, int r29, p308oi.a<kotlin.Unit> r30, p506z0.InterfaceC6988n r31, int r32, int r33) {
            r0 = r27
            r4 = r30
            r7 = r32
            java.lang.String r1 = "title"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "onClick"
            kotlin.jvm.internal.l.g(r4, r1)
            r1 = 396618921(0x17a3eca9, float:1.059337E-24)
            r2 = r31
            z0.q r8 = r2.i(r1)
            r1 = r7 & 6
            if (r1 != 0) goto L28
            boolean r1 = r8.O(r0)
            if (r1 == 0) goto L25
            r1 = 4
            goto L26
        L25:
            r1 = 2
        L26:
            r1 = r1 | r7
            goto L29
        L28:
            r1 = r7
        L29:
            r2 = r33 & 2
            if (r2 == 0) goto L32
            r1 = r1 | 48
        L2f:
            r3 = r28
            goto L44
        L32:
            r3 = r7 & 48
            if (r3 != 0) goto L2f
            r3 = r28
            boolean r5 = r8.c(r3)
            if (r5 == 0) goto L41
            r5 = 32
            goto L43
        L41:
            r5 = 16
        L43:
            r1 = r1 | r5
        L44:
            r5 = r7 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L5d
            r5 = r33 & 4
            if (r5 != 0) goto L57
            r5 = r29
            boolean r6 = r8.e(r5)
            if (r6 == 0) goto L59
            r6 = 256(0x100, float:3.59E-43)
            goto L5b
        L57:
            r5 = r29
        L59:
            r6 = 128(0x80, float:1.8E-43)
        L5b:
            r1 = r1 | r6
            goto L5f
        L5d:
            r5 = r29
        L5f:
            r6 = r7 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L6f
            boolean r6 = r8.C(r4)
            if (r6 == 0) goto L6c
            r6 = 2048(0x800, float:2.87E-42)
            goto L6e
        L6c:
            r6 = 1024(0x400, float:1.435E-42)
        L6e:
            r1 = r1 | r6
        L6f:
            r6 = r1 & 1171(0x493, float:1.641E-42)
            r9 = 1170(0x492, float:1.64E-42)
            if (r6 != r9) goto L85
            boolean r6 = r8.j()
            if (r6 != 0) goto L7c
            goto L85
        L7c:
            r8.I()
            r2 = r3
            r3 = r5
            r21 = r8
            goto L166
        L85:
            r8.z0()
            r6 = r7 & 1
            r9 = 1
            if (r6 == 0) goto La2
            boolean r6 = r8.g0()
            if (r6 == 0) goto L94
            goto La2
        L94:
            r8.I()
            r2 = r33 & 4
            if (r2 == 0) goto L9d
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        L9d:
            r11 = r1
            r25 = r3
            r10 = r5
            goto Lb0
        La2:
            if (r2 == 0) goto La5
            r3 = r9
        La5:
            r2 = r33 & 4
            if (r2 == 0) goto L9d
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
            r2 = 3
            r11 = r1
            r10 = r2
            r25 = r3
        Lb0:
            r8.Z()
            O0.i$a r1 = O0.i.a.f14365a
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r12 = S.C2062f1.e(r1, r2)
            r2 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r14 = E1.M.f(r8, r2)
            r15 = 0
            r16 = 0
            r13 = 0
            r17 = 13
            O0.i r2 = S.O0.j(r12, r13, r14, r15, r16, r17)
            z0.E1 r3 = Rb.n.f17011f
            java.lang.Object r3 = r8.y(r3)
            bc.f r3 = (p036bc.f) r3
            a0.g r3 = r3.f35684i
            O0.i r12 = Kf.f.f(r2, r3)
            if (r25 == 0) goto Le7
            r3 = 0
            r4 = 0
            r2 = 0
            r6 = 15
            r5 = r30
            O0.i r1 = K.U.c(r1, r2, r3, r4, r5, r6)
        Le7:
            O0.i r1 = r12.d1(r1)
            r2 = 2131166598(0x7f070586, float:1.7947446E38)
            float r2 = E1.M.f(r8, r2)
            r3 = 0
            O0.i r1 = S.O0.h(r1, r3, r2, r9)
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r8.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35710n
            z1.X r20 = r2.d(r8)
            r2 = 0
            if (r25 == 0) goto L11d
            r3 = 911787123(0x3658c473, float:3.2300857E-6)
            r8.P(r3)
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r8.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.f35623J
            r8.Y(r2)
        L11b:
            r2 = r3
            goto L131
        L11d:
            r3 = 911852750(0x3659c4ce, float:3.2450075E-6)
            r8.P(r3)
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r8.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.f35616C
            r8.Y(r2)
            goto L11b
        L131:
            K1.h r12 = new K1.h
            r12.<init>(r10)
            r22 = r11 & 14
            int r4 = r11 >> 6
            r23 = r4 & 14
            r18 = 0
            r19 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r21 = r8
            r8 = 0
            r11 = r10
            r9 = 0
            r13 = r11
            r11 = 0
            r15 = r13
            r13 = 0
            r16 = r15
            r15 = 0
            r17 = r16
            r16 = 0
            r24 = r17
            r17 = 0
            r26 = r24
            r24 = 130040(0x1fbf8, float:1.82225E-40)
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r2 = r25
            r3 = r26
        L166:
            z0.S0 r7 = r21.a0()
            if (r7 == 0) goto L17b
            a9.n r0 = new a9.n
            r1 = r27
            r4 = r30
            r5 = r32
            r6 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L17b:
            return
    }
}
