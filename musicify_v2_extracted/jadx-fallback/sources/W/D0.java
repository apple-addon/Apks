package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W.H f24369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p252m1.M0 f24370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W.G0 f24371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f24372d;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements W.C2640f0.b, W.E0, W.C2640f0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f24373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ad.c f24374b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final W.I0 f24375c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p308oi.l<W.C2640f0.c, kotlin.Unit> f24376d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public O1.a f24377e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public m1.M0.b f24378f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public m1.M0.a f24379g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f24380h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f24381i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f24382j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public java.lang.Object f24383k;
        public boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public W.D0.a.C0254a f24384m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f24385n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public long f24386o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public long f24387p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public long f24388q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f24389r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final /* synthetic */ W.D0 f24390s;

        /* JADX INFO: renamed from: W.D0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class C0254a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.util.List<W.C2640f0> f24391a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.util.List<W.E0>[] f24392b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f24393c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f24394d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f24395e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ W.D0.a f24396f;

            public C0254a(W.D0.a r1, java.util.List<W.C2640f0> r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f24396f = r1
                    r0.f24391a = r2
                    int r1 = r2.size()
                    java.util.List[] r1 = new java.util.List[r1]
                    r0.f24392b = r1
                    java.util.Collection r2 = (java.util.Collection) r2
                    boolean r0 = r2.isEmpty()
                    if (r0 == 0) goto L1c
                    java.lang.String r0 = "NestedPrefetchController shouldn't be created with no states"
                    R.d.a(r0)
                L1c:
                    return
            }
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public a(W.D0 r1, int r2, Ad.c r3, W.I0 r4, p308oi.l<? super W.C2640f0.c, kotlin.Unit> r5) {
                r0 = this;
                r0.<init>()
                r0.f24390s = r1
                r0.f24373a = r2
                r0.f24374b = r3
                r0.f24375c = r4
                r0.f24376d = r5
                long r1 = Hj.e.a()
                r0.f24388q = r1
                return
        }

        @Override // W.C2640f0.c
        public final long a(int r1) {
                r0 = this;
                m1.M0$b r0 = r0.f24378f
                if (r0 == 0) goto L9
                long r0 = r0.a(r1)
                return r0
            L9:
                r0 = 0
                return r0
        }

        @Override // W.C2640f0.c
        public final int b() {
                r0 = this;
                m1.M0$b r0 = r0.f24378f
                if (r0 == 0) goto L9
                int r0 = r0.b()
                return r0
            L9:
                r0 = 0
                return r0
        }

        @Override // W.C2640f0.b
        public final void c() {
                r1 = this;
                r0 = 1
                r1.f24385n = r0
                return
        }

        @Override // W.C2640f0.b
        public final void cancel() {
                r1 = this;
                boolean r0 = r1.f24381i
                if (r0 != 0) goto La
                r0 = 1
                r1.f24381i = r0
                r1.e()
            La:
                return
        }

        @Override // W.E0
        public final boolean d(W.F0 r3) {
                r2 = this;
                W.D0 r0 = r2.f24390s
                boolean r0 = r0.f24372d
                if (r0 != 0) goto L8
                r2 = 0
                return r2
            L8:
                boolean r0 = r2.f24385n
                if (r0 == 0) goto L1e
                java.lang.String r0 = "compose:lazy:prefetch:execute:urgent"
                android.os.Trace.beginSection(r0)
                boolean r2 = r2.f(r3)     // Catch: java.lang.Throwable -> L19
                android.os.Trace.endSection()
                goto L22
            L19:
                r2 = move-exception
                android.os.Trace.endSection()
                throw r2
            L1e:
                boolean r2 = r2.f(r3)
            L22:
                java.lang.String r3 = "compose:lazy:prefetch:execute:item"
                r0 = -1
                android.os.Trace.setCounter(r3, r0)
                return r2
        }

        public final void e() {
                r2 = this;
                m1.M0$a r0 = r2.f24379g
                if (r0 == 0) goto L7
                r0.cancel()
            L7:
                r0 = 0
                r2.f24379g = r0
                m1.M0$b r1 = r2.f24378f
                if (r1 == 0) goto L11
                r1.dispose()
            L11:
                r2.f24378f = r0
                r2.f24384m = r0
                return
        }

        public final boolean f(W.F0 r19) {
                r18 = this;
                r0 = r18
                r1 = 1
                int r2 = r0.f24373a
                long r3 = (long) r2
                java.lang.String r5 = "compose:lazy:prefetch:execute:item"
                android.os.Trace.setCounter(r5, r3)
                W.D0 r6 = r0.f24390s
                W.H r6 = r6.f24369a
                F7.f r6 = r6.f24403b
                java.lang.Object r6 = r6.invoke()
                W.L r6 = (W.L) r6
                boolean r7 = r0.f24381i
                r8 = 0
                if (r7 != 0) goto L292
                int r7 = r6.getItemCount()
                if (r2 < 0) goto L292
                if (r2 >= r7) goto L292
                java.lang.Object r7 = r6.f(r2)
                java.lang.Object r9 = r0.f24383k
                if (r9 == 0) goto L36
                boolean r9 = r7.equals(r9)
                if (r9 != 0) goto L36
                r0.e()
                return r8
            L36:
                java.lang.Object r2 = r6.d(r2)
                Ad.c r6 = r0.f24374b
                java.lang.Object r9 = r6.f429d
                W.b r9 = (W.C2631b) r9
                java.lang.Object r10 = r6.f428c
                if (r10 != r2) goto L47
                if (r9 == 0) goto L47
                goto L60
            L47:
                java.lang.Object r9 = r6.f427b
                F.K r9 = (F.K) r9
                java.lang.Object r10 = r9.d(r2)
                if (r10 != 0) goto L59
                W.b r10 = new W.b
                r10.<init>()
                r9.m(r2, r10)
            L59:
                r9 = r10
                W.b r9 = (W.C2631b) r9
                r6.f428c = r2
                r6.f429d = r9
            L60:
                r0.g()
                long r10 = r19.a()
                r0.f24386o = r10
                long r12 = Hj.e.a()
                r0.f24388q = r12
                r12 = 0
                r0.f24387p = r12
                java.lang.String r6 = "compose:lazy:prefetch:available_time_nanos"
                android.os.Trace.setCounter(r6, r10)
                boolean r6 = r0.g()
                if (r6 != 0) goto La8
                long r10 = r0.f24386o
                long r14 = r9.f24463a
                r16 = r12
                long r12 = r9.f24464b
                long r14 = r14 + r12
                boolean r6 = r0.k(r10, r14)
                if (r6 == 0) goto La0
                java.lang.String r6 = "compose:lazy:prefetch:compose"
                android.os.Trace.beginSection(r6)
                r0.i(r7, r2, r9)     // Catch: java.lang.Throwable -> L9b
                kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L9b
                android.os.Trace.endSection()
                goto La0
            L9b:
                r0 = move-exception
                android.os.Trace.endSection()
                throw r0
            La0:
                boolean r2 = r0.g()
                if (r2 != 0) goto Laa
                goto L236
            La8:
                r16 = r12
            Laa:
                m1.M0$a r2 = r0.f24379g
                r6 = 0
                if (r2 == 0) goto Led
                long r10 = r0.f24386o
                long r12 = r9.f24465c
                boolean r2 = r0.k(r10, r12)
                if (r2 == 0) goto L236
                java.lang.String r2 = "compose:lazy:prefetch:apply"
                android.os.Trace.beginSection(r2)
                m1.M0$a r2 = r0.f24379g     // Catch: java.lang.Throwable -> Ldf
                if (r2 == 0) goto Le1
                m1.M0$b r2 = r2.apply()     // Catch: java.lang.Throwable -> Ldf
                r0.f24378f = r2     // Catch: java.lang.Throwable -> Ldf
                r0.f24379g = r6     // Catch: java.lang.Throwable -> Ldf
                r0.f24382j = r1     // Catch: java.lang.Throwable -> Ldf
                kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Ldf
                android.os.Trace.endSection()
                r0.l()
                long r10 = r0.f24387p
                long r12 = r9.f24465c
                long r10 = W.C2631b.a(r10, r12)
                r9.f24465c = r10
                goto Led
            Ldf:
                r0 = move-exception
                goto Le9
            Le1:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> Ldf
                java.lang.String r1 = "Nothing to apply!"
                r0.<init>(r1)     // Catch: java.lang.Throwable -> Ldf
                throw r0     // Catch: java.lang.Throwable -> Ldf
            Le9:
                android.os.Trace.endSection()
                throw r0
            Led:
                boolean r2 = r0.l
                if (r2 != 0) goto L10f
                long r10 = r0.f24386o
                int r2 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
                if (r2 <= 0) goto L236
                java.lang.String r2 = "compose:lazy:prefetch:resolve-nested"
                android.os.Trace.beginSection(r2)
                W.D0$a$a r2 = r0.j()     // Catch: java.lang.Throwable -> L10a
                r0.f24384m = r2     // Catch: java.lang.Throwable -> L10a
                r0.l = r1     // Catch: java.lang.Throwable -> L10a
                kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L10a
                android.os.Trace.endSection()
                goto L10f
            L10a:
                r0 = move-exception
                android.os.Trace.endSection()
                throw r0
            L10f:
                W.D0$a$a r2 = r0.f24384m
                if (r2 == 0) goto L1e7
                int r7 = r9.f24467e
                boolean r10 = r0.f24385n
                java.util.List<W.E0>[] r11 = r2.f24392b
                int r12 = r2.f24393c
                java.util.List<W.f0> r13 = r2.f24391a
                int r14 = r13.size()
                if (r12 < r14) goto L125
                goto L1e7
            L125:
                W.D0$a r12 = r2.f24396f
                boolean r12 = r12.f24381i
                if (r12 == 0) goto L130
                java.lang.String r12 = "Should not execute nested prefetch on canceled request"
                R.d.c(r12)
            L130:
                java.lang.String r12 = "compose:lazy:prefetch:update_nested_prefetch_count"
                android.os.Trace.beginSection(r12)
                r12 = r13
                java.util.Collection r12 = (java.util.Collection) r12     // Catch: java.lang.Throwable -> L1e2
                int r12 = r12.size()     // Catch: java.lang.Throwable -> L1e2
                r14 = r8
            L13d:
                if (r14 >= r12) goto L149
                java.lang.Object r15 = r13.get(r14)     // Catch: java.lang.Throwable -> L1e2
                W.f0 r15 = (W.C2640f0) r15     // Catch: java.lang.Throwable -> L1e2
                r15.f24497e = r7     // Catch: java.lang.Throwable -> L1e2
                int r14 = r14 + r1
                goto L13d
            L149:
                kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1e2
                android.os.Trace.endSection()
                java.lang.String r7 = "compose:lazy:prefetch:nested"
                android.os.Trace.beginSection(r7)
            L153:
                int r7 = r2.f24393c     // Catch: java.lang.Throwable -> L1dd
                int r12 = r13.size()     // Catch: java.lang.Throwable -> L1dd
                if (r7 >= r12) goto L1d7
                int r7 = r2.f24393c     // Catch: java.lang.Throwable -> L1dd
                r7 = r11[r7]     // Catch: java.lang.Throwable -> L1dd
                if (r7 != 0) goto L191
                long r14 = r19.a()     // Catch: java.lang.Throwable -> L1dd
                int r7 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                if (r7 > 0) goto L16d
                android.os.Trace.endSection()
                return r1
            L16d:
                int r7 = r2.f24393c     // Catch: java.lang.Throwable -> L1dd
                java.lang.Object r12 = r13.get(r7)     // Catch: java.lang.Throwable -> L1dd
                W.f0 r12 = (W.C2640f0) r12     // Catch: java.lang.Throwable -> L1dd
                oi.l<? super W.A0, kotlin.Unit> r14 = r12.f24494b     // Catch: java.lang.Throwable -> L1dd
                if (r14 != 0) goto L17c
                bi.x r12 = p042bi.x.f36258a     // Catch: java.lang.Throwable -> L1dd
                goto L18f
            L17c:
                W.f0$a r15 = new W.f0$a     // Catch: java.lang.Throwable -> L1dd
                int r6 = r12.f24497e     // Catch: java.lang.Throwable -> L1dd
                r15.<init>(r12, r6)     // Catch: java.lang.Throwable -> L1dd
                r14.invoke(r15)     // Catch: java.lang.Throwable -> L1dd
                java.util.ArrayList r6 = r15.f24501b     // Catch: java.lang.Throwable -> L1dd
                int r14 = r6.size()     // Catch: java.lang.Throwable -> L1dd
                r12.f24499g = r14     // Catch: java.lang.Throwable -> L1dd
                r12 = r6
            L18f:
                r11[r7] = r12     // Catch: java.lang.Throwable -> L1dd
            L191:
                int r6 = r2.f24393c     // Catch: java.lang.Throwable -> L1dd
                r6 = r11[r6]     // Catch: java.lang.Throwable -> L1dd
                kotlin.jvm.internal.l.d(r6)     // Catch: java.lang.Throwable -> L1dd
            L198:
                int r7 = r2.f24394d     // Catch: java.lang.Throwable -> L1dd
                int r12 = r6.size()     // Catch: java.lang.Throwable -> L1dd
                if (r7 >= r12) goto L1cb
                int r7 = r2.f24394d     // Catch: java.lang.Throwable -> L1dd
                java.lang.Object r7 = r6.get(r7)     // Catch: java.lang.Throwable -> L1dd
                W.E0 r7 = (W.E0) r7     // Catch: java.lang.Throwable -> L1dd
                if (r10 == 0) goto L1b7
                boolean r12 = r7 instanceof W.D0.a     // Catch: java.lang.Throwable -> L1dd
                if (r12 == 0) goto L1b2
                r12 = r7
                W.D0$a r12 = (W.D0.a) r12     // Catch: java.lang.Throwable -> L1dd
                goto L1b3
            L1b2:
                r12 = 0
            L1b3:
                if (r12 == 0) goto L1b7
                r12.f24385n = r1     // Catch: java.lang.Throwable -> L1dd
            L1b7:
                r2.f24395e = r1     // Catch: java.lang.Throwable -> L1dd
                r12 = r19
                boolean r7 = r7.d(r12)     // Catch: java.lang.Throwable -> L1dd
                if (r7 == 0) goto L1c5
                android.os.Trace.endSection()
                return r1
            L1c5:
                int r7 = r2.f24394d     // Catch: java.lang.Throwable -> L1dd
                int r7 = r7 + r1
                r2.f24394d = r7     // Catch: java.lang.Throwable -> L1dd
                goto L198
            L1cb:
                r12 = r19
                r2.f24394d = r8     // Catch: java.lang.Throwable -> L1dd
                int r6 = r2.f24393c     // Catch: java.lang.Throwable -> L1dd
                int r6 = r6 + r1
                r2.f24393c = r6     // Catch: java.lang.Throwable -> L1dd
                r6 = 0
                goto L153
            L1d7:
                kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1dd
                android.os.Trace.endSection()
                goto L1e7
            L1dd:
                r0 = move-exception
                android.os.Trace.endSection()
                throw r0
            L1e2:
                r0 = move-exception
                android.os.Trace.endSection()
                throw r0
            L1e7:
                W.D0$a$a r2 = r0.f24384m
                if (r2 == 0) goto L1fb
                boolean r2 = r2.f24395e
                if (r2 != r1) goto L1fb
                r0.l()
                android.os.Trace.setCounter(r5, r3)
                W.D0$a$a r2 = r0.f24384m
                if (r2 == 0) goto L1fb
                r2.f24395e = r8
            L1fb:
                boolean r2 = r0.f24380h
                if (r2 != 0) goto L237
                O1.a r2 = r0.f24377e
                if (r2 == 0) goto L237
                long r3 = r0.f24386o
                long r5 = r9.f24466d
                boolean r3 = r0.k(r3, r5)
                if (r3 == 0) goto L236
                java.lang.String r3 = "compose:lazy:prefetch:measure"
                android.os.Trace.beginSection(r3)
                long r2 = r2.f14391a     // Catch: java.lang.Throwable -> L231
                r0.h(r2)     // Catch: java.lang.Throwable -> L231
                kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L231
                android.os.Trace.endSection()
                r0.l()
                long r2 = r0.f24387p
                long r4 = r9.f24466d
                long r2 = W.C2631b.a(r2, r4)
                r9.f24466d = r2
                oi.l<W.f0$c, kotlin.Unit> r2 = r0.f24376d
                if (r2 == 0) goto L237
                r2.invoke(r0)
                goto L237
            L231:
                r0 = move-exception
                android.os.Trace.endSection()
                throw r0
            L236:
                return r1
            L237:
                W.D0$a$a r2 = r0.f24384m
                boolean r3 = r0.f24380h
                if (r3 == 0) goto L291
                boolean r0 = r0.l
                if (r0 == 0) goto L291
                if (r2 == 0) goto L291
                java.util.List<W.f0> r0 = r2.f24391a
                r2 = r0
                java.util.Collection r2 = (java.util.Collection) r2
                int r3 = r2.size()
                r4 = 2147483647(0x7fffffff, float:NaN)
                r6 = r4
                r5 = r8
            L251:
                if (r5 >= r3) goto L261
                java.lang.Object r7 = r0.get(r5)
                W.f0 r7 = (W.C2640f0) r7
                int r7 = r7.f24498f
                int r6 = java.lang.Math.min(r6, r7)
                int r5 = r5 + r1
                goto L251
            L261:
                if (r6 != r4) goto L264
                r6 = r8
            L264:
                int r3 = r9.f24467e
                r5 = -1
                if (r3 != r5) goto L26b
                r3 = r6
                goto L270
            L26b:
                int r3 = r3 * 3
                int r3 = r3 + r6
                int r3 = r3 / 4
            L270:
                r9.f24467e = r3
                int r2 = r2.size()
                r5 = r4
                r3 = r8
            L278:
                if (r3 >= r2) goto L288
                java.lang.Object r7 = r0.get(r3)
                W.f0 r7 = (W.C2640f0) r7
                int r7 = r7.f24499g
                int r5 = java.lang.Math.min(r5, r7)
                int r3 = r3 + r1
                goto L278
            L288:
                if (r5 != r4) goto L28b
                r5 = r8
            L28b:
                if (r5 >= r6) goto L291
                r0 = r16
                r9.f24466d = r0
            L291:
                return r8
            L292:
                r0.e()
                return r8
        }

        public final boolean g() {
                r2 = this;
                boolean r0 = r2.f24382j
                r1 = 1
                if (r0 != 0) goto L12
                m1.M0$a r2 = r2.f24379g
                if (r2 == 0) goto L10
                boolean r2 = r2.a()
                if (r2 != r1) goto L10
                goto L12
            L10:
                r2 = 0
                return r2
            L12:
                return r1
        }

        public final void h(long r3) {
                r2 = this;
                boolean r0 = r2.f24381i
                if (r0 == 0) goto L9
                java.lang.String r0 = "Callers should check whether the request is still valid before calling performMeasure()"
                R.d.a(r0)
            L9:
                boolean r0 = r2.f24380h
                if (r0 == 0) goto L12
                java.lang.String r0 = "Request was already measured!"
                R.d.a(r0)
            L12:
                r0 = 1
                r2.f24380h = r0
                m1.M0$b r2 = r2.f24378f
                if (r2 == 0) goto L27
                int r0 = r2.b()
                r1 = 0
            L1e:
                if (r1 >= r0) goto L26
                r2.d(r1, r3)
                int r1 = r1 + 1
                goto L1e
            L26:
                return
            L27:
                java.lang.String r2 = "performComposition() must be called before performMeasure()"
                R.d.b(r2)
                ai.h r2 = new ai.h
                r2.<init>()
                throw r2
        }

        public final void i(java.lang.Object r4, java.lang.Object r5, W.C2631b r6) {
                r3 = this;
                m1.M0$a r0 = r3.f24379g
                if (r0 != 0) goto L31
                W.D0 r0 = r3.f24390s
                W.H r1 = r0.f24369a
                int r2 = r3.f24373a
                oi.p r5 = r1.a(r4, r2, r5)
                m1.M0 r0 = r0.f24370b
                m1.P r0 = r0.a()
                o1.E r1 = r0.f64866a
                boolean r1 = r1.b()
                if (r1 != 0) goto L23
                m1.U r5 = new m1.U
                r5.<init>(r0, r4)
            L21:
                r0 = r5
                goto L2d
            L23:
                r1 = 1
                r0.l(r4, r5, r1)
                m1.V r5 = new m1.V
                r5.<init>(r0, r4)
                goto L21
            L2d:
                r3.f24379g = r0
                r3.f24383k = r4
            L31:
                r4 = 0
                r3.f24389r = r4
            L34:
                boolean r4 = r0.a()
                if (r4 != 0) goto L47
                boolean r4 = r3.f24389r
                if (r4 != 0) goto L47
                W.C0 r4 = new W.C0
                r4.<init>(r3, r6)
                r0.b(r4)
                goto L34
            L47:
                r3.l()
                boolean r4 = r3.f24389r
                if (r4 == 0) goto L59
                long r3 = r3.f24387p
                long r0 = r6.f24464b
                long r3 = W.C2631b.a(r3, r0)
                r6.f24464b = r3
                return
            L59:
                long r3 = r3.f24387p
                long r0 = r6.f24463a
                long r3 = W.C2631b.a(r3, r0)
                r6.f24463a = r3
                return
        }

        public final W.D0.a.C0254a j() {
                r4 = this;
                m1.M0$b r0 = r4.f24378f
                if (r0 == 0) goto L20
                kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
                r1.<init>()
                R4.n r2 = new R4.n
                r3 = 1
                r2.<init>(r1, r3)
                r0.c(r2)
                T r0 = r1.f62969a
                java.util.List r0 = (java.util.List) r0
                if (r0 == 0) goto L1e
                W.D0$a$a r1 = new W.D0$a$a
                r1.<init>(r4, r0)
                return r1
            L1e:
                r4 = 0
                return r4
            L20:
                java.lang.String r4 = "Should precompose before resolving nested prefetch states"
                R.d.b(r4)
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
        }

        public final boolean k(long r1, long r3) {
                r0 = this;
                boolean r0 = r0.f24385n
                if (r0 == 0) goto L6
                r3 = 0
            L6:
                int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r0 <= 0) goto Lc
                r0 = 1
                return r0
            Lc:
                r0 = 0
                return r0
        }

        public final void l() {
                r11 = this;
                long r0 = Hj.e.a()
                long r2 = r11.f24388q
                Hj.c r4 = Hj.c.NANOSECONDS
                java.lang.String r5 = "unit"
                kotlin.jvm.internal.l.g(r4, r5)
                r5 = 1
                long r7 = r2 - r5
                long r7 = r7 | r5
                r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r7 != 0) goto L2d
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 != 0) goto L24
                int r2 = Hj.a.f6551d
                r2 = 0
                goto L3d
            L24:
                long r2 = Hj.d.d(r2)
                long r2 = Hj.a.v(r2)
                goto L3d
            L2d:
                long r7 = r0 - r5
                long r5 = r5 | r7
                int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
                if (r5 != 0) goto L39
                long r2 = Hj.d.d(r0)
                goto L3d
            L39:
                long r2 = Hj.d.e(r0, r2, r4)
            L3d:
                r4 = 1
                long r5 = r2 >> r4
                int r7 = Hj.a.f6551d
                int r2 = (int) r2
                r2 = r2 & r4
                if (r2 != 0) goto L48
                r9 = r5
                goto L64
            L48:
                r2 = 9223372036854(0x8637bd05af6, double:4.5569512622224E-311)
                int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
                if (r2 <= 0) goto L52
                goto L64
            L52:
                r2 = -9223372036854(0xfffff79c842fa50a, double:NaN)
                int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
                if (r2 >= 0) goto L5e
                r9 = -9223372036854775808
                goto L64
            L5e:
                r2 = 1000000(0xf4240, float:1.401298E-39)
                long r2 = (long) r2
                long r9 = r5 * r2
            L64:
                r11.f24387p = r9
                long r2 = r11.f24386o
                long r2 = r2 - r9
                r11.f24386o = r2
                r11.f24388q = r0
                java.lang.String r11 = "compose:lazy:prefetch:available_time_nanos"
                android.os.Trace.setCounter(r11, r2)
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "HandleAndRequestImpl { index = "
                r0.<init>(r1)
                int r1 = r2.f24373a
                r0.append(r1)
                java.lang.String r1 = ", constraints = "
                r0.append(r1)
                O1.a r1 = r2.f24377e
                r0.append(r1)
                java.lang.String r1 = ", isComposed = "
                r0.append(r1)
                boolean r1 = r2.g()
                r0.append(r1)
                java.lang.String r1 = ", isMeasured = "
                r0.append(r1)
                boolean r1 = r2.f24380h
                r0.append(r1)
                java.lang.String r1 = ", isCanceled = "
                r0.append(r1)
                boolean r2 = r2.f24381i
                java.lang.String r1 = " }"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    public D0(W.H r1, p252m1.M0 r2, W.G0 r3) {
            r0 = this;
            r0.<init>()
            r0.f24369a = r1
            r0.f24370b = r2
            r0.f24371c = r3
            r1 = 1
            r0.f24372d = r1
            return
    }
}
