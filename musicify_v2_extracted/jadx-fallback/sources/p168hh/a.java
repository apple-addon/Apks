package p168hh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static p128fh.b a(java.lang.String r42, p107eh.a r43, int r44, int r45, java.util.EnumMap r46) throws E8.i {
            r0 = r42
            r1 = r43
            r4 = r46
            r6 = 8
            r7 = 3
            r9 = 4
            boolean r11 = r0.isEmpty()
            if (r11 != 0) goto La93
            eh.a r11 = p107eh.a.QR_CODE
            if (r1 != r11) goto La7f
            if (r44 < 0) goto La5f
            if (r45 < 0) goto La5f
            ih.a r1 = p188ih.a.f59888L
            eh.b r11 = p107eh.b.ERROR_CORRECTION
            boolean r12 = r4.containsKey(r11)
            if (r12 == 0) goto L2e
            java.lang.Object r1 = r4.get(r11)
            java.lang.String r1 = r1.toString()
            ih.a r1 = p188ih.a.valueOf(r1)
        L2e:
            eh.b r11 = p107eh.b.MARGIN
            boolean r12 = r4.containsKey(r11)
            if (r12 == 0) goto L43
            java.lang.Object r11 = r4.get(r11)
            java.lang.String r11 = r11.toString()
            int r11 = java.lang.Integer.parseInt(r11)
            goto L44
        L43:
            r11 = r9
        L44:
            int[] r12 = p209jh.c.f61249a
            eh.b r12 = p107eh.b.GS1_FORMAT
            boolean r13 = r4.containsKey(r12)
            r14 = 0
            if (r13 == 0) goto L5f
            java.lang.Object r12 = r4.get(r12)
            java.lang.String r12 = r12.toString()
            boolean r12 = java.lang.Boolean.parseBoolean(r12)
            if (r12 == 0) goto L5f
            r12 = 1
            goto L60
        L5f:
            r12 = r14
        L60:
            eh.b r13 = p107eh.b.QR_COMPACT
            boolean r15 = r4.containsKey(r13)
            if (r15 == 0) goto L78
            java.lang.Object r13 = r4.get(r13)
            java.lang.String r13 = r13.toString()
            boolean r13 = java.lang.Boolean.parseBoolean(r13)
            if (r13 == 0) goto L78
            r13 = 1
            goto L79
        L78:
            r13 = r14
        L79:
            eh.b r15 = p107eh.b.CHARACTER_SET
            boolean r16 = r4.containsKey(r15)
            r17 = 2
            java.nio.charset.Charset r8 = p209jh.c.f61250b
            if (r16 == 0) goto L94
            java.lang.Object r15 = r4.get(r15)
            java.lang.String r15 = r15.toString()
            java.nio.charset.Charset r15 = java.nio.charset.Charset.forName(r15)
        L91:
            r18 = 1
            goto L96
        L94:
            r15 = r8
            goto L91
        L96:
            r19 = 2147483647(0x7fffffff, float:NaN)
            if (r13 == 0) goto L178
            boolean r8 = r15.equals(r8)
            if (r8 == 0) goto La2
            r15 = 0
        La2:
            jh.e r8 = new jh.e
            r8.<init>(r0, r15, r12, r1)
            jh.e$d r0 = jh.e.d.SMALL
            ih.c r0 = p209jh.e.e(r0)
            jh.e$d r12 = jh.e.d.MEDIUM
            ih.c r12 = p209jh.e.e(r12)
            jh.e$d r13 = jh.e.d.LARGE
            ih.c r13 = p209jh.e.e(r13)
            ih.c[] r0 = new p188ih.c[]{r0, r12, r13}
            r12 = r0[r14]
            jh.e$c r12 = r8.d(r12)
            r13 = r0[r18]
            jh.e$c r13 = r8.d(r13)
            r15 = r0[r17]
            jh.e$c r15 = r8.d(r15)
            jh.e$c[] r12 = new jh.e.c[]{r12, r13, r15}
            r13 = r14
            r14 = r19
            r15 = -1
        Ld7:
            if (r13 >= r7) goto Lf6
            r20 = r7
            r7 = r12[r13]
            ih.c r5 = r7.f61269b
            int r5 = r7.a(r5)
            r7 = r0[r13]
            ih.a r10 = r8.f61259d
            boolean r7 = p209jh.c.c(r5, r7, r10)
            if (r7 == 0) goto Lf1
            if (r5 >= r14) goto Lf1
            r14 = r5
            r15 = r13
        Lf1:
            int r13 = r13 + 1
            r7 = r20
            goto Ld7
        Lf6:
            r20 = r7
            if (r15 < 0) goto L170
            r0 = r12[r15]
            fh.a r5 = new fh.a
            r5.<init>()
            java.util.ArrayList r7 = r0.f61268a
            java.util.Iterator r7 = r7.iterator()
        L107:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L16a
            java.lang.Object r8 = r7.next()
            jh.e$c$a r8 = (jh.e.c.a) r8
            ih.b r10 = r8.f61271a
            int r12 = r10.a()
            r5.b(r12, r9)
            jh.e$c r12 = r8.f61275e
            int r13 = r8.f61274d
            if (r13 <= 0) goto L12f
            int r14 = r8.a()
            ih.c r15 = r12.f61269b
            int r15 = r10.e(r15)
            r5.b(r14, r15)
        L12f:
            ih.b r14 = p188ih.b.ECI
            int r15 = r8.f61273c
            if (r10 != r14) goto L14d
            jh.e r8 = r12.f61270c
            fh.d r8 = r8.f61258c
            java.nio.charset.CharsetEncoder[] r8 = r8.f58165a
            r8 = r8[r15]
            java.nio.charset.Charset r8 = r8.charset()
            fh.c r8 = p128fh.c.a(r8)
            int r8 = r8.g()
            r5.b(r8, r6)
            goto L107
        L14d:
            if (r13 <= 0) goto L107
            jh.e r14 = r12.f61270c
            java.lang.String r14 = r14.f61256a
            int r8 = r8.f61272b
            int r13 = r13 + r8
            java.lang.String r8 = r14.substring(r8, r13)
            jh.e r12 = r12.f61270c
            fh.d r12 = r12.f61258c
            java.nio.charset.CharsetEncoder[] r12 = r12.f58165a
            r12 = r12[r15]
            java.nio.charset.Charset r12 = r12.charset()
            p209jh.c.a(r8, r10, r5, r12)
            goto L107
        L16a:
            ih.c r0 = r0.f61269b
            r16 = r6
            goto L2b9
        L170:
            E8.i r0 = new E8.i
            java.lang.String r1 = "Data too big for any version"
            r0.<init>(r1)
            throw r0
        L178:
            r20 = r7
            java.nio.charset.Charset r5 = p128fh.e.f58168b
            boolean r5 = r5.equals(r15)
            if (r5 == 0) goto L18b
            boolean r5 = p209jh.c.b(r0)
            if (r5 == 0) goto L18b
            ih.b r5 = p188ih.b.KANJI
            goto L1c5
        L18b:
            r5 = 0
            r7 = 0
            r8 = 0
        L18e:
            int r10 = r0.length()
            if (r5 >= r10) goto L1b9
            char r10 = r0.charAt(r5)
            r13 = 48
            if (r10 < r13) goto L1a3
            r13 = 57
            if (r10 > r13) goto L1a3
            r8 = r18
            goto L1b3
        L1a3:
            r7 = 96
            if (r10 >= r7) goto L1ad
            int[] r7 = p209jh.c.f61249a
            r7 = r7[r10]
        L1ab:
            r10 = -1
            goto L1af
        L1ad:
            r7 = -1
            goto L1ab
        L1af:
            if (r7 == r10) goto L1b6
            r7 = r18
        L1b3:
            int r5 = r5 + 1
            goto L18e
        L1b6:
            ih.b r5 = p188ih.b.BYTE
            goto L1c5
        L1b9:
            if (r7 == 0) goto L1be
            ih.b r5 = p188ih.b.ALPHANUMERIC
            goto L1c5
        L1be:
            if (r8 == 0) goto L1c3
            ih.b r5 = p188ih.b.NUMERIC
            goto L1c5
        L1c3:
            ih.b r5 = p188ih.b.BYTE
        L1c5:
            fh.a r7 = new fh.a
            r7.<init>()
            ih.b r8 = p188ih.b.BYTE
            if (r5 != r8) goto L1e6
            if (r16 == 0) goto L1e6
            fh.c r10 = p128fh.c.a(r15)
            if (r10 == 0) goto L1e6
            ih.b r13 = p188ih.b.ECI
            int r13 = r13.a()
            r7.b(r13, r9)
            int r10 = r10.g()
            r7.b(r10, r6)
        L1e6:
            if (r12 == 0) goto L1f1
            ih.b r10 = p188ih.b.FNC1_FIRST_POSITION
            int r10 = r10.a()
            r7.b(r10, r9)
        L1f1:
            int r10 = r5.a()
            r7.b(r10, r9)
            fh.a r10 = new fh.a
            r10.<init>()
            p209jh.c.a(r0, r5, r10, r15)
            eh.b r12 = p107eh.b.QR_VERSION
            boolean r13 = r4.containsKey(r12)
            if (r13 == 0) goto L231
            java.lang.Object r12 = r4.get(r12)
            java.lang.String r12 = r12.toString()
            int r12 = java.lang.Integer.parseInt(r12)
            ih.c r12 = p188ih.c.a(r12)
            int r13 = r7.f58159b
            int r14 = r5.e(r12)
            int r14 = r14 + r13
            int r13 = r10.f58159b
            int r14 = r14 + r13
            boolean r13 = p209jh.c.c(r14, r12, r1)
            if (r13 == 0) goto L229
            goto L26c
        L229:
            E8.i r0 = new E8.i
            java.lang.String r1 = "Data too big for requested version"
            r0.<init>(r1)
            throw r0
        L231:
            ih.c r12 = p188ih.c.a(r18)
            int r13 = r7.f58159b
            int r12 = r5.e(r12)
            int r12 = r12 + r13
            int r13 = r10.f58159b
            int r12 = r12 + r13
            r13 = r18
        L241:
            java.lang.String r14 = "Data too big"
            r15 = 40
            if (r13 > r15) goto La59
            ih.c r15 = p188ih.c.a(r13)
            boolean r16 = p209jh.c.c(r12, r15, r1)
            if (r16 == 0) goto La45
            int r12 = r7.f58159b
            int r13 = r5.e(r15)
            int r13 = r13 + r12
            int r12 = r10.f58159b
            int r13 = r13 + r12
            r12 = r18
            r15 = 40
        L25f:
            if (r12 > r15) goto La3f
            ih.c r15 = p188ih.c.a(r12)
            boolean r16 = p209jh.c.c(r13, r15, r1)
            if (r16 == 0) goto La29
            r12 = r15
        L26c:
            fh.a r13 = new fh.a
            r13.<init>()
            int r14 = r7.f58159b
            int r15 = r13.f58159b
            int r15 = r15 + r14
            r13.c(r15)
            r15 = 0
        L27a:
            if (r15 >= r14) goto L28a
            r16 = r6
            boolean r6 = r7.e(r15)
            r13.a(r6)
            int r15 = r15 + 1
            r6 = r16
            goto L27a
        L28a:
            r16 = r6
            if (r5 != r8) goto L293
            int r0 = r10.f()
            goto L297
        L293:
            int r0 = r0.length()
        L297:
            int r5 = r5.e(r12)
            int r6 = r18 << r5
            if (r0 >= r6) goto La0b
            r13.b(r0, r5)
            int r0 = r10.f58159b
            int r5 = r13.f58159b
            int r5 = r5 + r0
            r13.c(r5)
            r5 = 0
        L2ab:
            if (r5 >= r0) goto L2b7
            boolean r6 = r10.e(r5)
            r13.a(r6)
            int r5 = r5 + 1
            goto L2ab
        L2b7:
            r0 = r12
            r5 = r13
        L2b9:
            ih.c$b[] r6 = r0.f59893b
            int r7 = r1.ordinal()
            r6 = r6[r7]
            ih.c$a[] r7 = r6.f59898b
            int r8 = r7.length
            r10 = 0
            r12 = 0
        L2c6:
            if (r10 >= r8) goto L2d0
            r13 = r7[r10]
            int r13 = r13.f59895a
            int r12 = r12 + r13
            int r10 = r10 + 1
            goto L2c6
        L2d0:
            int r7 = r6.f59897a
            int r12 = r12 * r7
            int r7 = r0.f59894c
            int r8 = r7 - r12
            int r10 = r8 * 8
            int r12 = r5.f58159b
            if (r12 > r10) goto L9e9
            r12 = 0
        L2de:
            if (r12 >= r9) goto L2eb
            int r13 = r5.f58159b
            if (r13 >= r10) goto L2eb
            r13 = 0
            r5.a(r13)
            int r12 = r12 + 1
            goto L2de
        L2eb:
            r13 = 0
            int r12 = r5.f58159b
            r12 = r12 & 7
            if (r12 <= 0) goto L2ff
            r14 = r16
        L2f4:
            if (r12 >= r14) goto L2ff
            r5.a(r13)
            int r12 = r12 + 1
            r13 = 0
            r14 = 8
            goto L2f4
        L2ff:
            int r12 = r5.f()
            int r12 = r8 - r12
            r13 = 0
        L306:
            if (r13 >= r12) goto L31a
            r15 = r13 & 1
            if (r15 != 0) goto L311
            r14 = 236(0xec, float:3.31E-43)
        L30e:
            r15 = 8
            goto L314
        L311:
            r14 = 17
            goto L30e
        L314:
            r5.b(r14, r15)
            int r13 = r13 + 1
            goto L306
        L31a:
            int r12 = r5.f58159b
            if (r12 != r10) goto L9e1
            ih.c$a[] r6 = r6.f59898b
            int r10 = r6.length
            r12 = 0
            r13 = 0
        L323:
            if (r12 >= r10) goto L32d
            r15 = r6[r12]
            int r15 = r15.f59895a
            int r13 = r13 + r15
            int r12 = r12 + 1
            goto L323
        L32d:
            int r6 = r5.f()
            if (r6 != r8) goto L9d9
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r13)
            r23 = r9
            r9 = 0
            r10 = 0
            r12 = 0
            r15 = 0
        L33e:
            if (r10 >= r13) goto L6a8
            r24 = r11
            r14 = r18
            r42 = 17
            int[] r11 = new int[r14]
            r25 = r11
            int[] r11 = new int[r14]
            if (r10 >= r13) goto L6a0
            int r26 = r7 % r13
            r18 = r14
            int r14 = r13 - r26
            int r27 = r7 / r13
            int r28 = r27 + 1
            int r29 = r8 / r13
            int r30 = r29 + 1
            r31 = r11
            int r11 = r27 - r29
            int r3 = r28 - r30
            if (r11 != r3) goto L698
            r27 = r3
            int r3 = r14 + r26
            if (r13 != r3) goto L690
            int r3 = r29 + r11
            int r3 = r3 * r14
            int r28 = r30 + r27
            int r28 = r28 * r26
            int r3 = r28 + r3
            if (r7 != r3) goto L688
            if (r10 >= r14) goto L37d
            r3 = 0
            r25[r3] = r29
            r31[r3] = r11
            goto L382
        L37d:
            r3 = 0
            r25[r3] = r30
            r31[r3] = r27
        L382:
            r11 = r25[r3]
            byte[] r3 = new byte[r11]
            r14 = 8
            int r16 = r12 * 8
            r14 = 0
        L38b:
            if (r14 >= r11) goto L3c0
            r27 = r10
            r26 = r13
            r28 = r14
            r14 = r16
            r10 = 0
            r13 = 0
        L397:
            r2 = 8
            if (r10 >= r2) goto L3b1
            boolean r2 = r5.e(r14)
            if (r2 == 0) goto L3aa
            int r2 = 7 - r10
            r18 = 1
            int r2 = r18 << r2
            r2 = r2 | r13
            r13 = r2
            goto L3ac
        L3aa:
            r18 = 1
        L3ac:
            int r14 = r14 + 1
            int r10 = r10 + 1
            goto L397
        L3b1:
            r18 = 1
            byte r2 = (byte) r13
            r3[r28] = r2
            int r2 = r28 + 1
            r16 = r14
            r13 = r26
            r10 = r27
            r14 = r2
            goto L38b
        L3c0:
            r27 = r10
            r26 = r13
            r13 = 0
            r2 = r31[r13]
            int r10 = r11 + r2
            int[] r13 = new int[r10]
            r14 = 0
        L3cc:
            if (r14 >= r11) goto L3db
            r28 = r10
            r10 = r3[r14]
            r10 = r10 & 255(0xff, float:3.57E-43)
            r13[r14] = r10
            r10 = 1
            int r14 = r14 + r10
            r10 = r28
            goto L3cc
        L3db:
            r28 = r10
            r10 = 1
            gh.a r14 = p149gh.a.f58853g
            r18 = r10
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r29 = r5
            gh.b r5 = new gh.b
            r30 = r1
            int[] r1 = new int[]{r18}
            r5.<init>(r14, r1)
            r10.add(r5)
            if (r2 == 0) goto L680
            int r1 = r28 - r2
            if (r1 <= 0) goto L678
            int r5 = r10.size()
            java.lang.String r4 = "GenericGFPolys do not have same GenericGF field"
            if (r2 < r5) goto L4e4
            r5 = r18
            java.lang.Object r18 = J3.C1330c.b(r5, r10)
            gh.b r18 = (p149gh.b) r18
            int r28 = r10.size()
            r31 = r18
            r18 = r5
            r5 = r28
        L417:
            if (r5 > r2) goto L4e4
            int r28 = r5 + (-1)
            r32 = r5
            int r5 = r14.f58859f
            int r28 = r28 + r5
            int[] r5 = r14.f58854a
            r5 = r5[r28]
            r28 = r0
            r0 = r18
            int[] r5 = new int[]{r0, r5}
            r18 = r0
            r0 = 0
            r33 = r5[r0]
            if (r33 != 0) goto L465
            r43 = r0
            r33 = r7
            r7 = r17
            r0 = r18
        L43c:
            if (r0 >= r7) goto L447
            r17 = r5[r0]
            if (r17 != 0) goto L447
            int r0 = r0 + 1
            r18 = 1
            goto L43c
        L447:
            if (r0 != r7) goto L454
            int[] r5 = new int[]{r43}
            r34 = r8
            r35 = r12
            r12 = r43
            goto L46c
        L454:
            r17 = r7
            int r7 = 2 - r0
            r34 = r8
            int[] r8 = new int[r7]
            r35 = r12
            r12 = r43
            java.lang.System.arraycopy(r5, r0, r8, r12, r7)
            r5 = r8
            goto L46c
        L465:
            r33 = r7
            r34 = r8
            r35 = r12
            r12 = r0
        L46c:
            r31.getClass()
            r0 = r31
            gh.a r7 = r0.f58860a
            boolean r8 = r7.equals(r14)
            if (r8 == 0) goto L4de
            boolean r8 = r0.c()
            if (r8 != 0) goto L483
            r8 = r5[r12]
            if (r8 != 0) goto L486
        L483:
            r18 = 1
            goto L4c7
        L486:
            int[] r0 = r0.f58861b
            int r8 = r0.length
            int r12 = r5.length
            int r31 = r8 + r12
            r36 = r0
            r18 = 1
            int r0 = r31 + (-1)
            int[] r0 = new int[r0]
            r31 = r5
            r5 = 0
        L497:
            if (r5 >= r8) goto L4be
            r37 = r5
            r5 = r36[r37]
            r38 = r8
            r8 = 0
        L4a0:
            if (r8 >= r12) goto L4b7
            int r39 = r37 + r8
            r40 = r0[r39]
            r41 = r8
            r8 = r31[r41]
            int r8 = r7.a(r5, r8)
            r8 = r40 ^ r8
            r0[r39] = r8
            r18 = 1
            int r8 = r41 + 1
            goto L4a0
        L4b7:
            r18 = 1
            int r5 = r37 + 1
            r8 = r38
            goto L497
        L4be:
            r18 = 1
            gh.b r5 = new gh.b
            r5.<init>(r7, r0)
            r0 = r5
            goto L4c9
        L4c7:
            gh.b r0 = r7.f58856c
        L4c9:
            r10.add(r0)
            int r5 = r32 + 1
            r31 = r0
            r0 = r28
            r7 = r33
            r8 = r34
            r12 = r35
            r17 = 2
            r18 = 1
            goto L417
        L4de:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r4)
            throw r0
        L4e4:
            r28 = r0
            r33 = r7
            r34 = r8
            r35 = r12
            java.lang.Object r0 = r10.get(r2)
            gh.b r0 = (p149gh.b) r0
            int[] r5 = new int[r1]
            r12 = 0
            java.lang.System.arraycopy(r13, r12, r5, r12, r1)
            if (r1 == 0) goto L672
            r10 = 1
            if (r1 <= r10) goto L519
            r7 = r5[r12]
            if (r7 != 0) goto L519
            r7 = r10
        L502:
            if (r7 >= r1) goto L50a
            r8 = r5[r7]
            if (r8 != 0) goto L50a
            int r7 = r7 + r10
            goto L502
        L50a:
            if (r7 != r1) goto L511
            int[] r5 = new int[]{r12}
            goto L519
        L511:
            int r8 = r1 - r7
            int[] r10 = new int[r8]
            java.lang.System.arraycopy(r5, r7, r10, r12, r8)
            r5 = r10
        L519:
            if (r2 < 0) goto L66c
            int r7 = r5.length
            int r8 = r7 + r2
            int[] r8 = new int[r8]
            r10 = 0
        L521:
            if (r10 >= r7) goto L532
            r12 = r5[r10]
            r31 = r1
            r1 = 1
            int r12 = r14.a(r12, r1)
            r8[r10] = r12
            int r10 = r10 + r1
            r1 = r31
            goto L521
        L532:
            r31 = r1
            gh.b r1 = new gh.b
            r1.<init>(r14, r8)
            gh.a r5 = r0.f58860a
            boolean r5 = r14.equals(r5)
            if (r5 == 0) goto L666
            boolean r4 = r0.c()
            if (r4 != 0) goto L65e
            int r4 = r0.b()
            int[] r5 = r0.f58861b
            int r7 = r5.length
            r18 = 1
            int r7 = r7 + (-1)
            int r7 = r7 - r4
            r4 = r5[r7]
            if (r4 == 0) goto L658
            int[] r7 = r14.f58855b
            r4 = r7[r4]
            int r7 = r14.f58857d
            int r7 = r7 - r4
            int r7 = r7 + (-1)
            int[] r4 = r14.f58854a
            r4 = r4[r7]
            gh.b r7 = r14.f58856c
            r8 = r7
        L567:
            int r10 = r1.b()
            int r12 = r0.b()
            if (r10 < r12) goto L5f7
            boolean r10 = r1.c()
            if (r10 != 0) goto L5f7
            int r10 = r1.b()
            int r12 = r0.b()
            int r10 = r10 - r12
            int r12 = r1.b()
            r32 = r7
            int[] r7 = r1.f58861b
            r36 = r10
            int r10 = r7.length
            r18 = 1
            int r10 = r10 + (-1)
            int r10 = r10 - r12
            r7 = r7[r10]
            int r7 = r14.a(r7, r4)
            if (r36 < 0) goto L5f1
            gh.a r10 = r0.f58860a
            if (r7 != 0) goto L5a5
            gh.b r10 = r10.f58856c
            r37 = r0
            r38 = r4
            r18 = 1
            goto L5c8
        L5a5:
            int r12 = r5.length
            r37 = r0
            int r0 = r12 + r36
            int[] r0 = new int[r0]
            r38 = r4
            r4 = 0
        L5af:
            if (r4 >= r12) goto L5c0
            r39 = r4
            r4 = r5[r39]
            int r4 = r10.a(r4, r7)
            r0[r39] = r4
            r18 = 1
            int r4 = r39 + 1
            goto L5af
        L5c0:
            r18 = 1
            gh.b r4 = new gh.b
            r4.<init>(r10, r0)
            r10 = r4
        L5c8:
            if (r36 < 0) goto L5eb
            if (r7 != 0) goto L5cf
            r4 = r32
            goto L5db
        L5cf:
            int r0 = r36 + 1
            int[] r0 = new int[r0]
            r12 = 0
            r0[r12] = r7
            gh.b r4 = new gh.b
            r4.<init>(r14, r0)
        L5db:
            gh.b r8 = r8.a(r4)
            gh.b r1 = r1.a(r10)
            r7 = r32
            r0 = r37
            r4 = r38
            goto L567
        L5eb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L5f1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L5f7:
            gh.b[] r0 = new p149gh.b[]{r8, r1}
            r18 = 1
            r0 = r0[r18]
            int[] r0 = r0.f58861b
            int r1 = r0.length
            int r1 = r2 - r1
            r4 = 0
        L605:
            if (r4 >= r1) goto L611
            int r5 = r31 + r4
            r12 = 0
            r13[r5] = r12
            int r4 = r4 + 1
            r18 = 1
            goto L605
        L611:
            r12 = 0
            int r1 = r31 + r1
            int r4 = r0.length
            java.lang.System.arraycopy(r0, r12, r13, r1, r4)
            byte[] r0 = new byte[r2]
            r1 = 0
        L61b:
            if (r1 >= r2) goto L629
            int r4 = r11 + r1
            r4 = r13[r4]
            byte r4 = (byte) r4
            r0[r1] = r4
            r18 = 1
            int r1 = r1 + 1
            goto L61b
        L629:
            r18 = 1
            jh.a r1 = new jh.a
            r1.<init>(r3, r0)
            r6.add(r1)
            int r15 = java.lang.Math.max(r15, r11)
            int r9 = java.lang.Math.max(r9, r2)
            r12 = 0
            r0 = r25[r12]
            int r12 = r35 + r0
            int r10 = r27 + 1
            r4 = r46
            r11 = r24
            r13 = r26
            r0 = r28
            r5 = r29
            r1 = r30
            r7 = r33
            r8 = r34
            r17 = 2
            r18 = 1
            goto L33e
        L658:
            java.lang.ArithmeticException r0 = new java.lang.ArithmeticException
            r0.<init>()
            throw r0
        L65e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Divide by 0"
            r0.<init>(r1)
            throw r0
        L666:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r4)
            throw r0
        L66c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L672:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L678:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "No data bytes provided"
            r0.<init>(r1)
            throw r0
        L680:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "No error correction bytes"
            r0.<init>(r1)
            throw r0
        L688:
            E8.i r0 = new E8.i
            java.lang.String r1 = "Total bytes mismatch"
            r0.<init>(r1)
            throw r0
        L690:
            E8.i r0 = new E8.i
            java.lang.String r1 = "RS blocks mismatch"
            r0.<init>(r1)
            throw r0
        L698:
            E8.i r0 = new E8.i
            java.lang.String r1 = "EC bytes mismatch"
            r0.<init>(r1)
            throw r0
        L6a0:
            E8.i r0 = new E8.i
            java.lang.String r1 = "Block ID too large"
            r0.<init>(r1)
            throw r0
        L6a8:
            r28 = r0
            r30 = r1
            r33 = r7
            r7 = r8
            r24 = r11
            r42 = 17
            if (r7 != r12) goto L9d1
            fh.a r0 = new fh.a
            r0.<init>()
            r13 = 0
        L6bb:
            if (r13 >= r15) goto L6df
            java.util.Iterator r1 = r6.iterator()
        L6c1:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L6da
            java.lang.Object r2 = r1.next()
            jh.a r2 = (p209jh.a) r2
            byte[] r2 = r2.f61244a
            int r3 = r2.length
            if (r13 >= r3) goto L6c1
            r2 = r2[r13]
            r14 = 8
            r0.b(r2, r14)
            goto L6c1
        L6da:
            r18 = 1
            int r13 = r13 + 1
            goto L6bb
        L6df:
            r13 = 0
        L6e0:
            if (r13 >= r9) goto L704
            java.util.Iterator r1 = r6.iterator()
        L6e6:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L6ff
            java.lang.Object r2 = r1.next()
            jh.a r2 = (p209jh.a) r2
            byte[] r2 = r2.f61245b
            int r3 = r2.length
            if (r13 >= r3) goto L6e6
            r2 = r2[r13]
            r14 = 8
            r0.b(r2, r14)
            goto L6e6
        L6ff:
            r18 = 1
            int r13 = r13 + 1
            goto L6e0
        L704:
            int r1 = r0.f()
            r2 = r33
            if (r2 != r1) goto L9b3
            r12 = r28
            int r1 = r12.f59892a
            int r1 = r1 * 4
            int r1 = r1 + 17
            jh.b r2 = new jh.b
            r2.<init>(r1, r1)
            eh.b r1 = p107eh.b.QR_MASK_PATTERN
            r4 = r46
            boolean r3 = r4.containsKey(r1)
            if (r3 == 0) goto L73b
            java.lang.Object r1 = r4.get(r1)
            java.lang.String r1 = r1.toString()
            int r10 = java.lang.Integer.parseInt(r1)
            if (r10 < 0) goto L737
            r14 = 8
            if (r10 >= r14) goto L737
            r1 = 1
            goto L738
        L737:
            r1 = 0
        L738:
            if (r1 == 0) goto L73b
            goto L73c
        L73b:
            r10 = -1
        L73c:
            int r1 = r2.f61247b
            int r3 = r2.f61248c
            r6 = -1
            if (r10 != r6) goto L8eb
            r10 = r6
            r4 = r19
            r13 = 0
        L747:
            r15 = 8
            if (r13 >= r15) goto L8eb
            r9 = r30
            p209jh.d.a(r0, r9, r12, r13, r2)
            r14 = 1
            int r5 = O1.q.f(r2, r14)
            r11 = 0
            int r6 = O1.q.f(r2, r11)
            int r6 = r6 + r5
            r5 = r11
            r7 = r5
        L75d:
            int r8 = r3 + (-1)
            byte[][] r11 = r2.f61246a
            if (r5 >= r8) goto L792
            r8 = r11[r5]
            r18 = r14
            r14 = 0
        L768:
            int r15 = r1 + (-1)
            if (r14 >= r15) goto L789
            r15 = r8[r14]
            int r19 = r14 + 1
            r22 = r5
            r5 = r8[r19]
            if (r15 != r5) goto L784
            int r5 = r22 + 1
            r5 = r11[r5]
            r14 = r5[r14]
            if (r15 != r14) goto L784
            r5 = r5[r19]
            if (r15 != r5) goto L784
            int r7 = r7 + 1
        L784:
            r14 = r19
            r5 = r22
            goto L768
        L789:
            r22 = r5
            int r5 = r22 + 1
            r11 = 0
            r14 = 1
            r15 = 8
            goto L75d
        L792:
            int r7 = r7 * 3
            int r7 = r7 + r6
            r5 = 0
            r6 = 0
        L797:
            if (r5 >= r3) goto L8aa
            r8 = 0
        L79a:
            if (r8 >= r1) goto L89c
            r14 = r11[r5]
            int r15 = r8 + 6
            r42 = r6
            if (r15 >= r1) goto L80c
            r6 = r14[r8]
            r46 = r7
            r7 = 1
            if (r6 != r7) goto L80e
            int r6 = r8 + 1
            r6 = r14[r6]
            if (r6 != 0) goto L80e
            r17 = 2
            int r6 = r8 + 2
            r6 = r14[r6]
            if (r6 != r7) goto L80e
            int r6 = r8 + 3
            r6 = r14[r6]
            if (r6 != r7) goto L80e
            int r6 = r8 + 4
            r6 = r14[r6]
            if (r6 != r7) goto L80e
            int r6 = r8 + 5
            r6 = r14[r6]
            if (r6 != 0) goto L80e
            r6 = r14[r15]
            if (r6 != r7) goto L80e
            int r6 = r8 + (-4)
            if (r6 < 0) goto L7e2
            int r15 = r14.length
            if (r15 >= r8) goto L7d7
            goto L7e2
        L7d7:
            if (r6 >= r8) goto L7e0
            r15 = r14[r6]
            if (r15 != r7) goto L7de
            goto L7e2
        L7de:
            int r6 = r6 + r7
            goto L7d7
        L7e0:
            r6 = 1
            goto L7e3
        L7e2:
            r6 = 0
        L7e3:
            if (r6 != 0) goto L807
            int r6 = r8 + 7
            int r7 = r8 + 11
            if (r6 < 0) goto L7ee
            int r15 = r14.length
            if (r15 >= r7) goto L7f0
        L7ee:
            r6 = 1
            goto L802
        L7f0:
            if (r6 >= r7) goto L7fe
            r15 = r14[r6]
            r19 = r6
            r6 = 1
            if (r15 != r6) goto L7fa
            goto L802
        L7fa:
            int r15 = r19 + 1
            r6 = r15
            goto L7f0
        L7fe:
            r6 = 1
            r18 = r6
            goto L804
        L802:
            r18 = 0
        L804:
            if (r18 == 0) goto L80e
            goto L808
        L807:
            r6 = 1
        L808:
            int r7 = r42 + 1
            r6 = r7
            goto L810
        L80c:
            r46 = r7
        L80e:
            r6 = r42
        L810:
            int r7 = r5 + 6
            if (r7 >= r3) goto L892
            r14 = r11[r5]
            r14 = r14[r8]
            r15 = 1
            if (r14 != r15) goto L88e
            int r14 = r5 + 1
            r14 = r11[r14]
            r14 = r14[r8]
            if (r14 != 0) goto L88e
            r17 = 2
            int r14 = r5 + 2
            r14 = r11[r14]
            r14 = r14[r8]
            if (r14 != r15) goto L88e
            int r14 = r5 + 3
            r14 = r11[r14]
            r14 = r14[r8]
            if (r14 != r15) goto L88e
            int r14 = r5 + 4
            r14 = r11[r14]
            r14 = r14[r8]
            if (r14 != r15) goto L88e
            int r14 = r5 + 5
            r14 = r11[r14]
            r14 = r14[r8]
            if (r14 != 0) goto L88e
            r7 = r11[r7]
            r7 = r7[r8]
            if (r7 != r15) goto L88e
            int r7 = r5 + (-4)
            if (r7 < 0) goto L85b
            int r14 = r11.length
            if (r14 >= r5) goto L853
            goto L85b
        L853:
            if (r7 >= r5) goto L85f
            r14 = r11[r7]
            r14 = r14[r8]
            if (r14 != r15) goto L85d
        L85b:
            r7 = 0
            goto L860
        L85d:
            int r7 = r7 + r15
            goto L853
        L85f:
            r7 = 1
        L860:
            if (r7 != 0) goto L889
            int r7 = r5 + 7
            int r14 = r5 + 11
            if (r7 < 0) goto L86b
            int r15 = r11.length
            if (r15 >= r14) goto L86f
        L86b:
            r19 = r5
            r5 = 1
            goto L87a
        L86f:
            if (r7 >= r14) goto L881
            r15 = r11[r7]
            r15 = r15[r8]
            r19 = r5
            r5 = 1
            if (r15 != r5) goto L87d
        L87a:
            r18 = 0
            goto L886
        L87d:
            int r7 = r7 + r5
            r5 = r19
            goto L86f
        L881:
            r19 = r5
            r5 = 1
            r18 = r5
        L886:
            if (r18 == 0) goto L895
            goto L88c
        L889:
            r19 = r5
            r5 = 1
        L88c:
            int r6 = r6 + r5
            goto L895
        L88e:
            r19 = r5
            r5 = r15
            goto L895
        L892:
            r19 = r5
            r5 = 1
        L895:
            int r8 = r8 + r5
            r7 = r46
            r5 = r19
            goto L79a
        L89c:
            r19 = r5
            r42 = r6
            r46 = r7
            r5 = 1
            int r6 = r19 + 1
            r5 = r6
            r6 = r42
            goto L797
        L8aa:
            r46 = r7
            r21 = 40
            int r6 = r6 * 40
            int r6 = r6 + r46
            r5 = 0
            r7 = 0
        L8b4:
            if (r5 >= r3) goto L8ce
            r8 = r11[r5]
            r14 = 0
        L8b9:
            if (r14 >= r1) goto L8c7
            r15 = r8[r14]
            r19 = r5
            r5 = 1
            if (r15 != r5) goto L8c3
            int r7 = r7 + r5
        L8c3:
            int r14 = r14 + r5
            r5 = r19
            goto L8b9
        L8c7:
            r19 = r5
            r5 = 1
            int r8 = r19 + 1
            r5 = r8
            goto L8b4
        L8ce:
            int r5 = r3 * r1
            r17 = 2
            int r7 = r7 * 2
            int r7 = r7 - r5
            int r7 = java.lang.Math.abs(r7)
            int r7 = r7 * 10
            int r7 = r7 / r5
            int r7 = r7 * 10
            int r7 = r7 + r6
            if (r7 >= r4) goto L8e3
            r4 = r7
            r10 = r13
        L8e3:
            r18 = 1
            int r13 = r13 + 1
            r30 = r9
            goto L747
        L8eb:
            r9 = r30
            p209jh.d.a(r0, r9, r12, r10, r2)
            r17 = 2
            int r11 = r24 * 2
            int r0 = r1 + r11
            int r11 = r11 + r3
            r15 = r44
            int r4 = java.lang.Math.max(r15, r0)
            r5 = r45
            int r5 = java.lang.Math.max(r5, r11)
            int r0 = r4 / r0
            int r6 = r5 / r11
            int r0 = java.lang.Math.min(r0, r6)
            int r6 = r1 * r0
            int r6 = r4 - r6
            int r6 = r6 / 2
            int r7 = r3 * r0
            int r7 = r5 - r7
            int r7 = r7 / 2
            fh.b r8 = new fh.b
            r8.<init>()
            r14 = 1
            if (r4 < r14) goto L9ab
            if (r5 < r14) goto L9ab
            r8.f58160a = r4
            r8.f58161b = r5
            int r4 = r4 + 31
            int r4 = r4 / 32
            r8.f58162c = r4
            int r4 = r4 * r5
            int[] r4 = new int[r4]
            r8.f58163d = r4
            r13 = 0
        L931:
            if (r13 >= r3) goto L9aa
            r5 = r6
            r4 = 0
        L935:
            if (r4 >= r1) goto L9a1
            byte r9 = r2.a(r4, r13)
            r14 = 1
            if (r9 != r14) goto L997
            if (r7 < 0) goto L98f
            if (r5 < 0) goto L98f
            if (r0 < r14) goto L987
            if (r0 < r14) goto L987
            int r9 = r5 + r0
            int r10 = r7 + r0
            int r11 = r8.f58161b
            if (r10 > r11) goto L97f
            int r11 = r8.f58160a
            if (r9 > r11) goto L97f
            r11 = r7
        L953:
            if (r11 >= r10) goto L97a
            int r12 = r8.f58162c
            int r12 = r12 * r11
            r14 = r5
        L959:
            if (r14 >= r9) goto L973
            int r15 = r14 / 32
            int r15 = r15 + r12
            r42 = r0
            int[] r0 = r8.f58163d
            r16 = r0[r15]
            r17 = r14 & 31
            r18 = 1
            int r17 = r18 << r17
            r16 = r16 | r17
            r0[r15] = r16
            int r14 = r14 + 1
            r0 = r42
            goto L959
        L973:
            r42 = r0
            r18 = 1
            int r11 = r11 + 1
            goto L953
        L97a:
            r18 = 1
        L97c:
            r42 = r0
            goto L99a
        L97f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The region must fit inside the matrix"
            r0.<init>(r1)
            throw r0
        L987:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Height and width must be at least 1"
            r0.<init>(r1)
            throw r0
        L98f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Left and top must be nonnegative"
            r0.<init>(r1)
            throw r0
        L997:
            r18 = r14
            goto L97c
        L99a:
            int r4 = r4 + 1
            int r5 = r5 + r42
            r0 = r42
            goto L935
        L9a1:
            r42 = r0
            r18 = 1
            int r13 = r13 + 1
            int r7 = r7 + r42
            goto L931
        L9aa:
            return r8
        L9ab:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Both dimensions must be greater than 0"
            r0.<init>(r1)
            throw r0
        L9b3:
            E8.i r1 = new E8.i
            java.lang.String r3 = "Interleaving error: "
            java.lang.String r4 = " and "
            java.lang.StringBuilder r2 = J3.C1334e.c(r2, r3, r4)
            int r0 = r0.f()
            r2.append(r0)
            java.lang.String r0 = " differ."
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L9d1:
            E8.i r0 = new E8.i
            java.lang.String r1 = "Data bytes does not match offset"
            r0.<init>(r1)
            throw r0
        L9d9:
            E8.i r0 = new E8.i
            java.lang.String r1 = "Number of bits and data bytes does not match"
            r0.<init>(r1)
            throw r0
        L9e1:
            E8.i r0 = new E8.i
            java.lang.String r1 = "Bits size does not equal capacity"
            r0.<init>(r1)
            throw r0
        L9e9:
            r29 = r5
            E8.i r0 = new E8.i
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "data bits cannot fit in the QR Code"
            r1.<init>(r2)
            r13 = r29
            int r2 = r13.f58159b
            r1.append(r2)
            java.lang.String r2 = " > "
            r1.append(r2)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        La0b:
            E8.i r1 = new E8.i
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = " is bigger than "
            r2.append(r0)
            r18 = 1
            int r6 = r6 + (-1)
            r2.append(r6)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        La29:
            r15 = r44
            r3 = r45
            r23 = r9
            r24 = r11
            r6 = -1
            r21 = 40
            r9 = r1
            int r12 = r12 + 1
            r15 = r21
            r9 = r23
            r6 = 8
            goto L25f
        La3f:
            E8.i r0 = new E8.i
            r0.<init>(r14)
            throw r0
        La45:
            r15 = r44
            r3 = r45
            r23 = r9
            r24 = r11
            r6 = -1
            r21 = 40
            r9 = r1
            int r13 = r13 + 1
            r9 = r23
            r6 = 8
            goto L241
        La59:
            E8.i r0 = new E8.i
            r0.<init>(r14)
            throw r0
        La5f:
            r15 = r44
            r3 = r45
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Requested dimensions are too small: "
            r1.<init>(r2)
            r1.append(r15)
            r2 = 120(0x78, float:1.68E-43)
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        La7f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Can only encode QR_CODE, but got "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        La93:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Found empty contents"
            r0.<init>(r1)
            throw r0
    }
}
