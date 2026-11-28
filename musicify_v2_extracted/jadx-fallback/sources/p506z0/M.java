package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M<T> extends M0.x implements p506z0.N<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<T> f85896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.t1<T> f85897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z0.M.a<T> f85898d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends M0.y {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final java.lang.Object f85899h = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f85900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f85901d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public F.G f85902e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.lang.Object f85903f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f85904g;

        static {
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                z0.M.a.f85899h = r0
                return
        }

        public a(long r1) {
                r0 = this;
                r0.<init>(r1)
                F.G<java.lang.Object> r1 = F.O.f3525a
                java.lang.String r2 = "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>"
                kotlin.jvm.internal.l.e(r1, r2)
                r0.f85902e = r1
                java.lang.Object r1 = z0.M.a.f85899h
                r0.f85903f = r1
                return
        }

        @Override // M0.y
        public final void a(M0.y r2) {
                r1 = this;
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>"
                kotlin.jvm.internal.l.e(r2, r0)
                z0.M$a r2 = (z0.M.a) r2
                F.G r0 = r2.f85902e
                r1.f85902e = r0
                java.lang.Object r0 = r2.f85903f
                r1.f85903f = r0
                int r2 = r2.f85904g
                r1.f85904g = r2
                return
        }

        @Override // M0.y
        public final M0.y b() {
                r2 = this;
                M0.g r2 = M0.n.j()
                long r0 = r2.g()
                z0.M$a r2 = new z0.M$a
                r2.<init>(r0)
                return r2
        }

        @Override // M0.y
        public final M0.y c(long r1) {
                r0 = this;
                z0.M$a r0 = new z0.M$a
                r0.<init>(r1)
                return r0
        }

        public final boolean d(p506z0.M r7, M0.g r8) {
                r6 = this;
                java.lang.Object r0 = M0.n.f11908c
                monitor-enter(r0)
                long r1 = r6.f85900c     // Catch: java.lang.Throwable -> L1a
                long r3 = r8.g()     // Catch: java.lang.Throwable -> L1a
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                r2 = 1
                r3 = 0
                if (r1 != 0) goto L1c
                int r1 = r6.f85901d     // Catch: java.lang.Throwable -> L1a
                int r4 = r8.h()     // Catch: java.lang.Throwable -> L1a
                if (r1 == r4) goto L18
                goto L1c
            L18:
                r1 = r3
                goto L1d
            L1a:
                r6 = move-exception
                goto L49
            L1c:
                r1 = r2
            L1d:
                monitor-exit(r0)
                java.lang.Object r4 = r6.f85903f
                java.lang.Object r5 = z0.M.a.f85899h
                if (r4 == r5) goto L2f
                if (r1 == 0) goto L30
                int r4 = r6.f85904g
                int r7 = r6.e(r7, r8)
                if (r4 != r7) goto L2f
                goto L30
            L2f:
                r2 = r3
            L30:
                if (r2 == 0) goto L48
                if (r1 == 0) goto L48
                monitor-enter(r0)
                long r3 = r8.g()     // Catch: java.lang.Throwable -> L45
                r6.f85900c = r3     // Catch: java.lang.Throwable -> L45
                int r7 = r8.h()     // Catch: java.lang.Throwable -> L45
                r6.f85901d = r7     // Catch: java.lang.Throwable -> L45
                kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L45
                monitor-exit(r0)
                return r2
            L45:
                r6 = move-exception
                monitor-exit(r0)
                throw r6
            L48:
                return r2
            L49:
                monitor-exit(r0)
                throw r6
        }

        public final int e(p506z0.M r21, M0.g r22) {
                r20 = this;
                r0 = r22
                r1 = 1
                java.lang.Object r2 = M0.n.f11908c
                monitor-enter(r2)
                r3 = r20
                F.G r3 = r3.f85902e     // Catch: java.lang.Throwable -> L103
                monitor-exit(r2)
                int r2 = r3.f3524e
                r4 = 0
                if (r2 == 0) goto L12
                r2 = r1
                goto L13
            L12:
                r2 = r4
            L13:
                r5 = 7
                if (r2 == 0) goto L100
                B0.c r2 = C4.f.e()
                T[] r6 = r2.f755a
                int r7 = r2.f757c
                r8 = r4
            L1f:
                if (r8 >= r7) goto L2a
                r9 = r6[r8]
                z0.O r9 = (p506z0.O) r9
                r9.start()
                int r8 = r8 + r1
                goto L1f
            L2a:
                java.lang.Object[] r6 = r3.f3521b     // Catch: java.lang.Throwable -> L88
                int[] r7 = r3.f3522c     // Catch: java.lang.Throwable -> L88
                long[] r3 = r3.f3520a     // Catch: java.lang.Throwable -> L88
                int r8 = r3.length     // Catch: java.lang.Throwable -> L88
                int r8 = r8 + (-2)
                if (r8 < 0) goto Ld5
                r9 = r4
                r10 = r5
            L37:
                r11 = r3[r9]     // Catch: java.lang.Throwable -> L88
                long r13 = ~r11     // Catch: java.lang.Throwable -> L88
                long r13 = r13 << r5
                long r13 = r13 & r11
                r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r13 = r13 & r15
                int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                if (r13 == 0) goto Lc4
                int r13 = r9 - r8
                int r13 = ~r13     // Catch: java.lang.Throwable -> L88
                int r13 = r13 >>> 31
                r14 = 8
                int r13 = 8 - r13
                r15 = r4
            L50:
                if (r15 >= r13) goto Lbc
                r16 = 255(0xff, double:1.26E-321)
                long r16 = r11 & r16
                r18 = 128(0x80, double:6.3E-322)
                int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
                if (r16 >= 0) goto Laa
                int r16 = r9 << 3
                int r16 = r16 + r15
                r17 = r6[r16]     // Catch: java.lang.Throwable -> L88
                r20 = r5
                r5 = r7[r16]     // Catch: java.lang.Throwable -> L88
                r21 = r14
                r14 = r17
                M0.w r14 = (M0.w) r14     // Catch: java.lang.Throwable -> L88
                if (r5 == r1) goto L71
                r16 = r1
                goto Lb0
            L71:
                boolean r5 = r14 instanceof p506z0.M     // Catch: java.lang.Throwable -> L88
                if (r5 == 0) goto L8d
                z0.M r14 = (p506z0.M) r14     // Catch: java.lang.Throwable -> L88
                z0.M$a<T> r5 = r14.f85898d     // Catch: java.lang.Throwable -> L88
                M0.y r5 = M0.n.i(r5, r0)     // Catch: java.lang.Throwable -> L88
                z0.M$a r5 = (z0.M.a) r5     // Catch: java.lang.Throwable -> L88
                r16 = r1
                oi.a<T> r1 = r14.f85896b     // Catch: java.lang.Throwable -> La8
                z0.M$a r1 = r14.n(r5, r0, r4, r1)     // Catch: java.lang.Throwable -> La8
                goto L97
            L88:
                r0 = move-exception
                r16 = r1
                goto Lee
            L8d:
                r16 = r1
                M0.y r1 = r14.L()     // Catch: java.lang.Throwable -> La8
                M0.y r1 = M0.n.i(r1, r0)     // Catch: java.lang.Throwable -> La8
            L97:
                int r10 = r10 * 31
                int r5 = java.lang.System.identityHashCode(r1)     // Catch: java.lang.Throwable -> La8
                int r10 = r10 + r5
                int r10 = r10 * 31
                long r4 = r1.f11955a     // Catch: java.lang.Throwable -> La8
                int r1 = java.lang.Long.hashCode(r4)     // Catch: java.lang.Throwable -> La8
                int r10 = r10 + r1
                goto Lb0
            La8:
                r0 = move-exception
                goto Lee
            Laa:
                r16 = r1
                r20 = r5
                r21 = r14
            Lb0:
                long r11 = r11 >> r21
                int r15 = r15 + 1
                r5 = r20
                r14 = r21
                r1 = r16
                r4 = 0
                goto L50
            Lbc:
                r16 = r1
                r20 = r5
                r1 = r14
                if (r13 != r1) goto Lda
                goto Lc8
            Lc4:
                r16 = r1
                r20 = r5
            Lc8:
                if (r9 == r8) goto Ld3
                int r9 = r9 + 1
                r5 = r20
                r1 = r16
                r4 = 0
                goto L37
            Ld3:
                r5 = r10
                goto Ld9
            Ld5:
                r16 = r1
                r20 = r5
            Ld9:
                r10 = r5
            Lda:
                kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> La8
                T[] r0 = r2.f755a
                int r1 = r2.f757c
                r4 = 0
            Le1:
                if (r4 >= r1) goto Led
                r2 = r0[r4]
                z0.O r2 = (p506z0.O) r2
                r2.a()
                int r4 = r4 + 1
                goto Le1
            Led:
                return r10
            Lee:
                T[] r1 = r2.f755a
                int r2 = r2.f757c
                r4 = 0
            Lf3:
                if (r4 >= r2) goto Lff
                r3 = r1[r4]
                z0.O r3 = (p506z0.O) r3
                r3.a()
                int r4 = r4 + 1
                goto Lf3
            Lff:
                throw r0
            L100:
                r20 = r5
                return r20
            L103:
                r0 = move-exception
                monitor-exit(r2)
                throw r0
        }
    }

    public M(p308oi.a<? extends T> r3, p506z0.t1<T> r4) {
            r2 = this;
            r2.<init>()
            r2.f85896b = r3
            r2.f85897c = r4
            z0.M$a r3 = new z0.M$a
            M0.g r4 = M0.n.j()
            long r0 = r4.g()
            r3.<init>(r0)
            r2.f85898d = r3
            return
    }

    @Override // M0.w
    public final M0.y L() {
            r0 = this;
            z0.M$a<T> r0 = r0.f85898d
            return r0
    }

    @Override // p506z0.N
    public final p506z0.t1<T> b() {
            r0 = this;
            z0.t1<T> r0 = r0.f85897c
            return r0
    }

    @Override // M0.w
    public final void d(M0.y r1) {
            r0 = this;
            z0.M$a r1 = (z0.M.a) r1
            r0.f85898d = r1
            return
    }

    @Override // p506z0.D1
    public final T getValue() {
            r4 = this;
            M0.g r0 = M0.n.j()
            oi.l r0 = r0.e()
            if (r0 == 0) goto Ld
            r0.invoke(r4)
        Ld:
            M0.g r0 = M0.n.j()
            z0.M$a<T> r1 = r4.f85898d
            M0.y r1 = M0.n.i(r1, r0)
            z0.M$a r1 = (z0.M.a) r1
            r2 = 1
            oi.a<T> r3 = r4.f85896b
            z0.M$a r4 = r4.n(r1, r0, r2, r3)
            java.lang.Object r4 = r4.f85903f
            return r4
    }

    public final z0.M.a<T> n(z0.M.a<T> r22, M0.g r23, boolean r24, p308oi.a<? extends T> r25) {
            r21 = this;
            r1 = r21
            r6 = r22
            r7 = 1
            r0 = r23
            boolean r2 = r6.d(r1, r0)
            r8 = 0
            if (r2 == 0) goto Ld7
            if (r24 == 0) goto Ld6
            B0.c r1 = C4.f.e()
            T[] r2 = r1.f755a
            int r3 = r1.f757c
            r4 = r8
        L19:
            if (r4 >= r3) goto L24
            r5 = r2[r4]
            z0.O r5 = (p506z0.O) r5
            r5.start()
            int r4 = r4 + r7
            goto L19
        L24:
            F.G r2 = r6.f85902e     // Catch: java.lang.Throwable -> L39
            H0.p<H0.j> r3 = p506z0.u1.f86187a     // Catch: java.lang.Throwable -> L39
            java.lang.Object r4 = r3.a()     // Catch: java.lang.Throwable -> L39
            H0.j r4 = (H0.j) r4     // Catch: java.lang.Throwable -> L39
            if (r4 != 0) goto L3e
            H0.j r4 = new H0.j     // Catch: java.lang.Throwable -> L39
            r4.<init>(r8)     // Catch: java.lang.Throwable -> L39
            r3.b(r4)     // Catch: java.lang.Throwable -> L39
            goto L3e
        L39:
            r0 = move-exception
            r16 = r7
            goto Lc4
        L3e:
            int r3 = r4.f5946a     // Catch: java.lang.Throwable -> L39
            java.lang.Object[] r5 = r2.f3521b     // Catch: java.lang.Throwable -> L39
            int[] r9 = r2.f3522c     // Catch: java.lang.Throwable -> L39
            long[] r2 = r2.f3520a     // Catch: java.lang.Throwable -> L39
            int r10 = r2.length     // Catch: java.lang.Throwable -> L39
            int r10 = r10 + (-2)
            if (r10 < 0) goto Lad
            r11 = r8
        L4c:
            r12 = r2[r11]     // Catch: java.lang.Throwable -> L39
            long r14 = ~r12
            r16 = 7
            long r14 = r14 << r16
            long r14 = r14 & r12
            r16 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r14 = r14 & r16
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 == 0) goto La3
            int r14 = r11 - r10
            int r14 = ~r14
            int r14 = r14 >>> 31
            r15 = 8
            int r14 = 8 - r14
            r16 = r7
            r7 = r8
        L6b:
            if (r7 >= r14) goto L9f
            r17 = 255(0xff, double:1.26E-321)
            long r17 = r12 & r17
            r19 = 128(0x80, double:6.3E-322)
            int r17 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r17 >= 0) goto L95
            int r17 = r11 << 3
            int r17 = r17 + r7
            r18 = r5[r17]     // Catch: java.lang.Throwable -> L93
            r17 = r9[r17]     // Catch: java.lang.Throwable -> L93
            r8 = r18
            M0.w r8 = (M0.w) r8     // Catch: java.lang.Throwable -> L93
            r21 = r15
            int r15 = r3 + r17
            r4.f5946a = r15     // Catch: java.lang.Throwable -> L93
            oi.l r15 = r0.e()     // Catch: java.lang.Throwable -> L93
            if (r15 == 0) goto L97
            r15.invoke(r8)     // Catch: java.lang.Throwable -> L93
            goto L97
        L93:
            r0 = move-exception
            goto Lc4
        L95:
            r21 = r15
        L97:
            long r12 = r12 >> r21
            int r7 = r7 + 1
            r15 = r21
            r8 = 0
            goto L6b
        L9f:
            r7 = r15
            if (r14 != r7) goto Laf
            goto La5
        La3:
            r16 = r7
        La5:
            if (r11 == r10) goto Laf
            int r11 = r11 + 1
            r7 = r16
            r8 = 0
            goto L4c
        Lad:
            r16 = r7
        Laf:
            r4.f5946a = r3     // Catch: java.lang.Throwable -> L93
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L93
            T[] r0 = r1.f755a
            int r1 = r1.f757c
            r8 = 0
        Lb8:
            if (r8 >= r1) goto Ld6
            r2 = r0[r8]
            z0.O r2 = (p506z0.O) r2
            r2.a()
            int r8 = r8 + 1
            goto Lb8
        Lc4:
            T[] r2 = r1.f755a
            int r1 = r1.f757c
            r8 = 0
        Lc9:
            if (r8 >= r1) goto Ld5
            r3 = r2[r8]
            z0.O r3 = (p506z0.O) r3
            r3.a()
            int r8 = r8 + 1
            goto Lc9
        Ld5:
            throw r0
        Ld6:
            return r6
        Ld7:
            r16 = r7
            F.G r3 = new F.G
            r0 = 0
            r3.<init>(r0)
            H0.p<H0.j> r0 = p506z0.u1.f86187a
            java.lang.Object r2 = r0.a()
            H0.j r2 = (H0.j) r2
            if (r2 != 0) goto Lf3
            H0.j r2 = new H0.j
            r7 = 0
            r2.<init>(r7)
            r0.b(r2)
            goto Lf4
        Lf3:
            r7 = 0
        Lf4:
            int r4 = r2.f5946a
            B0.c r8 = C4.f.e()
            T[] r0 = r8.f755a
            int r5 = r8.f757c
            r9 = r7
        Lff:
            if (r9 >= r5) goto L10b
            r10 = r0[r9]
            z0.O r10 = (p506z0.O) r10
            r10.start()
            int r9 = r9 + 1
            goto Lff
        L10b:
            int r0 = r4 + 1
            r2.f5946a = r0     // Catch: java.lang.Throwable -> L1a5
            b0.J0 r0 = new b0.J0     // Catch: java.lang.Throwable -> L1a5
            r5 = 1
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L1a5
            r5 = r25
            java.lang.Object r0 = M0.g.a.c(r0, r5)     // Catch: java.lang.Throwable -> L1a5
            r2.f5946a = r4     // Catch: java.lang.Throwable -> L1a5
            T[] r2 = r8.f755a
            int r4 = r8.f757c
            r8 = r7
        L122:
            if (r8 >= r4) goto L12e
            r5 = r2[r8]
            z0.O r5 = (p506z0.O) r5
            r5.a()
            int r8 = r8 + 1
            goto L122
        L12e:
            java.lang.Object r2 = M0.n.f11908c
            monitor-enter(r2)
            M0.g r4 = M0.n.j()     // Catch: java.lang.Throwable -> L151
            java.lang.Object r5 = r6.f85903f     // Catch: java.lang.Throwable -> L151
            java.lang.Object r7 = z0.M.a.f85899h     // Catch: java.lang.Throwable -> L151
            if (r5 == r7) goto L153
            z0.t1<T> r7 = r1.f85897c     // Catch: java.lang.Throwable -> L151
            if (r7 == 0) goto L153
            boolean r5 = r7.a(r0, r5)     // Catch: java.lang.Throwable -> L151
            r7 = r16
            if (r5 != r7) goto L153
            r6.f85902e = r3     // Catch: java.lang.Throwable -> L151
            int r0 = r6.e(r1, r4)     // Catch: java.lang.Throwable -> L151
            r6.f85904g = r0     // Catch: java.lang.Throwable -> L151
            r5 = r6
            goto L171
        L151:
            r0 = move-exception
            goto L1a3
        L153:
            z0.M$a<T> r5 = r1.f85898d     // Catch: java.lang.Throwable -> L151
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L151
            M0.y r6 = M0.n.m(r5, r1)     // Catch: java.lang.Throwable -> L1a0
            r6.a(r5)     // Catch: java.lang.Throwable -> L1a0
            long r7 = r4.g()     // Catch: java.lang.Throwable -> L1a0
            r6.f11955a = r7     // Catch: java.lang.Throwable -> L1a0
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L151
            r5 = r6
            z0.M$a r5 = (z0.M.a) r5     // Catch: java.lang.Throwable -> L151
            r5.f85902e = r3     // Catch: java.lang.Throwable -> L151
            int r1 = r5.e(r1, r4)     // Catch: java.lang.Throwable -> L151
            r5.f85904g = r1     // Catch: java.lang.Throwable -> L151
            r5.f85903f = r0     // Catch: java.lang.Throwable -> L151
        L171:
            monitor-exit(r2)
            H0.p<H0.j> r0 = p506z0.u1.f86187a
            java.lang.Object r0 = r0.a()
            H0.j r0 = (H0.j) r0
            if (r0 == 0) goto L19f
            int r0 = r0.f5946a
            if (r0 != 0) goto L19f
            M0.g r0 = M0.n.j()
            r0.m()
            monitor-enter(r2)
            M0.g r0 = M0.n.j()     // Catch: java.lang.Throwable -> L19c
            long r3 = r0.g()     // Catch: java.lang.Throwable -> L19c
            r5.f85900c = r3     // Catch: java.lang.Throwable -> L19c
            int r0 = r0.h()     // Catch: java.lang.Throwable -> L19c
            r5.f85901d = r0     // Catch: java.lang.Throwable -> L19c
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L19c
            monitor-exit(r2)
            return r5
        L19c:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L19f:
            return r5
        L1a0:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L151
            throw r0     // Catch: java.lang.Throwable -> L151
        L1a3:
            monitor-exit(r2)
            throw r0
        L1a5:
            r0 = move-exception
            T[] r1 = r8.f755a
            int r2 = r8.f757c
            r8 = r7
        L1ab:
            if (r8 >= r2) goto L1b9
            r3 = r1[r8]
            z0.O r3 = (p506z0.O) r3
            r3.a()
            r16 = 1
            int r8 = r8 + 1
            goto L1ab
        L1b9:
            throw r0
    }

    @Override // p506z0.N
    public final z0.M.a t() {
            r4 = this;
            M0.g r0 = M0.n.j()
            z0.M$a<T> r1 = r4.f85898d
            M0.y r1 = M0.n.i(r1, r0)
            z0.M$a r1 = (z0.M.a) r1
            r2 = 0
            oi.a<T> r3 = r4.f85896b
            z0.M$a r4 = r4.n(r1, r0, r2, r3)
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            z0.M$a<T> r0 = r3.f85898d
            M0.y r0 = M0.n.h(r0)
            z0.M$a r0 = (z0.M.a) r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DerivedState(value="
            r0.<init>(r1)
            z0.M$a<T> r1 = r3.f85898d
            M0.y r1 = M0.n.h(r1)
            z0.M$a r1 = (z0.M.a) r1
            M0.g r2 = M0.n.j()
            boolean r2 = r1.d(r3, r2)
            if (r2 == 0) goto L28
            java.lang.Object r1 = r1.f85903f
            java.lang.String r1 = java.lang.String.valueOf(r1)
            goto L2a
        L28:
            java.lang.String r1 = "<Not calculated>"
        L2a:
            r0.append(r1)
            java.lang.String r1 = ")@"
            r0.append(r1)
            int r3 = r3.hashCode()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
