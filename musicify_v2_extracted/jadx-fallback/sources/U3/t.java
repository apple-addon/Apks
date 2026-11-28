package U3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class t extends U3.v {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f22043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f22044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final R3.T[] f22045c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f22046d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[][][] f22047e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final R3.T f22048f;

        public a(int[] r1, R3.T[] r2, int[] r3, int[][][] r4, R3.T r5) {
                r0 = this;
                r0.<init>()
                r0.f22044b = r1
                r0.f22045c = r2
                r0.f22047e = r4
                r0.f22046d = r3
                r0.f22048f = r5
                int r1 = r1.length
                r0.f22043a = r1
                return
        }
    }

    @Override // U3.v
    public final void c(U3.t.a r1) {
            r0 = this;
            return
    }

    @Override // U3.v
    public final U3.w e(androidx.media3.exoplayer.k[] r35, R3.T r36, R3.InterfaceC1871v.b r37, p509z3.M r38) throws I3.C1290k {
            r34 = this;
            r0 = r35
            r1 = r36
            r4 = 5
            int r5 = r0.length
            r6 = 1
            int r5 = r5 + r6
            int[] r5 = new int[r5]
            int r7 = r0.length
            int r7 = r7 + r6
            z3.N[][] r8 = new p509z3.N[r7][]
            int r9 = r0.length
            int r9 = r9 + r6
            int[][][] r14 = new int[r9][][]
            r9 = 0
            int r10 = androidx.media3.exoplayer.k.e(r9, r9, r9, r9)
            r11 = r9
        L18:
            if (r11 >= r7) goto L26
            int r12 = r1.f16696a
            z3.N[] r13 = new p509z3.N[r12]
            r8[r11] = r13
            int[][] r12 = new int[r12][]
            r14[r11] = r12
            int r11 = r11 + r6
            goto L18
        L26:
            int r7 = r0.length
            int[] r13 = new int[r7]
            r11 = r9
        L2a:
            if (r11 >= r7) goto L36
            r12 = r0[r11]
            int r12 = r12.supportsMixedMimeTypeAdaptation()
            r13[r11] = r12
            int r11 = r11 + r6
            goto L2a
        L36:
            r7 = r9
        L37:
            int r11 = r1.f16696a
            if (r7 >= r11) goto Lc1
            z3.N r11 = r1.a(r7)
            int r12 = r11.f86552c
            if (r12 != r4) goto L45
            r12 = r6
            goto L46
        L45:
            r12 = r9
        L46:
            int r15 = r0.length
            r16 = r6
            r2 = r9
            r4 = r2
        L4b:
            int r3 = r0.length
            if (r2 >= r3) goto L86
            r3 = r0[r2]
            r18 = r6
            r6 = r9
        L53:
            int r1 = r11.f86550a
            if (r6 >= r1) goto L68
            z3.r[] r1 = r11.f86553d
            r1 = r1[r6]
            int r1 = r3.a(r1)
            r1 = r1 & 7
            int r9 = java.lang.Math.max(r9, r1)
            int r6 = r6 + 1
            goto L53
        L68:
            r1 = r5[r2]
            if (r1 != 0) goto L6f
            r1 = r18
            goto L70
        L6f:
            r1 = 0
        L70:
            if (r9 > r4) goto L7a
            if (r9 != r4) goto L7e
            if (r12 == 0) goto L7e
            if (r16 != 0) goto L7e
            if (r1 == 0) goto L7e
        L7a:
            r16 = r1
            r15 = r2
            r4 = r9
        L7e:
            int r2 = r2 + 1
            r1 = r36
            r6 = r18
            r9 = 0
            goto L4b
        L86:
            r18 = r6
            int r1 = r0.length
            if (r15 != r1) goto L90
            int r1 = r11.f86550a
            int[] r1 = new int[r1]
            goto La9
        L90:
            r1 = r0[r15]
            int r2 = r11.f86550a
            int[] r2 = new int[r2]
            r3 = 0
        L97:
            int r4 = r11.f86550a
            if (r3 >= r4) goto La8
            z3.r[] r4 = r11.f86553d
            r4 = r4[r3]
            int r4 = r1.a(r4)
            r2[r3] = r4
            int r3 = r3 + 1
            goto L97
        La8:
            r1 = r2
        La9:
            r2 = r5[r15]
            r3 = r8[r15]
            r3[r2] = r11
            r3 = r14[r15]
            r3[r2] = r1
            int r2 = r2 + 1
            r5[r15] = r2
            int r7 = r7 + 1
            r1 = r36
            r6 = r18
            r4 = 5
            r9 = 0
            goto L37
        Lc1:
            r18 = r6
            int r1 = r0.length
            R3.T[] r12 = new R3.T[r1]
            int r1 = r0.length
            java.lang.String[] r1 = new java.lang.String[r1]
            int r2 = r0.length
            int[] r11 = new int[r2]
            r2 = 0
        Lcd:
            int r3 = r0.length
            if (r2 >= r3) goto Lfe
            r3 = r5[r2]
            R3.T r4 = new R3.T
            r6 = r8[r2]
            java.lang.Object[] r6 = C3.d0.P(r6, r3)
            z3.N[] r6 = (p509z3.N[]) r6
            r4.<init>(r6)
            r12[r2] = r4
            r4 = r14[r2]
            java.lang.Object[] r3 = C3.d0.P(r4, r3)
            int[][] r3 = (int[][]) r3
            r14[r2] = r3
            r3 = r0[r2]
            java.lang.String r3 = r3.getName()
            r1[r2] = r3
            r3 = r0[r2]
            androidx.media3.exoplayer.a r3 = (androidx.media3.exoplayer.a) r3
            int r3 = r3.f31649b
            r11[r2] = r3
            int r2 = r2 + 1
            goto Lcd
        Lfe:
            int r1 = r0.length
            r1 = r5[r1]
            R3.T r15 = new R3.T
            int r0 = r0.length
            r0 = r8[r0]
            java.lang.Object[] r0 = C3.d0.P(r0, r1)
            z3.N[] r0 = (p509z3.N[]) r0
            r15.<init>(r0)
            r0 = r10
            U3.t$a r10 = new U3.t$a
            r10.<init>(r11, r12, r13, r14, r15)
            r1 = r34
            U3.n r1 = (U3.n) r1
            java.lang.Object r2 = r1.f21932c
            monitor-enter(r2)
            java.lang.Thread r3 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L84d
            r1.f21936g = r3     // Catch: java.lang.Throwable -> L84d
            U3.n$d r3 = r1.f21935f     // Catch: java.lang.Throwable -> L84d
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L84d
            java.lang.Boolean r2 = r1.f21939j
            if (r2 != 0) goto L137
            android.content.Context r2 = r1.f21933d
            if (r2 == 0) goto L137
            boolean r2 = C3.d0.L(r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.f21939j = r2
        L137:
            boolean r2 = r3.f21984A0
            if (r2 == 0) goto L156
            int r2 = android.os.Build.VERSION.SDK_INT
            r4 = 32
            if (r2 < r4) goto L156
            W3.j r2 = r1.f21937h
            if (r2 != 0) goto L156
            W3.j r2 = new W3.j
            android.content.Context r4 = r1.f21933d
            U3.f r5 = new U3.f
            r6 = 0
            r5.<init>(r1, r6)
            java.lang.Boolean r6 = r1.f21939j
            r2.<init>(r4, r5, r6)
            r1.f21937h = r2
        L156:
            int r2 = r10.f22043a
            U3.q$a[] r4 = new U3.q.a[r2]
            U3.n.k(r10, r3, r4)
            U3.n.i(r10, r3, r4)
            U3.n.j(r10, r3, r4)
            int r5 = r10.f22043a
            r6 = r18
            android.util.Pair r7 = U3.n.m(r4, r6)
            int r6 = r10.f22043a
            if (r7 != 0) goto L1a3
            r7 = 0
        L170:
            if (r7 >= r6) goto L183
            r8 = r11[r7]
            r9 = 2
            if (r9 != r8) goto L180
            r8 = r12[r7]
            int r8 = r8.f16696a
            if (r8 <= 0) goto L180
            r7 = 1
        L17e:
            r8 = 1
            goto L185
        L180:
            r8 = 1
            int r7 = r7 + r8
            goto L170
        L183:
            r7 = 0
            goto L17e
        L185:
            U3.j r9 = new U3.j
            r9.<init>(r1, r3, r7, r13)
            U3.k r7 = new U3.k
            r7.<init>()
            android.util.Pair r7 = U3.n.s(r8, r10, r14, r9, r7)
            if (r7 == 0) goto L1a3
            java.lang.Object r8 = r7.second
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            java.lang.Object r9 = r7.first
            U3.q$a r9 = (U3.q.a) r9
            r4[r8] = r9
        L1a3:
            if (r7 != 0) goto L1a8
            r7 = 0
        L1a6:
            r9 = 2
            goto L1bb
        L1a8:
            java.lang.Object r7 = r7.first
            U3.q$a r7 = (U3.q.a) r7
            z3.N r8 = r7.f22040a
            int[] r7 = r7.f22041b
            r19 = 0
            r7 = r7[r19]
            z3.r[] r8 = r8.f86553d
            r7 = r8[r7]
            java.lang.String r7 = r7.f86905d
            goto L1a6
        L1bb:
            android.util.Pair r8 = U3.n.m(r4, r9)
            r15 = 4
            android.util.Pair r16 = U3.n.m(r4, r15)
            android.content.Context r15 = r1.f21933d
            if (r8 != 0) goto L234
            if (r16 != 0) goto L234
            z3.P$a r8 = r3.w
            int r8 = r8.f86635a
            if (r8 != r9) goto L1d3
            r13 = r9
            r8 = 0
            goto L1ee
        L1d3:
            boolean r8 = r3.f86617k
            if (r8 == 0) goto L1de
            if (r15 == 0) goto L1de
            android.graphics.Point r8 = C3.d0.v(r15)
            goto L1df
        L1de:
            r8 = 0
        L1df:
            U3.h r9 = new U3.h
            r9.<init>(r3, r7, r13, r8)
            U3.i r8 = new U3.i
            r8.<init>()
            r13 = 2
            android.util.Pair r8 = U3.n.s(r13, r10, r14, r9, r8)
        L1ee:
            boolean r9 = r3.f86602E
            if (r9 != 0) goto L1f9
            if (r8 != 0) goto L1f5
            goto L1f9
        L1f5:
            r35 = r11
            r9 = 0
            goto L212
        L1f9:
            z3.P$a r9 = r3.w
            int r9 = r9.f86635a
            if (r9 != r13) goto L200
            goto L1f5
        L200:
            Fd.b r9 = new Fd.b
            r13 = 5
            r9.<init>(r3, r13)
            U3.g r13 = new U3.g
            r13.<init>()
            r35 = r11
            r11 = 4
            android.util.Pair r9 = U3.n.s(r11, r10, r14, r9, r13)
        L212:
            if (r9 == 0) goto L223
            java.lang.Object r8 = r9.second
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            java.lang.Object r9 = r9.first
            U3.q$a r9 = (U3.q.a) r9
            r4[r8] = r9
            goto L236
        L223:
            if (r8 == 0) goto L236
            java.lang.Object r9 = r8.second
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            java.lang.Object r8 = r8.first
            U3.q$a r8 = (U3.q.a) r8
            r4[r9] = r8
            goto L236
        L234:
            r35 = r11
        L236:
            r8 = 3
            android.util.Pair r9 = U3.n.m(r4, r8)
            if (r9 != 0) goto L28c
            z3.P$a r9 = r3.w
            int r9 = r9.f86635a
            r13 = 2
            if (r9 != r13) goto L246
            r7 = 0
            goto L27c
        L246:
            boolean r9 = r3.f86599B
            if (r9 == 0) goto L26c
            if (r15 != 0) goto L24d
            goto L26c
        L24d:
            java.lang.String r9 = "captioning"
            java.lang.Object r9 = r15.getSystemService(r9)
            android.view.accessibility.CaptioningManager r9 = (android.view.accessibility.CaptioningManager) r9
            if (r9 == 0) goto L26c
            boolean r11 = r9.isEnabled()
            if (r11 != 0) goto L25e
            goto L26c
        L25e:
            java.util.Locale r9 = r9.getLocale()
            if (r9 != 0) goto L265
            goto L26c
        L265:
            int r11 = C3.d0.f1720a
            java.lang.String r9 = r9.toLanguageTag()
            goto L26d
        L26c:
            r9 = 0
        L26d:
            U3.l r11 = new U3.l
            r11.<init>(r3, r7, r9)
            U3.m r7 = new U3.m
            r9 = 0
            r7.<init>(r9)
            android.util.Pair r7 = U3.n.s(r8, r10, r14, r11, r7)
        L27c:
            if (r7 == 0) goto L28c
            java.lang.Object r9 = r7.second
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            java.lang.Object r7 = r7.first
            U3.q$a r7 = (U3.q.a) r7
            r4[r9] = r7
        L28c:
            z3.P$a r7 = r3.w
            int r7 = r7.f86635a
            r13 = 2
            if (r7 != r13) goto L29a
            r21 = r12
            r22 = r14
        L297:
            r9 = 1
            goto L3ae
        L29a:
            int r7 = Uf.L.f22705c
            Uf.L$a r7 = new Uf.L$a
            r11 = 4
            r7.<init>(r11)
            r9 = 0
        L2a3:
            if (r9 >= r2) goto L2ec
            r11 = r4[r9]
            if (r11 == 0) goto L2e5
            android.util.SparseBooleanArray r13 = r3.f21988E0
            boolean r13 = r13.get(r9)
            if (r13 != 0) goto L2e5
            z3.N r13 = r11.f22040a
            int r15 = r13.f86552c
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            Uf.L<java.lang.Integer> r8 = r3.f86606I
            boolean r8 = r8.contains(r15)
            if (r8 != 0) goto L2e5
            java.lang.String r8 = r13.f86551b
            r7.g(r8)
            r8 = 0
        L2c7:
            int[] r15 = r11.f22041b
            r16 = r9
            int r9 = r15.length
            if (r8 >= r9) goto L2e2
            r9 = r15[r8]
            z3.r[] r15 = r13.f86553d
            r9 = r15[r9]
            java.lang.String r9 = r9.f86913m
            if (r9 == 0) goto L2db
            r7.c(r9)
        L2db:
            r18 = 1
            int r8 = r8 + 1
            r9 = r16
            goto L2c7
        L2e2:
            r18 = 1
            goto L2e8
        L2e5:
            r16 = r9
            goto L2e2
        L2e8:
            int r9 = r16 + 1
            r8 = 3
            goto L2a3
        L2ec:
            Uf.L r7 = r7.h()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r11 = 0
        L2fb:
            if (r11 >= r6) goto L35b
            r13 = r35[r11]
            r15 = 5
            if (r13 == r15) goto L30b
            r16 = r11
        L304:
            r21 = r12
            r22 = r14
            r18 = 1
            goto L354
        L30b:
            r13 = r12[r11]
            r16 = r11
            r15 = 0
        L310:
            int r11 = r13.f16696a
            if (r15 >= r11) goto L304
            z3.N r11 = r13.a(r15)
            r8.add(r11)
            r20 = r14[r16]
            r20 = r20[r15]
            java.lang.Object r20 = r20.clone()
            r21 = r12
            r12 = r20
            int[] r12 = (int[]) r12
            r20 = r13
            r22 = r14
            r13 = 0
        L32e:
            int r14 = r12.length
            if (r13 >= r14) goto L346
            z3.r[] r14 = r11.f86553d
            r14 = r14[r13]
            java.lang.String r14 = r14.f86913m
            if (r14 == 0) goto L341
            boolean r14 = r7.contains(r14)
            if (r14 != 0) goto L341
            r12[r13] = r0
        L341:
            r18 = 1
            int r13 = r13 + 1
            goto L32e
        L346:
            r18 = 1
            r9.add(r12)
            int r15 = r15 + 1
            r13 = r20
            r12 = r21
            r14 = r22
            goto L310
        L354:
            int r11 = r16 + 1
            r12 = r21
            r14 = r22
            goto L2fb
        L35b:
            r21 = r12
            r22 = r14
            int r7 = r8.size()
            z3.N[] r11 = new p509z3.N[r7]
            int r12 = r8.size()
            if (r12 != r7) goto L36d
            r7 = 1
            goto L36e
        L36d:
            r7 = 0
        L36e:
            F3.m.y(r7)
            r8.toArray(r11)
            R3.T r7 = new R3.T
            r7.<init>(r11)
            int r8 = r9.size()
            int[][] r11 = new int[r8][]
            int r12 = r9.size()
            if (r12 != r8) goto L387
            r8 = 1
            goto L388
        L387:
            r8 = 0
        L388:
            F3.m.y(r8)
            r9.toArray(r11)
            r8 = 0
        L38f:
            if (r8 >= r6) goto L297
            r9 = r35[r8]
            r13 = 5
            if (r9 == r13) goto L398
        L396:
            r9 = 1
            goto L3ac
        L398:
            U3.q$a r9 = U3.n.r(r7, r11, r3)
            r4[r8] = r9
            if (r9 == 0) goto L297
            z3.N r9 = r9.f22040a
            int r9 = r7.b(r9)
            r9 = r11[r9]
            java.util.Arrays.fill(r9, r0)
            goto L396
        L3ac:
            int r8 = r8 + r9
            goto L38f
        L3ae:
            r0 = 0
        L3af:
            if (r0 >= r5) goto L3dc
            r6 = r35[r0]
            r13 = 2
            if (r6 == r13) goto L3d4
            if (r6 == r9) goto L3d4
            r7 = 3
            if (r6 == r7) goto L3d2
            r11 = 4
            if (r6 == r11) goto L3d2
            r13 = 5
            if (r6 == r13) goto L3cf
            r6 = r4[r0]
            if (r6 != 0) goto L3cf
            r6 = r21[r0]
            r8 = r22[r0]
            U3.q$a r6 = U3.n.r(r6, r8, r3)
            r4[r0] = r6
        L3cf:
            r18 = 1
            goto L3d8
        L3d2:
            r13 = 5
            goto L3cf
        L3d4:
            r7 = 3
            r13 = 5
            r18 = r9
        L3d8:
            int r0 = r0 + 1
            r9 = 1
            goto L3af
        L3dc:
            U3.n.k(r10, r3, r4)
            U3.n.i(r10, r3, r4)
            U3.n.j(r10, r3, r4)
            U3.a$b r0 = r1.f21934e
            V3.d r1 = r1.f22050b
            r1.getClass()
            r0.getClass()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5 = 0
        L3f5:
            int r6 = r4.length
            r7 = 0
            if (r5 >= r6) goto L422
            r6 = r4[r5]
            if (r6 == 0) goto L41a
            int[] r6 = r6.f22041b
            int r6 = r6.length
            r9 = 1
            if (r6 <= r9) goto L41a
            Uf.E$b r6 = Uf.E.f22670b
            Uf.E$a r6 = new Uf.E$a
            r6.<init>()
            U3.a$a r9 = new U3.a$a
            r9.<init>(r7, r7)
            r6.c(r9)
            r0.add(r6)
            r6 = 0
        L417:
            r18 = 1
            goto L41f
        L41a:
            r6 = 0
            r0.add(r6)
            goto L417
        L41f:
            int r5 = r5 + 1
            goto L3f5
        L422:
            r6 = 0
            int r5 = r4.length
            long[][] r9 = new long[r5][]
            r11 = 0
        L427:
            int r12 = r4.length
            r13 = -1
            if (r11 >= r12) goto L46a
            r12 = r4[r11]
            if (r12 != 0) goto L438
            r15 = 0
            long[] r12 = new long[r15]
            r9[r11] = r12
            r18 = 1
            goto L464
        L438:
            int[] r15 = r12.f22041b
            int r6 = r15.length
            long[] r6 = new long[r6]
            r9[r11] = r6
            r6 = 0
        L440:
            int r7 = r15.length
            if (r6 >= r7) goto L45d
            r7 = r15[r6]
            z3.N r8 = r12.f22040a
            z3.r[] r8 = r8.f86553d
            r7 = r8[r7]
            int r7 = r7.f86911j
            long r7 = (long) r7
            r16 = r9[r11]
            int r20 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r20 != 0) goto L456
            r7 = 0
        L456:
            r16[r6] = r7
            r18 = 1
            int r6 = r6 + 1
            goto L440
        L45d:
            r18 = 1
            r6 = r9[r11]
            java.util.Arrays.sort(r6)
        L464:
            int r11 = r11 + 1
            r6 = 0
            r7 = 0
            goto L427
        L46a:
            int[] r6 = new int[r5]
            long[] r7 = new long[r5]
            r8 = 0
        L46f:
            if (r8 >= r5) goto L484
            r11 = r9[r8]
            int r12 = r11.length
            if (r12 != 0) goto L479
            r11 = 0
            goto L47d
        L479:
            r19 = 0
            r11 = r11[r19]
        L47d:
            r7[r8] = r11
            r18 = 1
            int r8 = r8 + 1
            goto L46f
        L484:
            U3.a.g(r0, r7)
            Uf.h0 r8 = Uf.h0.f22792a
            r8.getClass()
            java.lang.String r11 = "expectedValuesPerKey"
            r12 = 2
            Fi.i.d(r12, r11)
            java.util.TreeMap r11 = new java.util.TreeMap
            r11.<init>(r8)
            Uf.a0 r8 = new Uf.a0
            r8.<init>()
            Uf.b0 r15 = new Uf.b0
            r15.<init>(r11)
            r15.f22741g = r8
            r8 = 0
        L4a4:
            if (r8 >= r5) goto L52f
            r11 = r9[r8]
            int r12 = r11.length
            r35 = r13
            r13 = 1
            if (r12 > r13) goto L4b8
            r26 = r1
            r38 = r5
            r16 = r6
            r18 = r13
            goto L522
        L4b8:
            int r11 = r11.length
            double[] r12 = new double[r11]
            r13 = 0
        L4bc:
            r14 = r9[r8]
            r26 = r1
            int r1 = r14.length
            r20 = 0
            if (r13 >= r1) goto L4e0
            r1 = r5
            r16 = r6
            r5 = r14[r13]
            int r14 = (r5 > r35 ? 1 : (r5 == r35 ? 0 : -1))
            if (r14 != 0) goto L4cf
            goto L4d4
        L4cf:
            double r5 = (double) r5
            double r20 = java.lang.Math.log(r5)
        L4d4:
            r12[r13] = r20
            r18 = 1
            int r13 = r13 + 1
            r5 = r1
            r6 = r16
            r1 = r26
            goto L4bc
        L4e0:
            r1 = r5
            r16 = r6
            r18 = 1
            int r11 = r11 + (-1)
            r5 = r12[r11]
            r19 = 0
            r13 = r12[r19]
            double r5 = r5 - r13
            r13 = 0
        L4ef:
            if (r13 >= r11) goto L51e
            r23 = r12[r13]
            int r13 = r13 + 1
            r27 = r12[r13]
            double r23 = r23 + r27
            r27 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r23 = r23 * r27
            int r14 = (r5 > r20 ? 1 : (r5 == r20 ? 0 : -1))
            if (r14 != 0) goto L504
            r23 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            goto L50c
        L504:
            r19 = 0
            r27 = r12[r19]
            double r23 = r23 - r27
            double r23 = r23 / r5
        L50c:
            java.lang.Double r14 = java.lang.Double.valueOf(r23)
            r38 = r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            r15.j(r14, r1)
            r1 = r38
            r18 = 1
            goto L4ef
        L51e:
            r38 = r1
            r18 = 1
        L522:
            int r8 = r8 + 1
            r13 = r35
            r5 = r38
            r6 = r16
            r1 = r26
            r12 = 2
            goto L4a4
        L52f:
            r26 = r1
            r16 = r6
            java.util.Collection<V> r1 = r15.f22806c
            if (r1 != 0) goto L53e
            Uf.j$c r1 = new Uf.j$c
            r1.<init>(r15)
            r15.f22806c = r1
        L53e:
            Uf.E r1 = Uf.E.y(r1)
            r5 = 0
        L543:
            int r6 = r1.size()
            if (r5 >= r6) goto L567
            java.lang.Object r6 = r1.get(r5)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r8 = r16[r6]
            r18 = 1
            int r8 = r8 + 1
            r16[r6] = r8
            r11 = r9[r6]
            r11 = r11[r8]
            r7[r6] = r11
            U3.a.g(r0, r7)
            int r5 = r5 + 1
            goto L543
        L567:
            r1 = 0
        L568:
            int r5 = r4.length
            if (r1 >= r5) goto L57d
            java.lang.Object r5 = r0.get(r1)
            if (r5 == 0) goto L578
            r5 = r7[r1]
            r8 = 2
            long r5 = r5 * r8
            r7[r1] = r5
        L578:
            r18 = 1
            int r1 = r1 + 1
            goto L568
        L57d:
            U3.a.g(r0, r7)
            Uf.E$a r1 = new Uf.E$a
            r1.<init>()
            r5 = 0
        L586:
            int r6 = r0.size()
            if (r5 >= r6) goto L5a3
            java.lang.Object r6 = r0.get(r5)
            Uf.E$a r6 = (Uf.E.a) r6
            if (r6 != 0) goto L597
            Uf.l0 r6 = Uf.l0.f22820e
            goto L59b
        L597:
            Uf.l0 r6 = r6.g()
        L59b:
            r1.c(r6)
            r18 = 1
            int r5 = r5 + 1
            goto L586
        L5a3:
            Uf.l0 r0 = r1.g()
            int r1 = r4.length
            U3.q[] r1 = new U3.q[r1]
            r5 = 0
        L5ab:
            int r6 = r4.length
            if (r5 >= r6) goto L5f5
            r6 = r4[r5]
            if (r6 == 0) goto L5b7
            int[] r7 = r6.f22041b
            int r8 = r7.length
            if (r8 != 0) goto L5ba
        L5b7:
            r18 = 1
            goto L5f2
        L5ba:
            int r8 = r7.length
            r9 = 1
            if (r8 != r9) goto L5ce
            U3.r r8 = new U3.r
            r19 = 0
            r7 = r7[r19]
            int[] r7 = new int[]{r7}
            z3.N r6 = r6.f22040a
            r8.<init>(r6, r7)
            goto L5ef
        L5ce:
            java.lang.Object r8 = r0.get(r5)
            r33 = r8
            Uf.E r33 = (Uf.E) r33
            U3.a r23 = new U3.a
            r8 = 10000(0x2710, float:1.4013E-41)
            long r8 = (long) r8
            r11 = 25000(0x61a8, float:3.5032E-41)
            long r11 = (long) r11
            z3.N r6 = r6.f22040a
            r31 = r11
            r24 = r6
            r25 = r7
            r27 = r8
            r29 = r11
            r23.<init>(r24, r25, r26, r27, r29, r31, r33)
            r8 = r23
        L5ef:
            r1[r5] = r8
            goto L5b7
        L5f2:
            int r5 = r5 + 1
            goto L5ab
        L5f5:
            I3.w0[] r0 = new I3.w0[r2]
            r4 = 0
        L5f8:
            if (r4 >= r2) goto L629
            int[] r5 = r10.f22044b
            r5 = r5[r4]
            android.util.SparseBooleanArray r6 = r3.f21988E0
            boolean r6 = r6.get(r4)
            if (r6 != 0) goto L621
            Uf.L<java.lang.Integer> r6 = r3.f86606I
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L613
            goto L621
        L613:
            int[] r5 = r10.f22044b
            r5 = r5[r4]
            r6 = -2
            if (r5 == r6) goto L61e
            r5 = r1[r4]
            if (r5 == 0) goto L621
        L61e:
            I3.w0 r5 = I3.w0.f7176c
            goto L622
        L621:
            r5 = 0
        L622:
            r0[r4] = r5
            r18 = 1
            int r4 = r4 + 1
            goto L5f8
        L629:
            z3.P$a r4 = r3.w
            int r4 = r4.f86635a
            if (r4 == 0) goto L692
            r4 = 0
            r6 = 0
            r7 = -1
        L632:
            int r8 = r10.f22043a
            if (r6 >= r8) goto L674
            int[] r8 = r10.f22044b
            r8 = r8[r6]
            r9 = r1[r6]
            r13 = 1
            if (r8 == r13) goto L642
            if (r9 == 0) goto L642
            goto L692
        L642:
            if (r8 != r13) goto L671
            if (r9 == 0) goto L671
            int r8 = r9.length()
            if (r8 != r13) goto L671
            R3.T[] r8 = r10.f22045c
            r8 = r8[r6]
            z3.N r11 = r9.getTrackGroup()
            int r8 = r8.b(r11)
            r11 = r22[r6]
            r8 = r11[r8]
            r15 = 0
            int r11 = r9.getIndexInTrackGroup(r15)
            r8 = r8[r11]
            z3.r r9 = r9.getSelectedFormat()
            boolean r8 = U3.n.q(r3, r8, r9)
            r9 = 1
            if (r8 == 0) goto L672
            int r4 = r4 + r9
            r7 = r6
            goto L672
        L671:
            r9 = r13
        L672:
            int r6 = r6 + r9
            goto L632
        L674:
            r9 = 1
            if (r4 != r9) goto L692
            I3.w0 r4 = new I3.w0
            z3.P$a r3 = r3.w
            boolean r3 = r3.f86636b
            if (r3 == 0) goto L681
            r3 = 1
            goto L682
        L681:
            r3 = 2
        L682:
            r6 = r0[r7]
            if (r6 == 0) goto L68c
            boolean r6 = r6.f7178b
            if (r6 == 0) goto L68c
            r6 = 1
            goto L68d
        L68c:
            r6 = 0
        L68d:
            r4.<init>(r3, r6)
            r0[r7] = r4
        L692:
            java.lang.String r3 = "selectTracks() numOfRendererConfig: "
            java.lang.String r4 = " numOfRendererTrackSelections: "
            java.lang.StringBuilder r2 = J3.C1334e.c(r2, r3, r4)
            int r3 = r1.length
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            C3.C1005x.b(r2)
            int r2 = r1.length
            r6 = 0
        L6a7:
            if (r6 >= r2) goto L6d3
            r3 = r1[r6]
            if (r3 == 0) goto L6ce
            z3.r r4 = r3.getSelectedFormat()
            int r3 = r3.getSelectionReason()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "selectTracks() selectionReason: "
            r7.<init>(r8)
            r7.append(r3)
            java.lang.String r3 = " selectedFormat: "
            r7.append(r3)
            r7.append(r4)
            java.lang.String r3 = r7.toString()
            C3.C1005x.b(r3)
        L6ce:
            r18 = 1
            int r6 = r6 + 1
            goto L6a7
        L6d3:
            android.util.Pair r0 = android.util.Pair.create(r0, r1)
            java.lang.Object r1 = r0.second
            U3.u[] r1 = (U3.u[]) r1
            int r2 = r1.length
            java.util.List[] r3 = new java.util.List[r2]
            r6 = 0
        L6df:
            int r4 = r1.length
            if (r6 >= r4) goto L6f6
            r4 = r1[r6]
            if (r4 == 0) goto L6eb
            Uf.l0 r4 = Uf.E.E(r4)
            goto L6ef
        L6eb:
            Uf.E$b r4 = Uf.E.f22670b
            Uf.l0 r4 = Uf.l0.f22820e
        L6ef:
            r3[r6] = r4
            r18 = 1
            int r6 = r6 + 1
            goto L6df
        L6f6:
            Uf.E$a r1 = new Uf.E$a
            r1.<init>()
            r6 = 0
        L6fc:
            int r4 = r10.f22043a
            if (r6 >= r4) goto L812
            R3.T[] r4 = r10.f22045c
            r7 = r4[r6]
            r8 = 0
        L705:
            int r9 = r7.f16696a
            if (r8 >= r9) goto L807
            z3.N r9 = r7.a(r8)
            r11 = r4[r6]
            z3.N r11 = r11.a(r8)
            int r11 = r11.f86550a
            int[] r12 = new int[r11]
            r13 = 0
            r14 = 0
        L719:
            if (r13 >= r11) goto L735
            int[][][] r15 = r10.f22047e
            r15 = r15[r6]
            r15 = r15[r8]
            r15 = r15[r13]
            r15 = r15 & 7
            r5 = 4
            if (r15 == r5) goto L72b
            r18 = 1
            goto L732
        L72b:
            r18 = 1
            int r15 = r14 + 1
            r12[r14] = r13
            r14 = r15
        L732:
            int r13 = r13 + 1
            goto L719
        L735:
            r5 = 4
            int[] r11 = java.util.Arrays.copyOf(r12, r14)
            r12 = 16
            r16 = r3
            r15 = r12
            r5 = 0
            r12 = 0
            r13 = 0
            r14 = 0
        L743:
            int r3 = r11.length
            if (r12 >= r3) goto L77b
            r3 = r11[r12]
            r36 = r3
            r3 = r4[r6]
            z3.N r3 = r3.a(r8)
            z3.r[] r3 = r3.f86553d
            r3 = r3[r36]
            java.lang.String r3 = r3.f86915o
            r18 = 1
            int r17 = r14 + 1
            if (r14 != 0) goto L75e
            r5 = r3
            goto L766
        L75e:
            boolean r3 = java.util.Objects.equals(r5, r3)
            r3 = r3 ^ 1
            r3 = r3 | r13
            r13 = r3
        L766:
            int[][][] r3 = r10.f22047e
            r3 = r3[r6]
            r3 = r3[r8]
            r3 = r3[r12]
            r3 = r3 & 24
            int r15 = java.lang.Math.min(r15, r3)
            r18 = 1
            int r12 = r12 + 1
            r14 = r17
            goto L743
        L77b:
            if (r13 == 0) goto L785
            int[] r3 = r10.f22046d
            r3 = r3[r6]
            int r15 = java.lang.Math.min(r15, r3)
        L785:
            if (r15 == 0) goto L789
            r3 = 1
            goto L78a
        L789:
            r3 = 0
        L78a:
            int r5 = r9.f86550a
            int[] r11 = new int[r5]
            boolean[] r5 = new boolean[r5]
            r12 = 0
        L791:
            int r13 = r9.f86550a
            if (r12 >= r13) goto L7ee
            int[][][] r13 = r10.f22047e
            r13 = r13[r6]
            r13 = r13[r8]
            r13 = r13[r12]
            r13 = r13 & 7
            r11[r12] = r13
            r13 = 0
            r14 = 0
        L7a3:
            if (r13 >= r2) goto L7e0
            r15 = r16[r13]
            r17 = r2
            r20 = r4
            r2 = 0
        L7ac:
            int r4 = r15.size()
            if (r2 >= r4) goto L7d7
            java.lang.Object r4 = r15.get(r2)
            U3.u r4 = (U3.u) r4
            r21 = r2
            z3.N r2 = r4.getTrackGroup()
            boolean r2 = r2.equals(r9)
            if (r2 == 0) goto L7d2
            int r2 = r4.indexOf(r12)
            r4 = -1
            if (r2 == r4) goto L7cf
            r14 = 1
        L7cc:
            r18 = 1
            goto L7d9
        L7cf:
            r18 = 1
            goto L7d4
        L7d2:
            r4 = -1
            goto L7cf
        L7d4:
            int r2 = r21 + 1
            goto L7ac
        L7d7:
            r4 = -1
            goto L7cc
        L7d9:
            int r13 = r13 + 1
            r2 = r17
            r4 = r20
            goto L7a3
        L7e0:
            r17 = r2
            r20 = r4
            r4 = -1
            r18 = 1
            r5[r12] = r14
            int r12 = r12 + 1
            r4 = r20
            goto L791
        L7ee:
            r17 = r2
            r20 = r4
            r4 = -1
            r18 = 1
            z3.Q$a r2 = new z3.Q$a
            r2.<init>(r9, r3, r11, r5)
            r1.c(r2)
            int r8 = r8 + 1
            r3 = r16
            r2 = r17
            r4 = r20
            goto L705
        L807:
            r17 = r2
            r16 = r3
            r4 = -1
            r18 = 1
            int r6 = r6 + 1
            goto L6fc
        L812:
            r6 = 0
        L813:
            R3.T r2 = r10.f22048f
            int r3 = r2.f16696a
            if (r6 >= r3) goto L836
            z3.N r2 = r2.a(r6)
            int r3 = r2.f86550a
            int[] r3 = new int[r3]
            r15 = 0
            java.util.Arrays.fill(r3, r15)
            int r4 = r2.f86550a
            boolean[] r4 = new boolean[r4]
            z3.Q$a r5 = new z3.Q$a
            r5.<init>(r2, r15, r3, r4)
            r1.c(r5)
            r18 = 1
            int r6 = r6 + 1
            goto L813
        L836:
            z3.Q r2 = new z3.Q
            Uf.l0 r1 = r1.g()
            r2.<init>(r1)
            U3.w r1 = new U3.w
            java.lang.Object r3 = r0.first
            I3.w0[] r3 = (I3.w0[]) r3
            java.lang.Object r0 = r0.second
            U3.q[] r0 = (U3.q[]) r0
            r1.<init>(r3, r0, r2, r10)
            return r1
        L84d:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L84d
            throw r0
    }
}
