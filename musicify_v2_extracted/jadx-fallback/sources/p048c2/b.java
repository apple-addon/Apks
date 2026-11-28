package p048c2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static void a(p048c2.f r39, V1.d r40, java.util.ArrayList<p048c2.e> r41, int r42) {
            r0 = r39
            r1 = r40
            r10 = r41
            if (r42 != 0) goto L10
            int r2 = r0.f36477E0
            c2.c[] r3 = r0.f36480H0
            r15 = 0
        Ld:
            r13 = r2
            r14 = r3
            goto L16
        L10:
            int r2 = r0.f36478F0
            c2.c[] r3 = r0.f36479G0
            r15 = 2
            goto Ld
        L16:
            r2 = 0
        L17:
            if (r2 >= r13) goto L702
            r3 = r14[r2]
            boolean r4 = r3.f36391q
            c2.e r5 = r3.f36376a
            r8 = 8
            r16 = 0
            if (r4 != 0) goto L163
            int r4 = r3.l
            int r9 = r4 * 2
            r7 = r5
            r12 = r7
            r17 = 0
            r18 = 0
        L2f:
            if (r17 != 0) goto L129
            r20 = 1
            int r6 = r3.f36384i
            int r6 = r6 + 1
            r3.f36384i = r6
            c2.e[] r6 = r7.f36459q0
            r6[r4] = r16
            c2.e[] r6 = r7.f36457p0
            r6[r4] = r16
            int r6 = r7.f36446j0
            c2.d[] r11 = r7.f36419S
            if (r6 == r8) goto Lf3
            r7.o(r4)
            c2.e$b r6 = c2.e.b.MATCH_CONSTRAINT
            r22 = r11[r9]
            r22.e()
            int r22 = r9 + 1
            r23 = r11[r22]
            r23.e()
            r23 = r11[r9]
            r23.e()
            r22 = r11[r22]
            r22.e()
            c2.e r8 = r3.f36377b
            if (r8 != 0) goto L68
            r3.f36377b = r7
        L68:
            r3.f36379d = r7
            c2.e$b[] r8 = r7.f36422V
            r8 = r8[r4]
            if (r8 != r6) goto Lf3
            r23 = r2
            int[] r2 = r7.f36466u
            r2 = r2[r4]
            r24 = r4
            r4 = 3
            if (r2 == 0) goto L84
            if (r2 == r4) goto L84
            r4 = 2
            if (r2 != r4) goto L81
            goto L84
        L81:
            r26 = r9
            goto Ld9
        L84:
            int r4 = r3.f36385j
            int r4 = r4 + 1
            r3.f36385j = r4
            float[] r4 = r7.f36455o0
            r4 = r4[r24]
            int r25 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r25 <= 0) goto L9b
            r25 = r4
            float r4 = r3.f36386k
            float r4 = r4 + r25
            r3.f36386k = r4
            goto L9d
        L9b:
            r25 = r4
        L9d:
            int r4 = r7.f36446j0
            r26 = r9
            r9 = 8
            if (r4 == r9) goto Lc9
            if (r8 != r6) goto Lc9
            if (r2 == 0) goto Lac
            r4 = 3
            if (r2 != r4) goto Lc9
        Lac:
            int r2 = (r25 > r18 ? 1 : (r25 == r18 ? 0 : -1))
            if (r2 >= 0) goto Lb5
            r2 = r20
            r3.f36388n = r2
            goto Lb9
        Lb5:
            r2 = r20
            r3.f36389o = r2
        Lb9:
            java.util.ArrayList<c2.e> r2 = r3.f36383h
            if (r2 != 0) goto Lc4
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3.f36383h = r2
        Lc4:
            java.util.ArrayList<c2.e> r2 = r3.f36383h
            r2.add(r7)
        Lc9:
            c2.e r2 = r3.f36381f
            if (r2 != 0) goto Lcf
            r3.f36381f = r7
        Lcf:
            c2.e r2 = r3.f36382g
            if (r2 == 0) goto Ld7
            c2.e[] r2 = r2.f36457p0
            r2[r24] = r7
        Ld7:
            r3.f36382g = r7
        Ld9:
            if (r24 != 0) goto Le7
            int r2 = r7.f36462s
            if (r2 == 0) goto Le0
            goto Lf9
        Le0:
            int r2 = r7.f36468v
            if (r2 != 0) goto Lf9
            int r2 = r7.w
            goto Lf9
        Le7:
            int r2 = r7.f36464t
            if (r2 == 0) goto Lec
            goto Lf9
        Lec:
            int r2 = r7.f36470y
            if (r2 != 0) goto Lf9
            int r2 = r7.f36471z
            goto Lf9
        Lf3:
            r23 = r2
            r24 = r4
            r26 = r9
        Lf9:
            if (r12 == r7) goto Lff
            c2.e[] r2 = r12.f36459q0
            r2[r24] = r7
        Lff:
            int r9 = r26 + 1
            r2 = r11[r9]
            c2.d r2 = r2.f36397f
            if (r2 == 0) goto L115
            c2.e r2 = r2.f36395d
            c2.d[] r4 = r2.f36419S
            r4 = r4[r26]
            c2.d r4 = r4.f36397f
            if (r4 == 0) goto L115
            c2.e r4 = r4.f36395d
            if (r4 == r7) goto L117
        L115:
            r2 = r16
        L117:
            if (r2 == 0) goto L11a
            goto L11d
        L11a:
            r2 = r7
            r17 = 1
        L11d:
            r12 = r7
            r4 = r24
            r9 = r26
            r8 = 8
            r7 = r2
            r2 = r23
            goto L2f
        L129:
            r23 = r2
            r24 = r4
            r26 = r9
            c2.e r2 = r3.f36377b
            if (r2 == 0) goto L13a
            c2.d[] r2 = r2.f36419S
            r2 = r2[r26]
            r2.e()
        L13a:
            c2.e r2 = r3.f36379d
            if (r2 == 0) goto L147
            int r9 = r26 + 1
            c2.d[] r2 = r2.f36419S
            r2 = r2[r9]
            r2.e()
        L147:
            r3.f36378c = r7
            if (r24 != 0) goto L152
            boolean r2 = r3.f36387m
            if (r2 == 0) goto L152
            r3.f36380e = r7
            goto L154
        L152:
            r3.f36380e = r5
        L154:
            boolean r2 = r3.f36389o
            if (r2 == 0) goto L15e
            boolean r2 = r3.f36388n
            if (r2 == 0) goto L15e
            r2 = 1
            goto L15f
        L15e:
            r2 = 0
        L15f:
            r3.f36390p = r2
        L161:
            r2 = 1
            goto L168
        L163:
            r23 = r2
            r18 = 0
            goto L161
        L168:
            r3.f36391q = r2
            if (r10 == 0) goto L17d
            boolean r2 = r10.contains(r5)
            if (r2 == 0) goto L173
            goto L17d
        L173:
            r30 = r13
            r34 = r14
            r17 = 2
            r19 = 0
            goto L6f4
        L17d:
            c2.e r11 = r3.f36378c
            c2.e r12 = r3.f36377b
            c2.e r2 = r3.f36379d
            c2.e r4 = r3.f36380e
            float r6 = r3.f36386k
            c2.e$b[] r7 = r0.f36422V
            r7 = r7[r42]
            c2.e$b r8 = c2.e.b.WRAP_CONTENT
            if (r7 != r8) goto L191
            r7 = 1
            goto L192
        L191:
            r7 = 0
        L192:
            if (r42 != 0) goto L1b8
            int r8 = r4.f36451m0
            if (r8 != 0) goto L19c
            r20 = 1
        L19a:
            r9 = 1
            goto L19f
        L19c:
            r20 = 0
            goto L19a
        L19f:
            if (r8 != r9) goto L1a5
            r17 = r9
        L1a3:
            r9 = 2
            goto L1a8
        L1a5:
            r17 = 0
            goto L1a3
        L1a8:
            if (r8 != r9) goto L1ac
            r8 = 1
            goto L1ad
        L1ac:
            r8 = 0
        L1ad:
            r25 = r7
            r21 = r17
            r24 = r20
            r9 = 0
            r17 = r6
            r6 = r5
            goto L1da
        L1b8:
            r9 = 2
            int r8 = r4.f36453n0
            if (r8 != 0) goto L1c1
            r21 = 1
        L1bf:
            r9 = 1
            goto L1c4
        L1c1:
            r21 = 0
            goto L1bf
        L1c4:
            if (r8 != r9) goto L1cb
            r9 = 1
        L1c7:
            r17 = r6
            r6 = 2
            goto L1cd
        L1cb:
            r9 = 0
            goto L1c7
        L1cd:
            if (r8 != r6) goto L1d1
            r8 = 1
            goto L1d2
        L1d1:
            r8 = 0
        L1d2:
            r6 = r5
            r25 = r7
            r24 = r21
            r21 = r9
            r9 = 0
        L1da:
            c2.d[] r7 = r0.f36419S
            r26 = r7
            if (r9 != 0) goto L2b5
            c2.d[] r7 = r6.f36419S
            r7 = r7[r15]
            if (r8 == 0) goto L1e9
            r28 = 1
            goto L1eb
        L1e9:
            r28 = 4
        L1eb:
            int r30 = r7.e()
            r31 = r8
            c2.e$b[] r8 = r6.f36422V
            r8 = r8[r42]
            r32 = r9
            c2.e$b r9 = c2.e.b.MATCH_CONSTRAINT
            if (r8 != r9) goto L204
            int[] r8 = r6.f36466u
            r8 = r8[r42]
            if (r8 != 0) goto L204
            r33 = 1
            goto L206
        L204:
            r33 = 0
        L206:
            c2.d r8 = r7.f36397f
            if (r8 == 0) goto L212
            if (r6 == r5) goto L212
            int r8 = r8.e()
            int r30 = r8 + r30
        L212:
            r8 = r30
            if (r31 == 0) goto L21c
            if (r6 == r5) goto L21c
            if (r6 == r12) goto L21c
            r28 = 8
        L21c:
            c2.d r10 = r7.f36397f
            if (r10 == 0) goto L25a
            if (r6 != r12) goto L22f
            r30 = r13
            V1.g r13 = r7.f36400i
            V1.g r10 = r10.f36400i
            r34 = r14
            r14 = 6
            r1.f(r13, r10, r8, r14)
            goto L23c
        L22f:
            r30 = r13
            r34 = r14
            V1.g r13 = r7.f36400i
            V1.g r10 = r10.f36400i
            r14 = 8
            r1.f(r13, r10, r8, r14)
        L23c:
            if (r33 == 0) goto L242
            if (r31 != 0) goto L242
            r28 = 5
        L242:
            if (r6 != r12) goto L24e
            if (r31 == 0) goto L24e
            boolean[] r10 = r6.f36421U
            boolean r10 = r10[r42]
            if (r10 == 0) goto L24e
            r10 = 5
            goto L250
        L24e:
            r10 = r28
        L250:
            V1.g r13 = r7.f36400i
            c2.d r7 = r7.f36397f
            V1.g r7 = r7.f36400i
            r1.e(r13, r7, r8, r10)
            goto L25e
        L25a:
            r30 = r13
            r34 = r14
        L25e:
            c2.d[] r7 = r6.f36419S
            if (r25 == 0) goto L28c
            int r8 = r6.f36446j0
            r14 = 8
            if (r8 == r14) goto L27e
            c2.e$b[] r8 = r6.f36422V
            r8 = r8[r42]
            if (r8 != r9) goto L27e
            int r8 = r15 + 1
            r8 = r7[r8]
            V1.g r8 = r8.f36400i
            r9 = r7[r15]
            V1.g r9 = r9.f36400i
            r10 = 0
            r13 = 5
            r1.f(r8, r9, r10, r13)
            goto L27f
        L27e:
            r10 = 0
        L27f:
            r8 = r7[r15]
            V1.g r8 = r8.f36400i
            r9 = r26[r15]
            V1.g r9 = r9.f36400i
            r14 = 8
            r1.f(r8, r9, r10, r14)
        L28c:
            int r8 = r15 + 1
            r7 = r7[r8]
            c2.d r7 = r7.f36397f
            if (r7 == 0) goto L2a2
            c2.e r7 = r7.f36395d
            c2.d[] r8 = r7.f36419S
            r8 = r8[r15]
            c2.d r8 = r8.f36397f
            if (r8 == 0) goto L2a2
            c2.e r8 = r8.f36395d
            if (r8 == r6) goto L2a4
        L2a2:
            r7 = r16
        L2a4:
            if (r7 == 0) goto L2aa
            r6 = r7
            r9 = r32
            goto L2ab
        L2aa:
            r9 = 1
        L2ab:
            r10 = r41
            r13 = r30
            r8 = r31
            r14 = r34
            goto L1da
        L2b5:
            r31 = r8
            r30 = r13
            r34 = r14
            if (r2 == 0) goto L319
            c2.d[] r6 = r11.f36419S
            int r7 = r15 + 1
            r6 = r6[r7]
            c2.d r6 = r6.f36397f
            if (r6 == 0) goto L319
            c2.d[] r6 = r2.f36419S
            r6 = r6[r7]
            c2.e$b[] r8 = r2.f36422V
            r8 = r8[r42]
            c2.e$b r9 = c2.e.b.MATCH_CONSTRAINT
            if (r8 != r9) goto L2ef
            int[] r8 = r2.f36466u
            r8 = r8[r42]
            if (r8 != 0) goto L2ef
            if (r31 != 0) goto L2ef
            c2.d r8 = r6.f36397f
            c2.e r9 = r8.f36395d
            if (r9 != r0) goto L2ef
            V1.g r9 = r6.f36400i
            V1.g r8 = r8.f36400i
            int r10 = r6.e()
            int r10 = -r10
            r13 = 5
            r1.e(r9, r8, r10, r13)
            goto L305
        L2ef:
            r13 = 5
            if (r31 == 0) goto L305
            c2.d r8 = r6.f36397f
            c2.e r9 = r8.f36395d
            if (r9 != r0) goto L305
            V1.g r9 = r6.f36400i
            V1.g r8 = r8.f36400i
            int r10 = r6.e()
            int r10 = -r10
            r14 = 4
            r1.e(r9, r8, r10, r14)
        L305:
            V1.g r8 = r6.f36400i
            c2.d[] r9 = r11.f36419S
            r7 = r9[r7]
            c2.d r7 = r7.f36397f
            V1.g r7 = r7.f36400i
            int r6 = r6.e()
            int r6 = -r6
            r14 = 6
            r1.g(r8, r7, r6, r14)
            goto L31a
        L319:
            r13 = 5
        L31a:
            if (r25 == 0) goto L331
            int r6 = r15 + 1
            r7 = r26[r6]
            V1.g r7 = r7.f36400i
            c2.d[] r8 = r11.f36419S
            r6 = r8[r6]
            V1.g r8 = r6.f36400i
            int r6 = r6.e()
            r14 = 8
            r1.f(r7, r8, r6, r14)
        L331:
            java.util.ArrayList<c2.e> r6 = r3.f36383h
            if (r6 == 0) goto L44d
            int r7 = r6.size()
            r9 = 1
            if (r7 <= r9) goto L44d
            boolean r8 = r3.f36388n
            if (r8 == 0) goto L349
            boolean r8 = r3.f36390p
            if (r8 != 0) goto L349
            int r8 = r3.f36385j
            float r8 = (float) r8
            r17 = r8
        L349:
            r8 = r16
            r14 = r18
            r10 = 0
        L34e:
            if (r10 >= r7) goto L44d
            java.lang.Object r20 = r6.get(r10)
            r9 = r20
            c2.e r9 = (p048c2.e) r9
            float[] r13 = r9.f36455o0
            r13 = r13[r42]
            int r20 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            c2.d[] r0 = r9.f36419S
            r26 = r0
            if (r20 >= 0) goto L37c
            boolean r13 = r3.f36390p
            if (r13 == 0) goto L37a
            int r0 = r15 + 1
            r0 = r26[r0]
            V1.g r0 = r0.f36400i
            r9 = r26[r15]
            V1.g r9 = r9.f36400i
            r20 = r6
            r6 = 4
            r13 = 0
            r1.e(r0, r9, r13, r6)
            goto L393
        L37a:
            r13 = 1065353216(0x3f800000, float:1.0)
        L37c:
            r20 = r6
            r6 = 4
            int r27 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            if (r27 != 0) goto L39d
            int r0 = r15 + 1
            r0 = r26[r0]
            V1.g r0 = r0.f36400i
            r9 = r26[r15]
            V1.g r9 = r9.f36400i
            r6 = 8
            r13 = 0
            r1.e(r0, r9, r13, r6)
        L393:
            r35 = r7
            r32 = r10
            r19 = r13
            r36 = r18
            goto L43f
        L39d:
            r19 = 0
            if (r8 == 0) goto L431
            c2.d[] r6 = r8.f36419S
            r8 = r6[r15]
            V1.g r8 = r8.f36400i
            int r32 = r15 + 1
            r6 = r6[r32]
            V1.g r6 = r6.f36400i
            r0 = r26[r15]
            V1.g r0 = r0.f36400i
            r35 = r7
            r7 = r26[r32]
            V1.g r7 = r7.f36400i
            r26 = r9
            V1.b r9 = r1.l()
            r32 = r10
            r10 = r18
            r9.f23326b = r10
            int r18 = (r17 > r10 ? 1 : (r17 == r10 ? 0 : -1))
            r36 = r10
            r10 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r18 == 0) goto L3cf
            int r18 = (r14 > r13 ? 1 : (r14 == r13 ? 0 : -1))
            if (r18 != 0) goto L3d5
        L3cf:
            r18 = r13
            r13 = r10
            r10 = 1065353216(0x3f800000, float:1.0)
            goto L419
        L3d5:
            int r18 = (r14 > r36 ? 1 : (r14 == r36 ? 0 : -1))
            if (r18 != 0) goto L3e8
            V1.b$a r0 = r9.f23328d
            r7 = 1065353216(0x3f800000, float:1.0)
            r0.j(r8, r7)
            V1.b$a r0 = r9.f23328d
            r0.j(r6, r10)
        L3e5:
            r18 = r13
            goto L42d
        L3e8:
            r10 = 1065353216(0x3f800000, float:1.0)
            if (r27 != 0) goto L3f9
            V1.b$a r6 = r9.f23328d
            r6.j(r0, r10)
            V1.b$a r0 = r9.f23328d
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.j(r7, r6)
            goto L3e5
        L3f9:
            float r14 = r14 / r17
            float r18 = r13 / r17
            float r14 = r14 / r18
            r18 = r13
            V1.b$a r13 = r9.f23328d
            r13.j(r8, r10)
            V1.b$a r8 = r9.f23328d
            r13 = -1082130432(0xffffffffbf800000, float:-1.0)
            r8.j(r6, r13)
            V1.b$a r6 = r9.f23328d
            r6.j(r7, r14)
            V1.b$a r6 = r9.f23328d
            float r7 = -r14
            r6.j(r0, r7)
            goto L42d
        L419:
            V1.b$a r14 = r9.f23328d
            r14.j(r8, r10)
            V1.b$a r8 = r9.f23328d
            r8.j(r6, r13)
            V1.b$a r6 = r9.f23328d
            r6.j(r7, r10)
            V1.b$a r6 = r9.f23328d
            r6.j(r0, r13)
        L42d:
            r1.c(r9)
            goto L43b
        L431:
            r35 = r7
            r26 = r9
            r32 = r10
            r36 = r18
            r18 = r13
        L43b:
            r14 = r18
            r8 = r26
        L43f:
            int r10 = r32 + 1
            r6 = r20
            r7 = r35
            r18 = r36
            r9 = 1
            r13 = 5
            r0 = r39
            goto L34e
        L44d:
            r19 = 0
            if (r12 == 0) goto L456
            if (r12 == r2) goto L45a
            if (r31 == 0) goto L456
            goto L45a
        L456:
            r0 = r2
            r17 = 2
            goto L4ae
        L45a:
            c2.d[] r0 = r5.f36419S
            r0 = r0[r15]
            c2.d[] r3 = r11.f36419S
            int r5 = r15 + 1
            r3 = r3[r5]
            c2.d r0 = r0.f36397f
            if (r0 == 0) goto L46b
            V1.g r0 = r0.f36400i
            goto L46d
        L46b:
            r0 = r16
        L46d:
            c2.d r6 = r3.f36397f
            if (r6 == 0) goto L474
            V1.g r6 = r6.f36400i
            goto L476
        L474:
            r6 = r16
        L476:
            c2.d[] r7 = r12.f36419S
            r7 = r7[r15]
            if (r2 == 0) goto L480
            c2.d[] r3 = r2.f36419S
            r3 = r3[r5]
        L480:
            if (r0 == 0) goto L4a7
            if (r6 == 0) goto L4a7
            if (r42 != 0) goto L48a
            float r4 = r4.f36440g0
        L488:
            r5 = r4
            goto L48d
        L48a:
            float r4 = r4.f36442h0
            goto L488
        L48d:
            int r4 = r7.e()
            int r8 = r3.e()
            V1.g r7 = r7.f36400i
            V1.g r3 = r3.f36400i
            r9 = 7
            r17 = r3
            r3 = r0
            r0 = r2
            r2 = r7
            r7 = r17
            r17 = 2
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
            goto L4aa
        L4a7:
            r0 = r2
            r17 = 2
        L4aa:
            r1 = r40
            goto L69b
        L4ae:
            if (r24 == 0) goto L591
            if (r12 == 0) goto L591
            int r1 = r3.f36385j
            if (r1 <= 0) goto L4bd
            int r2 = r3.f36384i
            if (r2 != r1) goto L4bd
            r25 = 1
            goto L4bf
        L4bd:
            r25 = r19
        L4bf:
            r10 = r12
            r13 = r10
        L4c1:
            if (r10 == 0) goto L4aa
            c2.e[] r1 = r10.f36459q0
            r1 = r1[r42]
            r14 = r1
        L4c8:
            if (r14 == 0) goto L4d5
            int r1 = r14.f36446j0
            r6 = 8
            if (r1 != r6) goto L4d7
            c2.e[] r1 = r14.f36459q0
            r14 = r1[r42]
            goto L4c8
        L4d5:
            r6 = 8
        L4d7:
            if (r14 != 0) goto L4e5
            if (r10 != r0) goto L4dc
            goto L4e5
        L4dc:
            r37 = r5
            r18 = r13
            r29 = 5
            r13 = r6
            goto L584
        L4e5:
            c2.d[] r1 = r10.f36419S
            r2 = r1[r15]
            V1.g r3 = r2.f36400i
            c2.d r4 = r2.f36397f
            if (r4 == 0) goto L4f2
            V1.g r4 = r4.f36400i
            goto L4f4
        L4f2:
            r4 = r16
        L4f4:
            if (r13 == r10) goto L4ff
            c2.d[] r4 = r13.f36419S
            int r7 = r15 + 1
            r4 = r4[r7]
            V1.g r4 = r4.f36400i
            goto L50e
        L4ff:
            if (r10 != r12) goto L50e
            c2.d[] r4 = r5.f36419S
            r4 = r4[r15]
            c2.d r4 = r4.f36397f
            if (r4 == 0) goto L50c
            V1.g r4 = r4.f36400i
            goto L50e
        L50c:
            r4 = r16
        L50e:
            int r2 = r2.e()
            int r7 = r15 + 1
            r8 = r1[r7]
            int r8 = r8.e()
            if (r14 == 0) goto L523
            c2.d[] r9 = r14.f36419S
            r9 = r9[r15]
            V1.g r6 = r9.f36400i
            goto L530
        L523:
            c2.d[] r6 = r11.f36419S
            r6 = r6[r7]
            c2.d r9 = r6.f36397f
            if (r9 == 0) goto L52e
            V1.g r6 = r9.f36400i
            goto L530
        L52e:
            r6 = r16
        L530:
            r1 = r1[r7]
            V1.g r1 = r1.f36400i
            if (r9 == 0) goto L53b
            int r9 = r9.e()
            int r8 = r8 + r9
        L53b:
            c2.d[] r9 = r13.f36419S
            r9 = r9[r7]
            int r9 = r9.e()
            int r9 = r9 + r2
            if (r3 == 0) goto L57c
            if (r4 == 0) goto L57c
            if (r6 == 0) goto L57c
            if (r1 == 0) goto L57c
            if (r10 != r12) goto L556
            c2.d[] r2 = r12.f36419S
            r2 = r2[r15]
            int r9 = r2.e()
        L556:
            if (r10 != r0) goto L560
            c2.d[] r2 = r0.f36419S
            r2 = r2[r7]
            int r8 = r2.e()
        L560:
            r2 = r3
            r3 = r4
            r4 = r9
            if (r25 == 0) goto L569
            r9 = 8
        L567:
            r7 = r5
            goto L56b
        L569:
            r9 = 5
            goto L567
        L56b:
            r5 = 1056964608(0x3f000000, float:0.5)
            r37 = r7
            r18 = r13
            r13 = 8
            r29 = 5
            r7 = r1
            r1 = r40
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
            goto L584
        L57c:
            r37 = r5
            r18 = r13
            r13 = 8
            r29 = 5
        L584:
            int r1 = r10.f36446j0
            if (r1 == r13) goto L58a
            r18 = r10
        L58a:
            r10 = r14
            r13 = r18
            r5 = r37
            goto L4c1
        L591:
            r37 = r5
            r13 = 8
            if (r21 == 0) goto L4aa
            if (r12 == 0) goto L4aa
            int r1 = r3.f36385j
            if (r1 <= 0) goto L5a4
            int r2 = r3.f36384i
            if (r2 != r1) goto L5a4
            r25 = 1
            goto L5a6
        L5a4:
            r25 = r19
        L5a6:
            r10 = r12
            r14 = r10
        L5a8:
            if (r10 == 0) goto L646
            c2.e[] r1 = r10.f36459q0
            r1 = r1[r42]
        L5ae:
            if (r1 == 0) goto L5b9
            int r2 = r1.f36446j0
            if (r2 != r13) goto L5b9
            c2.e[] r1 = r1.f36459q0
            r1 = r1[r42]
            goto L5ae
        L5b9:
            if (r10 == r12) goto L63a
            if (r10 == r0) goto L63a
            if (r1 == 0) goto L63a
            if (r1 != r0) goto L5c3
            r1 = r16
        L5c3:
            c2.d[] r2 = r10.f36419S
            r3 = r2[r15]
            r4 = r2
            V1.g r2 = r3.f36400i
            c2.d[] r5 = r14.f36419S
            int r6 = r15 + 1
            r5 = r5[r6]
            V1.g r5 = r5.f36400i
            int r3 = r3.e()
            r7 = r4[r6]
            int r7 = r7.e()
            if (r1 == 0) goto L5ee
            c2.d[] r4 = r1.f36419S
            r4 = r4[r15]
            V1.g r8 = r4.f36400i
            c2.d r9 = r4.f36397f
            if (r9 == 0) goto L5eb
            V1.g r9 = r9.f36400i
            goto L603
        L5eb:
            r9 = r16
            goto L603
        L5ee:
            c2.d[] r8 = r0.f36419S
            r8 = r8[r15]
            if (r8 == 0) goto L5f7
            V1.g r9 = r8.f36400i
            goto L5f9
        L5f7:
            r9 = r16
        L5f9:
            r4 = r4[r6]
            V1.g r4 = r4.f36400i
            r38 = r9
            r9 = r4
            r4 = r8
            r8 = r38
        L603:
            if (r4 == 0) goto L60a
            int r4 = r4.e()
            int r7 = r7 + r4
        L60a:
            c2.d[] r4 = r14.f36419S
            r4 = r4[r6]
            int r4 = r4.e()
            int r4 = r4 + r3
            r6 = r8
            r8 = r7
            r7 = r9
            if (r25 == 0) goto L61a
            r9 = r13
            goto L61b
        L61a:
            r9 = 4
        L61b:
            if (r2 == 0) goto L631
            if (r5 == 0) goto L631
            if (r6 == 0) goto L631
            if (r7 == 0) goto L631
            r3 = r5
            r5 = 1056964608(0x3f000000, float:0.5)
            r18 = r1
            r28 = 4
            r1 = r40
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
            r2 = r1
            goto L637
        L631:
            r2 = r40
            r18 = r1
            r28 = 4
        L637:
            r1 = r18
            goto L63e
        L63a:
            r2 = r40
            r28 = 4
        L63e:
            int r3 = r10.f36446j0
            if (r3 == r13) goto L643
            r14 = r10
        L643:
            r10 = r1
            goto L5a8
        L646:
            r2 = r40
            c2.d[] r1 = r12.f36419S
            r1 = r1[r15]
            r7 = r37
            c2.d[] r3 = r7.f36419S
            r3 = r3[r15]
            c2.d r3 = r3.f36397f
            c2.d[] r4 = r0.f36419S
            int r5 = r15 + 1
            r10 = r4[r5]
            c2.d[] r4 = r11.f36419S
            r4 = r4[r5]
            c2.d r13 = r4.f36397f
            r9 = 5
            if (r3 == 0) goto L670
            if (r12 == r0) goto L672
            V1.g r4 = r1.f36400i
            V1.g r3 = r3.f36400i
            int r1 = r1.e()
            r2.e(r4, r3, r1, r9)
        L670:
            r1 = r2
            goto L68b
        L672:
            if (r13 == 0) goto L670
            V1.g r2 = r1.f36400i
            V1.g r3 = r3.f36400i
            int r4 = r1.e()
            V1.g r6 = r10.f36400i
            V1.g r7 = r13.f36400i
            int r8 = r10.e()
            r5 = 1056964608(0x3f000000, float:0.5)
            r1 = r40
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
        L68b:
            if (r13 == 0) goto L69b
            if (r12 == r0) goto L69b
            V1.g r2 = r10.f36400i
            V1.g r3 = r13.f36400i
            int r4 = r10.e()
            int r4 = -r4
            r1.e(r2, r3, r4, r9)
        L69b:
            if (r24 != 0) goto L69f
            if (r21 == 0) goto L6f4
        L69f:
            if (r12 == 0) goto L6f4
            if (r12 == r0) goto L6f4
            c2.d[] r2 = r12.f36419S
            r3 = r2[r15]
            if (r0 != 0) goto L6aa
            r0 = r12
        L6aa:
            int r4 = r15 + 1
            c2.d[] r5 = r0.f36419S
            r6 = r5[r4]
            c2.d r7 = r3.f36397f
            if (r7 == 0) goto L6b7
            V1.g r7 = r7.f36400i
            goto L6b9
        L6b7:
            r7 = r16
        L6b9:
            c2.d r8 = r6.f36397f
            if (r8 == 0) goto L6c0
            V1.g r8 = r8.f36400i
            goto L6c2
        L6c0:
            r8 = r16
        L6c2:
            if (r11 == r0) goto L6d2
            c2.d[] r8 = r11.f36419S
            r8 = r8[r4]
            c2.d r8 = r8.f36397f
            if (r8 == 0) goto L6d0
            V1.g r8 = r8.f36400i
            r16 = r8
        L6d0:
            r8 = r16
        L6d2:
            if (r12 != r0) goto L6d6
            r6 = r2[r4]
        L6d6:
            if (r7 == 0) goto L6f4
            if (r8 == 0) goto L6f4
            r0 = r4
            int r4 = r3.e()
            r0 = r5[r0]
            int r0 = r0.e()
            V1.g r2 = r3.f36400i
            V1.g r3 = r6.f36400i
            r9 = 5
            r5 = 1056964608(0x3f000000, float:0.5)
            r6 = r7
            r7 = r3
            r3 = r6
            r6 = r8
            r8 = r0
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
        L6f4:
            int r2 = r23 + 1
            r0 = r39
            r1 = r40
            r10 = r41
            r13 = r30
            r14 = r34
            goto L17
        L702:
            return
    }
}
