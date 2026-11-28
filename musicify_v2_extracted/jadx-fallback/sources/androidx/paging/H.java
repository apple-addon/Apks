package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Key f32515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.paging.b0<Key, Value> f32516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T4.b0 f32517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final T4.C2367q f32518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.paging.C2940m f32519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f32520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Pj.c f32521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.paging.N.a<Key, Value> f32522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Nj.C1725t0 f32523i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Qj.C1849y f32524j;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32525a = null;

        static {
                T4.D[] r0 = T4.D.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                T4.D r1 = T4.D.REFRESH     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                T4.D r1 = T4.D.PREPEND     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                T4.D r1 = T4.D.APPEND     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.paging.H.a.f32525a = r0
                return
        }
    }

    public H(java.lang.Object r1, androidx.paging.b0 r2, T4.b0 r3, T4.C2367q r4, androidx.paging.d0 r5, androidx.paging.G.b.a r6) {
            r0 = this;
            java.lang.String r5 = "pagingSource"
            kotlin.jvm.internal.l.g(r2, r5)
            java.lang.String r5 = "retryFlow"
            kotlin.jvm.internal.l.g(r4, r5)
            r0.<init>()
            r0.f32515a = r1
            r0.f32516b = r2
            r0.f32517c = r3
            r0.f32518d = r4
            androidx.paging.m r1 = new androidx.paging.m
            r1.<init>()
            r0.f32519e = r1
            java.util.concurrent.atomic.AtomicBoolean r1 = new java.util.concurrent.atomic.AtomicBoolean
            r2 = 0
            r1.<init>(r2)
            r0.f32520f = r1
            r1 = -2
            r2 = 6
            r4 = 0
            Pj.c r1 = Pj.k.a(r1, r2, r4)
            r0.f32521g = r1
            androidx.paging.N$a r1 = new androidx.paging.N$a
            r1.<init>(r3)
            r0.f32522h = r1
            Nj.t0 r1 = Nj.C1727u0.c()
            r0.f32523i = r1
            androidx.paging.I r2 = new androidx.paging.I
            r2.<init>(r0, r4)
            T4.l r3 = new T4.l
            r3.<init>(r1, r2, r4)
            Qj.g r1 = T4.o0.a(r3)
            androidx.paging.K r2 = new androidx.paging.K
            r2.<init>(r0, r4)
            Qj.y r3 = new Qj.y
            r3.<init>(r1, r2)
            r0.f32524j = r3
            return
    }

    public static final java.lang.Object a(androidx.paging.H r3, Qj.C1849y r4, T4.D r5, p150gi.i r6) {
            r3.getClass()
            T4.L r0 = new T4.L
            r1 = 0
            r0.<init>(r1, r3, r5)
            T4.w r2 = new T4.w
            r2.<init>(r4, r0, r1)
            Qj.g r4 = T4.o0.a(r2)
            T4.M r0 = new T4.M
            r0.<init>(r5, r1)
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r4, r2)
            T4.u r2 = new T4.u
            r2.<init>(r4, r0, r1)
            Qj.m0 r4 = new Qj.m0
            r4.<init>(r2)
            r0 = -1
            Qj.g r4 = com.apple.android.music.library3.Q0.g(r4, r0)
            T4.N r0 = new T4.N
            r0.<init>(r3, r5)
            java.lang.Object r3 = r4.collect(r0, r6)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L39
            return r3
        L39:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    public static final java.lang.Object b(androidx.paging.H r20, T4.D r21, T4.C2374y r22, kotlin.coroutines.Continuation r23) {
            r0 = r20
            r1 = r21
            r2 = r23
            r0.getClass()
            boolean r4 = r2 instanceof T4.S
            if (r4 == 0) goto L1c
            r4 = r2
            T4.S r4 = (T4.S) r4
            int r5 = r4.f20895H
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f20895H = r5
            goto L21
        L1c:
            T4.S r4 = new T4.S
            r4.<init>(r0, r2)
        L21:
            java.lang.Object r2 = r4.f20906x
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f20895H
            r7 = 0
            java.lang.String r8 = "Use doInitialLoad for LoadType == REFRESH"
            java.lang.String r9 = "message"
            java.lang.String r10 = "Paging"
            switch(r6) {
                case 0: goto L1da;
                case 1: goto L1be;
                case 2: goto L19f;
                case 3: goto L17e;
                case 4: goto L15c;
                case 5: goto L130;
                case 6: goto L11e;
                case 7: goto Lf7;
                case 8: goto Lc7;
                case 9: goto L9a;
                case 10: goto L6c;
                case 11: goto L39;
                default: goto L31;
            }
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            java.lang.Object r0 = r4.f20903h
            r1 = r0
            Zj.a r1 = (Zj.a) r1
            java.lang.Object r0 = r4.f20902g
            androidx.paging.N$a r0 = (androidx.paging.N.a) r0
            java.lang.Object r6 = r4.f20901f
            kotlin.jvm.internal.B r6 = (kotlin.jvm.internal.B) r6
            java.lang.Object r14 = r4.f20900e
            kotlin.jvm.internal.F r14 = (kotlin.jvm.internal.F) r14
            java.lang.Object r15 = r4.f20899d
            kotlin.jvm.internal.D r15 = (kotlin.jvm.internal.D) r15
            T4.y r13 = r4.f20898c
            T4.D r11 = r4.f20897b
            androidx.paging.H r12 = r4.f20896a
            p020ai.r.b(r2)
            androidx.paging.N<Key, Value> r0 = r0.f32593b     // Catch: java.lang.Throwable -> L67
            androidx.paging.m r2 = r12.f32519e     // Catch: java.lang.Throwable -> L67
            androidx.paging.m$b r2 = r2.f32813a     // Catch: java.lang.Throwable -> L67
            androidx.paging.o0$a r2 = r2.f32818c     // Catch: java.lang.Throwable -> L67
            r0.a(r2)     // Catch: java.lang.Throwable -> L67
            r1.b(r7)
            goto L31d
        L67:
            r0 = move-exception
            r1.b(r7)
            throw r0
        L6c:
            java.lang.Object r0 = r4.f20904j
            r1 = r0
            Zj.a r1 = (Zj.a) r1
            java.lang.Object r0 = r4.f20903h
            androidx.paging.b0$b r0 = (androidx.paging.b0.b) r0
            java.lang.Object r6 = r4.f20902g
            androidx.paging.b0$a r6 = (androidx.paging.b0.a) r6
            java.lang.Object r11 = r4.f20901f
            kotlin.jvm.internal.B r11 = (kotlin.jvm.internal.B) r11
            java.lang.Object r12 = r4.f20900e
            kotlin.jvm.internal.F r12 = (kotlin.jvm.internal.F) r12
            java.lang.Object r13 = r4.f20899d
            kotlin.jvm.internal.D r13 = (kotlin.jvm.internal.D) r13
            T4.y r14 = r4.f20898c
            T4.D r15 = r4.f20897b
            androidx.paging.H r3 = r4.f20896a
            p020ai.r.b(r2)     // Catch: java.lang.Throwable -> L96
            r18 = r9
            r2 = r13
            r13 = r14
            r14 = r12
            r12 = r3
            goto L5be
        L96:
            r0 = move-exception
            r3 = r7
            goto L5df
        L9a:
            java.lang.Object r0 = r4.f20905k
            androidx.paging.N r0 = (androidx.paging.N) r0
            java.lang.Object r1 = r4.f20904j
            Zj.a r1 = (Zj.a) r1
            java.lang.Object r3 = r4.f20903h
            androidx.paging.b0$b r3 = (androidx.paging.b0.b) r3
            java.lang.Object r6 = r4.f20902g
            androidx.paging.b0$a r6 = (androidx.paging.b0.a) r6
            java.lang.Object r11 = r4.f20901f
            kotlin.jvm.internal.B r11 = (kotlin.jvm.internal.B) r11
            java.lang.Object r12 = r4.f20900e
            kotlin.jvm.internal.F r12 = (kotlin.jvm.internal.F) r12
            java.lang.Object r13 = r4.f20899d
            kotlin.jvm.internal.D r13 = (kotlin.jvm.internal.D) r13
            T4.y r14 = r4.f20898c
            T4.D r15 = r4.f20897b
            androidx.paging.H r7 = r4.f20896a
            p020ai.r.b(r2)     // Catch: java.lang.Throwable -> Lc3
            r18 = r9
            goto L551
        Lc3:
            r0 = move-exception
        Lc4:
            r3 = 0
            goto L5df
        Lc7:
            Zj.c r0 = r4.l
            java.lang.Object r1 = r4.f20905k
            androidx.paging.N$a r1 = (androidx.paging.N.a) r1
            java.lang.Object r3 = r4.f20904j
            T4.D r3 = (T4.D) r3
            java.lang.Object r6 = r4.f20903h
            androidx.paging.b0$b r6 = (androidx.paging.b0.b) r6
            java.lang.Object r7 = r4.f20902g
            androidx.paging.b0$a r7 = (androidx.paging.b0.a) r7
            java.lang.Object r11 = r4.f20901f
            kotlin.jvm.internal.B r11 = (kotlin.jvm.internal.B) r11
            java.lang.Object r12 = r4.f20900e
            kotlin.jvm.internal.F r12 = (kotlin.jvm.internal.F) r12
            java.lang.Object r13 = r4.f20899d
            kotlin.jvm.internal.D r13 = (kotlin.jvm.internal.D) r13
            T4.y r14 = r4.f20898c
            T4.D r15 = r4.f20897b
            r20 = r0
            androidx.paging.H r0 = r4.f20896a
            p020ai.r.b(r2)
            r2 = r15
            r15 = r0
            r0 = r2
            r2 = r20
            goto L514
        Lf7:
            java.lang.Object r0 = r4.f20899d
            androidx.paging.N r0 = (androidx.paging.N) r0
            T4.y r1 = r4.f20898c
            Zj.a r1 = (Zj.a) r1
            T4.D r3 = r4.f20897b
            T4.y r3 = (T4.C2374y) r3
            androidx.paging.H r4 = r4.f20896a
            T4.D r4 = (T4.D) r4
            p020ai.r.b(r2)     // Catch: java.lang.Throwable -> L11a
            java.util.LinkedHashMap r0 = r0.f32591k     // Catch: java.lang.Throwable -> L11a
            androidx.paging.o0 r2 = r3.f21138b     // Catch: java.lang.Throwable -> L11a
            r0.put(r4, r2)     // Catch: java.lang.Throwable -> L11a
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L11a
            r2 = 0
            r1.b(r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L11a:
            r0 = move-exception
        L11b:
            r3 = 0
            goto L4ce
        L11e:
            java.lang.Object r0 = r4.f20901f
            Zj.a r0 = (Zj.a) r0
            java.lang.Object r1 = r4.f20900e
            androidx.paging.N$a r1 = (androidx.paging.N.a) r1
            java.lang.Object r3 = r4.f20899d
            androidx.paging.b0$b r3 = (androidx.paging.b0.b) r3
            p020ai.r.b(r2)
        L12d:
            r2 = r0
            goto L4bb
        L130:
            java.lang.Object r0 = r4.f20905k
            Zj.a r0 = (Zj.a) r0
            java.lang.Object r1 = r4.f20904j
            androidx.paging.N$a r1 = (androidx.paging.N.a) r1
            java.lang.Object r3 = r4.f20903h
            androidx.paging.b0$b r3 = (androidx.paging.b0.b) r3
            java.lang.Object r6 = r4.f20902g
            androidx.paging.b0$a r6 = (androidx.paging.b0.a) r6
            java.lang.Object r7 = r4.f20901f
            kotlin.jvm.internal.B r7 = (kotlin.jvm.internal.B) r7
            java.lang.Object r11 = r4.f20900e
            kotlin.jvm.internal.F r11 = (kotlin.jvm.internal.F) r11
            java.lang.Object r12 = r4.f20899d
            kotlin.jvm.internal.D r12 = (kotlin.jvm.internal.D) r12
            T4.y r13 = r4.f20898c
            T4.D r14 = r4.f20897b
            androidx.paging.H r15 = r4.f20896a
            p020ai.r.b(r2)
        L155:
            r19 = r1
            r1 = r0
            r0 = r19
            goto L3d7
        L15c:
            java.lang.Object r0 = r4.f20902g
            androidx.paging.b0$a r0 = (androidx.paging.b0.a) r0
            java.lang.Object r1 = r4.f20901f
            kotlin.jvm.internal.B r1 = (kotlin.jvm.internal.B) r1
            java.lang.Object r3 = r4.f20900e
            kotlin.jvm.internal.F r3 = (kotlin.jvm.internal.F) r3
            java.lang.Object r6 = r4.f20899d
            kotlin.jvm.internal.D r6 = (kotlin.jvm.internal.D) r6
            T4.y r7 = r4.f20898c
            T4.D r11 = r4.f20897b
            androidx.paging.H r12 = r4.f20896a
            p020ai.r.b(r2)
            r13 = r7
            r14 = r11
            r15 = r12
            r7 = r1
            r11 = r3
            r12 = r6
        L17b:
            r6 = r0
            goto L381
        L17e:
            java.lang.Object r0 = r4.f20903h
            kotlin.jvm.internal.F r0 = (kotlin.jvm.internal.F) r0
            java.lang.Object r1 = r4.f20902g
            java.lang.Object r3 = r4.f20901f
            Zj.a r3 = (Zj.a) r3
            java.lang.Object r6 = r4.f20900e
            kotlin.jvm.internal.F r6 = (kotlin.jvm.internal.F) r6
            java.lang.Object r7 = r4.f20899d
            kotlin.jvm.internal.D r7 = (kotlin.jvm.internal.D) r7
            T4.y r11 = r4.f20898c
            T4.D r12 = r4.f20897b
            androidx.paging.H r13 = r4.f20896a
            p020ai.r.b(r2)     // Catch: java.lang.Throwable -> L19b
            goto L2fe
        L19b:
            r0 = move-exception
        L19c:
            r2 = 0
            goto L5e6
        L19f:
            java.lang.Object r0 = r4.f20903h
            kotlin.jvm.internal.F r0 = (kotlin.jvm.internal.F) r0
            java.lang.Object r1 = r4.f20902g
            Zj.a r1 = (Zj.a) r1
            java.lang.Object r3 = r4.f20901f
            androidx.paging.N$a r3 = (androidx.paging.N.a) r3
            java.lang.Object r6 = r4.f20900e
            kotlin.jvm.internal.F r6 = (kotlin.jvm.internal.F) r6
            java.lang.Object r7 = r4.f20899d
            kotlin.jvm.internal.D r7 = (kotlin.jvm.internal.D) r7
            T4.y r11 = r4.f20898c
            T4.D r12 = r4.f20897b
            androidx.paging.H r13 = r4.f20896a
            p020ai.r.b(r2)
            goto L2cb
        L1be:
            java.lang.Object r0 = r4.f20901f
            Zj.a r0 = (Zj.a) r0
            java.lang.Object r1 = r4.f20900e
            androidx.paging.N$a r1 = (androidx.paging.N.a) r1
            java.lang.Object r3 = r4.f20899d
            kotlin.jvm.internal.D r3 = (kotlin.jvm.internal.D) r3
            T4.y r6 = r4.f20898c
            T4.D r7 = r4.f20897b
            androidx.paging.H r11 = r4.f20896a
            p020ai.r.b(r2)
            r2 = r3
            r3 = r1
            r1 = r7
            r7 = r2
            r2 = r0
            r0 = r11
            goto L20a
        L1da:
            p020ai.r.b(r2)
            T4.D r2 = T4.D.REFRESH
            if (r1 == r2) goto L5f4
            kotlin.jvm.internal.D r3 = new kotlin.jvm.internal.D
            r3.<init>()
            androidx.paging.N$a<Key, Value> r2 = r0.f32522h
            Zj.c r6 = r2.f32592a
            r4.f20896a = r0
            r4.f20897b = r1
            r7 = r22
            r4.f20898c = r7
            r4.f20899d = r3
            r4.f20900e = r2
            r4.f20901f = r6
            r11 = 1
            r4.f20895H = r11
            java.lang.Object r11 = r6.a(r4)
            if (r11 != r5) goto L203
            goto L5b6
        L203:
            r19 = r3
            r3 = r2
            r2 = r6
            r6 = r7
            r7 = r19
        L20a:
            androidx.paging.N<Key, Value> r3 = r3.f32593b     // Catch: java.lang.Throwable -> L236
            int[] r11 = androidx.paging.H.a.f32525a     // Catch: java.lang.Throwable -> L236
            int r12 = r1.ordinal()     // Catch: java.lang.Throwable -> L236
            r11 = r11[r12]     // Catch: java.lang.Throwable -> L236
            r12 = 1
            if (r11 == r12) goto L5ea
            r13 = 2
            if (r11 == r13) goto L25a
            r13 = 3
            if (r11 == r13) goto L21f
            goto L29b
        L21f:
            int r11 = r3.f32584d     // Catch: java.lang.Throwable -> L236
            androidx.paging.o0 r13 = r6.f21138b     // Catch: java.lang.Throwable -> L236
            int r13 = r13.f32834d     // Catch: java.lang.Throwable -> L236
            int r11 = r11 + r13
            int r11 = r11 + r12
            if (r11 >= 0) goto L23a
            int r12 = r7.f62967a     // Catch: java.lang.Throwable -> L236
            T4.b0 r13 = r0.f32517c     // Catch: java.lang.Throwable -> L236
            int r13 = r13.f20932a     // Catch: java.lang.Throwable -> L236
            int r11 = -r11
            int r13 = r13 * r11
            int r13 = r13 + r12
            r7.f62967a = r13     // Catch: java.lang.Throwable -> L236
            r11 = 0
            goto L23a
        L236:
            r0 = move-exception
            r3 = 0
            goto L5f0
        L23a:
            java.util.ArrayList r3 = r3.f32583c
            int r12 = p042bi.o.s(r3)     // Catch: java.lang.Throwable -> L236
            if (r11 > r12) goto L29b
        L242:
            int r13 = r7.f62967a     // Catch: java.lang.Throwable -> L236
            java.lang.Object r14 = r3.get(r11)     // Catch: java.lang.Throwable -> L236
            androidx.paging.b0$b$b r14 = (androidx.paging.b0.b.C0388b) r14     // Catch: java.lang.Throwable -> L236
            java.util.List<Value> r14 = r14.f32697a     // Catch: java.lang.Throwable -> L236
            int r14 = r14.size()     // Catch: java.lang.Throwable -> L236
            int r13 = r13 + r14
            r7.f62967a = r13     // Catch: java.lang.Throwable -> L236
            if (r11 == r12) goto L29b
            r17 = 1
            int r11 = r11 + 1
            goto L242
        L25a:
            int r11 = r3.f32584d     // Catch: java.lang.Throwable -> L236
            androidx.paging.o0 r12 = r6.f21138b     // Catch: java.lang.Throwable -> L236
            int r12 = r12.f32833c     // Catch: java.lang.Throwable -> L236
            int r11 = r11 + r12
            r17 = 1
            int r11 = r11 + (-1)
            java.util.ArrayList r3 = r3.f32583c
            int r12 = p042bi.o.s(r3)     // Catch: java.lang.Throwable -> L236
            if (r11 <= r12) goto L280
            int r12 = r7.f62967a     // Catch: java.lang.Throwable -> L236
            T4.b0 r13 = r0.f32517c     // Catch: java.lang.Throwable -> L236
            int r13 = r13.f20932a     // Catch: java.lang.Throwable -> L236
            int r14 = p042bi.o.s(r3)     // Catch: java.lang.Throwable -> L236
            int r11 = r11 - r14
            int r11 = r11 * r13
            int r11 = r11 + r12
            r7.f62967a = r11     // Catch: java.lang.Throwable -> L236
            int r11 = p042bi.o.s(r3)     // Catch: java.lang.Throwable -> L236
        L280:
            if (r11 < 0) goto L29b
            r12 = 0
        L283:
            int r13 = r7.f62967a     // Catch: java.lang.Throwable -> L236
            java.lang.Object r14 = r3.get(r12)     // Catch: java.lang.Throwable -> L236
            androidx.paging.b0$b$b r14 = (androidx.paging.b0.b.C0388b) r14     // Catch: java.lang.Throwable -> L236
            java.util.List<Value> r14 = r14.f32697a     // Catch: java.lang.Throwable -> L236
            int r14 = r14.size()     // Catch: java.lang.Throwable -> L236
            int r13 = r13 + r14
            r7.f62967a = r13     // Catch: java.lang.Throwable -> L236
            if (r12 == r11) goto L29b
            r17 = 1
            int r12 = r12 + 1
            goto L283
        L29b:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L236
            r3 = 0
            r2.b(r3)
            kotlin.jvm.internal.F r2 = new kotlin.jvm.internal.F
            r2.<init>()
            androidx.paging.N$a<Key, Value> r3 = r0.f32522h
            Zj.c r11 = r3.f32592a
            r4.f20896a = r0
            r4.f20897b = r1
            r4.f20898c = r6
            r4.f20899d = r7
            r4.f20900e = r2
            r4.f20901f = r3
            r4.f20902g = r11
            r4.f20903h = r2
            r13 = 2
            r4.f20895H = r13
            java.lang.Object r12 = r11.a(r4)
            if (r12 != r5) goto L2c5
            goto L5b6
        L2c5:
            r13 = r0
            r12 = r1
            r0 = r2
            r1 = r11
            r11 = r6
            r6 = r0
        L2cb:
            androidx.paging.N<Key, Value> r2 = r3.f32593b     // Catch: java.lang.Throwable -> L30b
            int r3 = r11.f21137a     // Catch: java.lang.Throwable -> L30b
            androidx.paging.o0 r14 = r11.f21138b     // Catch: java.lang.Throwable -> L30b
            int r14 = r14.a(r12)     // Catch: java.lang.Throwable -> L30b
            int r15 = r7.f62967a     // Catch: java.lang.Throwable -> L30b
            int r14 = r14 + r15
            java.lang.Object r3 = r13.i(r2, r12, r3, r14)     // Catch: java.lang.Throwable -> L30b
            if (r3 == 0) goto L30d
            r4.f20896a = r13     // Catch: java.lang.Throwable -> L30b
            r4.f20897b = r12     // Catch: java.lang.Throwable -> L30b
            r4.f20898c = r11     // Catch: java.lang.Throwable -> L30b
            r4.f20899d = r7     // Catch: java.lang.Throwable -> L30b
            r4.f20900e = r6     // Catch: java.lang.Throwable -> L30b
            r4.f20901f = r1     // Catch: java.lang.Throwable -> L30b
            r4.f20902g = r3     // Catch: java.lang.Throwable -> L30b
            r4.f20903h = r0     // Catch: java.lang.Throwable -> L30b
            r14 = 3
            r4.f20895H = r14     // Catch: java.lang.Throwable -> L30b
            java.lang.Object r2 = r13.j(r2, r12, r4)     // Catch: java.lang.Throwable -> L30b
            if (r2 != r5) goto L2f9
            goto L5b6
        L2f9:
            r19 = r3
            r3 = r1
            r1 = r19
        L2fe:
            r2 = r13
            r13 = r11
            r11 = r12
            r12 = r2
            r2 = r1
            r1 = r3
        L304:
            r14 = r6
            r15 = r7
            r3 = 0
            goto L313
        L308:
            r3 = r1
            goto L19c
        L30b:
            r0 = move-exception
            goto L308
        L30d:
            r2 = r13
            r13 = r11
            r11 = r12
            r12 = r2
            r2 = 0
            goto L304
        L313:
            r1.b(r3)
            r0.f62969a = r2
            kotlin.jvm.internal.B r6 = new kotlin.jvm.internal.B
            r6.<init>()
        L31d:
            T r0 = r14.f62969a
            if (r0 == 0) goto L5e3
            androidx.paging.b0$a r0 = r12.g(r11, r0)
            java.lang.String r1 = android.os.Build.ID
            if (r1 == 0) goto L332
            r1 = 3
            boolean r2 = android.util.Log.isLoggable(r10, r1)
            if (r2 == 0) goto L332
            r1 = 1
            goto L333
        L332:
            r1 = 0
        L333:
            androidx.paging.b0<Key, Value> r2 = r12.f32516b
            if (r1 == 0) goto L35a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Start "
            r1.<init>(r3)
            r1.append(r11)
            java.lang.String r3 = " with loadKey "
            r1.append(r3)
            T r3 = r14.f62969a
            r1.append(r3)
            java.lang.String r3 = " on "
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            kotlin.jvm.internal.l.g(r1, r9)
        L35a:
            r4.f20896a = r12
            r4.f20897b = r11
            r4.f20898c = r13
            r4.f20899d = r15
            r4.f20900e = r14
            r4.f20901f = r6
            r4.f20902g = r0
            r3 = 0
            r4.f20903h = r3
            r4.f20904j = r3
            r1 = 4
            r4.f20895H = r1
            java.lang.Object r2 = r2.d(r0, r4)
            if (r2 != r5) goto L378
            goto L5b6
        L378:
            r7 = r14
            r14 = r11
            r11 = r7
            r7 = r15
            r15 = r12
            r12 = r7
            r7 = r6
            goto L17b
        L381:
            r3 = r2
            androidx.paging.b0$b r3 = (androidx.paging.b0.b) r3
            boolean r0 = r3 instanceof androidx.paging.b0.b.C0388b
            if (r0 == 0) goto L480
            int[] r0 = androidx.paging.H.a.f32525a
            int r1 = r14.ordinal()
            r0 = r0[r1]
            r1 = 2
            if (r0 == r1) goto L3a2
            r1 = 3
            if (r0 != r1) goto L39c
            r0 = r3
            androidx.paging.b0$b$b r0 = (androidx.paging.b0.b.C0388b) r0
            Key r0 = r0.f32699c
            goto L3a7
        L39c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r8)
            throw r0
        L3a2:
            r0 = r3
            androidx.paging.b0$b$b r0 = (androidx.paging.b0.b.C0388b) r0
            Key r0 = r0.f32698b
        L3a7:
            androidx.paging.b0<Key, Value> r1 = r15.f32516b
            r1.getClass()
            T r1 = r11.f62969a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L44c
            androidx.paging.N$a<Key, Value> r1 = r15.f32522h
            Zj.c r0 = r1.f32592a
            r4.f20896a = r15
            r4.f20897b = r14
            r4.f20898c = r13
            r4.f20899d = r12
            r4.f20900e = r11
            r4.f20901f = r7
            r4.f20902g = r6
            r4.f20903h = r3
            r4.f20904j = r1
            r4.f20905k = r0
            r2 = 5
            r4.f20895H = r2
            java.lang.Object r2 = r0.a(r4)
            if (r2 != r5) goto L155
            goto L5b6
        L3d7:
            androidx.paging.N<Key, Value> r0 = r0.f32593b     // Catch: java.lang.Throwable -> L446
            int r2 = r13.f21137a     // Catch: java.lang.Throwable -> L446
            r20 = r4
            r4 = r3
            androidx.paging.b0$b$b r4 = (androidx.paging.b0.b.C0388b) r4     // Catch: java.lang.Throwable -> L446
            boolean r0 = r0.e(r2, r14, r4)     // Catch: java.lang.Throwable -> L446
            r2 = 0
            r1.b(r2)
            if (r0 != 0) goto L403
            java.lang.String r0 = android.os.Build.ID
            if (r0 == 0) goto L5e3
            r13 = 2
            boolean r0 = android.util.Log.isLoggable(r10, r13)
            if (r0 == 0) goto L5e3
            T r0 = r11.f62969a
            r15.getClass()
            java.lang.String r0 = h(r14, r0, r2)
            kotlin.jvm.internal.l.g(r0, r9)
            goto L5e3
        L403:
            java.lang.String r0 = android.os.Build.ID
            if (r0 == 0) goto L41b
            r0 = 3
            boolean r1 = android.util.Log.isLoggable(r10, r0)
            if (r1 == 0) goto L41c
            T r1 = r11.f62969a
            r15.getClass()
            java.lang.String r1 = h(r14, r1, r3)
            kotlin.jvm.internal.l.g(r1, r9)
            goto L41c
        L41b:
            r0 = 3
        L41c:
            int r1 = r12.f62967a
            r2 = r3
            androidx.paging.b0$b$b r2 = (androidx.paging.b0.b.C0388b) r2
            java.util.List<Value> r4 = r2.f32697a
            int r4 = r4.size()
            int r4 = r4 + r1
            r12.f62967a = r4
            T4.D r1 = T4.D.PREPEND
            if (r14 != r1) goto L435
            Key r1 = r2.f32698b
            if (r1 == 0) goto L433
            goto L435
        L433:
            r2 = 1
            goto L43e
        L435:
            T4.D r1 = T4.D.APPEND
            if (r14 != r1) goto L441
            Key r1 = r2.f32699c
            if (r1 != 0) goto L441
            goto L433
        L43e:
            r7.f62965a = r2
            goto L442
        L441:
            r2 = 1
        L442:
            r4 = r20
            goto L4d2
        L446:
            r0 = move-exception
            r3 = 0
            r1.b(r3)
            throw r0
        L44c:
            T4.D r0 = T4.D.PREPEND
            if (r14 != r0) goto L453
            java.lang.String r0 = "prevKey"
            goto L455
        L453:
            java.lang.String r0 = "nextKey"
        L455:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "The same value, "
            r1.<init>(r2)
            T r2 = r11.f62969a
            r1.append(r2)
            java.lang.String r2 = ", was passed as the "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = " in two\n                            | sequential Pages loaded from a PagingSource. Re-using load keys in\n                            | PagingSource is often an error, and must be explicitly enabled by\n                            | overriding PagingSource.keyReuseSupported.\n                            "
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r0 = Gj.s.m(r0)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L480:
            r0 = 3
            r2 = 1
            boolean r1 = r3 instanceof androidx.paging.b0.b.a
            if (r1 == 0) goto L4d2
            java.lang.String r0 = android.os.Build.ID
            if (r0 == 0) goto L49d
            r1 = 2
            boolean r0 = android.util.Log.isLoggable(r10, r1)
            if (r0 == 0) goto L49d
            T r0 = r11.f62969a
            r15.getClass()
            java.lang.String r0 = h(r14, r0, r3)
            kotlin.jvm.internal.l.g(r0, r9)
        L49d:
            androidx.paging.N$a<Key, Value> r1 = r15.f32522h
            Zj.c r0 = r1.f32592a
            r4.f20896a = r15
            r4.f20897b = r14
            r4.f20898c = r13
            r4.f20899d = r3
            r4.f20900e = r1
            r4.f20901f = r0
            r2 = 0
            r4.f20902g = r2
            r2 = 6
            r4.f20895H = r2
            java.lang.Object r2 = r0.a(r4)
            if (r2 != r5) goto L12d
            goto L5b6
        L4bb:
            androidx.paging.N<Key, Value> r0 = r1.f32593b     // Catch: java.lang.Throwable -> L4cc
            androidx.paging.b0$b$a r3 = (androidx.paging.b0.b.a) r3     // Catch: java.lang.Throwable -> L4cc
            r3.getClass()     // Catch: java.lang.Throwable -> L4cc
            java.lang.String r0 = "error"
            r3 = 0
            kotlin.jvm.internal.l.g(r3, r0)     // Catch: java.lang.Throwable -> L4cc
            throw r3     // Catch: java.lang.Throwable -> L4cc
        L4c9:
            r1 = r2
            goto L11b
        L4cc:
            r0 = move-exception
            goto L4c9
        L4ce:
            r1.b(r3)
            throw r0
        L4d2:
            int[] r1 = androidx.paging.H.a.f32525a
            int r16 = r14.ordinal()
            r1 = r1[r16]
            r0 = 2
            if (r1 != r0) goto L4e0
            T4.D r1 = T4.D.APPEND
            goto L4e2
        L4e0:
            T4.D r1 = T4.D.PREPEND
        L4e2:
            androidx.paging.N$a<Key, Value> r0 = r15.f32522h
            Zj.c r2 = r0.f32592a
            r4.f20896a = r15
            r4.f20897b = r14
            r4.f20898c = r13
            r4.f20899d = r12
            r4.f20900e = r11
            r4.f20901f = r7
            r4.f20902g = r6
            r4.f20903h = r3
            r4.f20904j = r1
            r4.f20905k = r0
            r4.l = r2
            r20 = r0
            r0 = 8
            r4.f20895H = r0
            java.lang.Object r0 = r2.a(r4)
            if (r0 != r5) goto L50a
            goto L5b6
        L50a:
            r0 = r14
            r14 = r13
            r13 = r12
            r12 = r11
            r11 = r7
            r7 = r6
            r6 = r3
            r3 = r1
            r1 = r20
        L514:
            androidx.paging.N<Key, Value> r1 = r1.f32593b     // Catch: java.lang.Throwable -> L558
            r18 = r9
            androidx.paging.o0 r9 = r14.f21138b     // Catch: java.lang.Throwable -> L558
            androidx.paging.C$a r3 = r1.c(r3, r9)     // Catch: java.lang.Throwable -> L558
            if (r3 == 0) goto L55c
            r1.b(r3)     // Catch: java.lang.Throwable -> L558
            Pj.c r9 = r15.f32521g     // Catch: java.lang.Throwable -> L558
            r4.f20896a = r15     // Catch: java.lang.Throwable -> L558
            r4.f20897b = r0     // Catch: java.lang.Throwable -> L558
            r4.f20898c = r14     // Catch: java.lang.Throwable -> L558
            r4.f20899d = r13     // Catch: java.lang.Throwable -> L558
            r4.f20900e = r12     // Catch: java.lang.Throwable -> L558
            r4.f20901f = r11     // Catch: java.lang.Throwable -> L558
            r4.f20902g = r7     // Catch: java.lang.Throwable -> L558
            r4.f20903h = r6     // Catch: java.lang.Throwable -> L558
            r4.f20904j = r2     // Catch: java.lang.Throwable -> L558
            r4.f20905k = r1     // Catch: java.lang.Throwable -> L558
            r20 = r1
            r1 = 0
            r4.l = r1     // Catch: java.lang.Throwable -> L558
            r1 = 9
            r4.f20895H = r1     // Catch: java.lang.Throwable -> L558
            java.lang.Object r1 = r9.I(r3, r4)     // Catch: java.lang.Throwable -> L558
            if (r1 != r5) goto L54a
            goto L5b6
        L54a:
            r1 = r2
            r3 = r6
            r6 = r7
            r7 = r15
            r15 = r0
            r0 = r20
        L551:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lc3
            r2 = r1
            r1 = r0
            r0 = r15
            r15 = r7
            goto L560
        L558:
            r0 = move-exception
            r1 = r2
            goto Lc4
        L55c:
            r20 = r1
            r3 = r6
            r6 = r7
        L560:
            int r7 = r14.f21137a     // Catch: java.lang.Throwable -> L558
            androidx.paging.o0 r9 = r14.f21138b     // Catch: java.lang.Throwable -> L558
            int r9 = r9.a(r0)     // Catch: java.lang.Throwable -> L558
            r20 = r9
            int r9 = r13.f62967a     // Catch: java.lang.Throwable -> L558
            int r9 = r20 + r9
            java.lang.Object r7 = r15.i(r1, r0, r7, r9)     // Catch: java.lang.Throwable -> L558
            androidx.paging.B r9 = r1.l
            r12.f62969a = r7     // Catch: java.lang.Throwable -> L558
            if (r7 != 0) goto L58c
            androidx.paging.x r7 = r9.a(r0)     // Catch: java.lang.Throwable -> L558
            boolean r7 = r7 instanceof androidx.paging.AbstractC2950x.a     // Catch: java.lang.Throwable -> L558
            if (r7 != 0) goto L58c
            boolean r7 = r11.f62965a     // Catch: java.lang.Throwable -> L558
            if (r7 == 0) goto L587
            androidx.paging.x$c r7 = androidx.paging.AbstractC2950x.c.f32876b     // Catch: java.lang.Throwable -> L558
            goto L589
        L587:
            androidx.paging.x$c r7 = androidx.paging.AbstractC2950x.c.f32877c     // Catch: java.lang.Throwable -> L558
        L589:
            r9.b(r0, r7)     // Catch: java.lang.Throwable -> L558
        L58c:
            r7 = r3
            androidx.paging.b0$b$b r7 = (androidx.paging.b0.b.C0388b) r7     // Catch: java.lang.Throwable -> L558
            androidx.paging.C$b r1 = r1.f(r0, r7)     // Catch: java.lang.Throwable -> L558
            Pj.c r7 = r15.f32521g     // Catch: java.lang.Throwable -> L558
            r4.f20896a = r15     // Catch: java.lang.Throwable -> L558
            r4.f20897b = r0     // Catch: java.lang.Throwable -> L558
            r4.f20898c = r14     // Catch: java.lang.Throwable -> L558
            r4.f20899d = r13     // Catch: java.lang.Throwable -> L558
            r4.f20900e = r12     // Catch: java.lang.Throwable -> L558
            r4.f20901f = r11     // Catch: java.lang.Throwable -> L558
            r4.f20902g = r6     // Catch: java.lang.Throwable -> L558
            r4.f20903h = r3     // Catch: java.lang.Throwable -> L558
            r4.f20904j = r2     // Catch: java.lang.Throwable -> L558
            r9 = 0
            r4.f20905k = r9     // Catch: java.lang.Throwable -> L558
            r4.l = r9     // Catch: java.lang.Throwable -> L558
            r9 = 10
            r4.f20895H = r9     // Catch: java.lang.Throwable -> L558
            java.lang.Object r1 = r7.I(r1, r4)     // Catch: java.lang.Throwable -> L558
            if (r1 != r5) goto L5b7
        L5b6:
            return r5
        L5b7:
            r1 = r2
            r2 = r13
            r13 = r14
            r14 = r12
            r12 = r15
            r15 = r0
            r0 = r3
        L5be:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lc3
            r3 = 0
            r1.b(r3)
            boolean r1 = r6 instanceof androidx.paging.b0.a.b
            if (r1 == 0) goto L5cd
            r1 = r0
            androidx.paging.b0$b$b r1 = (androidx.paging.b0.b.C0388b) r1
            Key r1 = r1.f32698b
        L5cd:
            boolean r1 = r6 instanceof androidx.paging.b0.a.C0387a
            if (r1 == 0) goto L5d5
            androidx.paging.b0$b$b r0 = (androidx.paging.b0.b.C0388b) r0
            Key r0 = r0.f32699c
        L5d5:
            r12.getClass()
            r6 = r11
            r11 = r15
            r9 = r18
            r15 = r2
            goto L31d
        L5df:
            r1.b(r3)
            throw r0
        L5e3:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L5e6:
            r3.b(r2)
            throw r0
        L5ea:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L236
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L236
            throw r0     // Catch: java.lang.Throwable -> L236
        L5f0:
            r2.b(r3)
            throw r0
        L5f4:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r8)
            throw r0
    }

    public static final java.lang.Object c(androidx.paging.H r2, T4.D r3, androidx.paging.o0 r4, androidx.paging.J r5) {
            r2.getClass()
            int[] r0 = androidx.paging.H.a.f32525a
            int r1 = r3.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 != r1) goto L1a
            java.lang.Object r2 = r2.f(r5)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L17
            return r2
        L17:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1a:
            if (r4 == 0) goto L50
            androidx.paging.m r2 = r2.f32519e
            r2.getClass()
            T4.D r5 = T4.D.PREPEND
            if (r3 == r5) goto L42
            T4.D r5 = T4.D.APPEND
            if (r3 != r5) goto L2a
            goto L42
        L2a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "invalid load type for reset: "
            r2.<init>(r4)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L42:
            androidx.paging.n r5 = new androidx.paging.n
            r5.<init>(r3, r4)
            androidx.paging.m$b r2 = r2.f32813a
            r3 = 0
            r2.a(r3, r5)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L50:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint"
            r2.<init>(r3)
            throw r2
    }

    public static final void d(androidx.paging.H r3, Nj.G r4) {
            T4.b0 r0 = r3.f32517c
            androidx.paging.L r0 = new androidx.paging.L
            r1 = 0
            r0.<init>(r3, r1)
            r2 = 3
            Nj.C1699g.c(r4, r1, r1, r0, r2)
            androidx.paging.M r0 = new androidx.paging.M
            r0.<init>(r3, r1)
            Nj.C1699g.c(r4, r1, r1, r0, r2)
            return
    }

    public static java.lang.String h(T4.D r2, java.lang.Object r3, androidx.paging.b0.b r4) {
            java.lang.String r0 = "End "
            if (r4 != 0) goto L1e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r0)
            r4.append(r2)
            java.lang.String r2 = " with loadkey "
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = ". Load CANCELLED."
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            return r2
        L1e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r2 = " with loadKey "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r2 = ". Returned "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = r1.toString()
            return r2
    }

    public final java.lang.Object e(p150gi.c r5) {
            r4 = this;
            boolean r0 = r5 instanceof T4.P
            if (r0 == 0) goto L13
            r0 = r5
            T4.P r0 = (T4.P) r0
            int r1 = r0.f20887f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f20887f = r1
            goto L18
        L13:
            T4.P r0 = new T4.P
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f20885d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f20887f
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            Zj.c r4 = r0.f20884c
            androidx.paging.N$a r1 = r0.f20883b
            androidx.paging.H r0 = r0.f20882a
            p020ai.r.b(r5)
            r2 = r4
            r4 = r0
            goto L4e
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            p020ai.r.b(r5)
            androidx.paging.N$a<Key, Value> r5 = r4.f32522h
            Zj.c r2 = r5.f32592a
            r0.f20882a = r4
            r0.f20883b = r5
            r0.f20884c = r2
            r0.f20887f = r3
            java.lang.Object r0 = r2.a(r0)
            if (r0 != r1) goto L4d
            return r1
        L4d:
            r1 = r5
        L4e:
            r5 = 0
            androidx.paging.N<Key, Value> r0 = r1.f32593b     // Catch: java.lang.Throwable -> L5f
            androidx.paging.m r4 = r4.f32519e     // Catch: java.lang.Throwable -> L5f
            androidx.paging.m$b r4 = r4.f32813a     // Catch: java.lang.Throwable -> L5f
            androidx.paging.o0$a r4 = r4.f32818c     // Catch: java.lang.Throwable -> L5f
            androidx.paging.d0 r4 = r0.a(r4)     // Catch: java.lang.Throwable -> L5f
            r2.b(r5)
            return r4
        L5f:
            r4 = move-exception
            r2.b(r5)
            throw r4
    }

    public final java.lang.Object f(p150gi.c r15) {
            r14 = this;
            boolean r0 = r15 instanceof T4.Q
            if (r0 == 0) goto L13
            r0 = r15
            T4.Q r0 = (T4.Q) r0
            int r1 = r0.f20894g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f20894g = r1
            goto L18
        L13:
            T4.Q r0 = new T4.Q
            r0.<init>(r14, r15)
        L18:
            java.lang.Object r15 = r0.f20892e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f20894g
            r3 = 3
            r4 = 2
            java.lang.String r5 = "message"
            java.lang.String r6 = "Paging"
            r7 = 1
            r8 = 0
            r9 = 0
            switch(r2) {
                case 0: goto Ldc;
                case 1: goto Lcc;
                case 2: goto Lbf;
                case 3: goto Lb7;
                case 4: goto La6;
                case 5: goto L95;
                case 6: goto L83;
                case 7: goto L53;
                case 8: goto L44;
                case 9: goto L32;
                default: goto L2a;
            }
        L2a:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L32:
            androidx.paging.H r14 = r0.f20888a
            Zj.a r14 = (Zj.a) r14
            p020ai.r.b(r15)     // Catch: java.lang.Throwable -> L41
            kotlin.Unit r15 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L41
            r14.b(r9)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L41:
            r15 = move-exception
            goto L257
        L44:
            Zj.c r14 = r0.f20891d
            java.lang.Object r1 = r0.f20890c
            androidx.paging.N$a r1 = (androidx.paging.N.a) r1
            java.lang.Object r0 = r0.f20889b
            androidx.paging.b0$b r0 = (androidx.paging.b0.b) r0
            p020ai.r.b(r15)
            goto L24a
        L53:
            Zj.c r14 = r0.f20891d
            java.lang.Object r1 = r0.f20890c
            androidx.paging.N$a r1 = (androidx.paging.N.a) r1
            java.lang.Object r2 = r0.f20889b
            androidx.paging.b0$b r2 = (androidx.paging.b0.b) r2
            androidx.paging.H r0 = r0.f20888a
            p020ai.r.b(r15)
            androidx.paging.N<Key, Value> r15 = r1.f32593b     // Catch: java.lang.Throwable -> L7e
            androidx.paging.m r0 = r0.f32519e     // Catch: java.lang.Throwable -> L7e
            androidx.paging.m$b r0 = r0.f32813a     // Catch: java.lang.Throwable -> L7e
            androidx.paging.o0$a r0 = r0.f32818c     // Catch: java.lang.Throwable -> L7e
            r15.a(r0)     // Catch: java.lang.Throwable -> L7e
            r14.b(r9)
            androidx.paging.b0$b$b r2 = (androidx.paging.b0.b.C0388b) r2
            Key r14 = r2.f32698b
            r14.getClass()
            Key r14 = r2.f32699c
            r14.getClass()
            goto L25b
        L7e:
            r15 = move-exception
            r14.b(r9)
            throw r15
        L83:
            java.lang.Object r14 = r0.f20890c
            Zj.a r14 = (Zj.a) r14
            java.lang.Object r1 = r0.f20889b
            androidx.paging.b0$b r1 = (androidx.paging.b0.b) r1
            androidx.paging.H r0 = r0.f20888a
            p020ai.r.b(r15)     // Catch: java.lang.Throwable -> L92
            goto L1f1
        L92:
            r15 = move-exception
            goto L1f8
        L95:
            Zj.c r14 = r0.f20891d
            java.lang.Object r2 = r0.f20890c
            androidx.paging.N$a r2 = (androidx.paging.N.a) r2
            java.lang.Object r3 = r0.f20889b
            androidx.paging.b0$b r3 = (androidx.paging.b0.b) r3
            androidx.paging.H r4 = r0.f20888a
            p020ai.r.b(r15)
            goto L1d1
        La6:
            Zj.c r14 = r0.f20891d
            java.lang.Object r2 = r0.f20890c
            androidx.paging.N$a r2 = (androidx.paging.N.a) r2
            java.lang.Object r7 = r0.f20889b
            androidx.paging.b0$b r7 = (androidx.paging.b0.b) r7
            androidx.paging.H r10 = r0.f20888a
            p020ai.r.b(r15)
            goto L170
        Lb7:
            androidx.paging.H r14 = r0.f20888a
            p020ai.r.b(r15)
            r10 = r14
            goto L150
        Lbf:
            java.lang.Object r14 = r0.f20889b
            Zj.a r14 = (Zj.a) r14
            androidx.paging.H r2 = r0.f20888a
            p020ai.r.b(r15)     // Catch: java.lang.Throwable -> Lc9
            goto L109
        Lc9:
            r15 = move-exception
            goto L264
        Lcc:
            java.lang.Object r14 = r0.f20890c
            Zj.a r14 = (Zj.a) r14
            java.lang.Object r2 = r0.f20889b
            androidx.paging.N$a r2 = (androidx.paging.N.a) r2
            androidx.paging.H r10 = r0.f20888a
            p020ai.r.b(r15)
            r15 = r14
            r14 = r10
            goto Lf3
        Ldc:
            p020ai.r.b(r15)
            androidx.paging.N$a<Key, Value> r2 = r14.f32522h
            Zj.c r15 = r2.f32592a
            r0.f20888a = r14
            r0.f20889b = r2
            r0.f20890c = r15
            r0.f20894g = r7
            java.lang.Object r10 = r15.a(r0)
            if (r10 != r1) goto Lf3
            goto L246
        Lf3:
            androidx.paging.N<Key, Value> r2 = r2.f32593b     // Catch: java.lang.Throwable -> L262
            T4.D r10 = T4.D.REFRESH     // Catch: java.lang.Throwable -> L262
            r0.f20888a = r14     // Catch: java.lang.Throwable -> L262
            r0.f20889b = r15     // Catch: java.lang.Throwable -> L262
            r0.f20890c = r9     // Catch: java.lang.Throwable -> L262
            r0.f20894g = r4     // Catch: java.lang.Throwable -> L262
            java.lang.Object r2 = r14.j(r2, r10, r0)     // Catch: java.lang.Throwable -> L262
            if (r2 != r1) goto L107
            goto L246
        L107:
            r2 = r14
            r14 = r15
        L109:
            kotlin.Unit r15 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lc9
            r14.b(r9)
            T4.D r14 = T4.D.REFRESH
            Key r15 = r2.f32515a
            androidx.paging.b0$a r14 = r2.g(r14, r15)
            java.lang.String r15 = android.os.Build.ID
            if (r15 == 0) goto L121
            boolean r15 = android.util.Log.isLoggable(r6, r3)
            if (r15 == 0) goto L121
            goto L122
        L121:
            r7 = r8
        L122:
            androidx.paging.b0<Key, Value> r15 = r2.f32516b
            if (r7 == 0) goto L141
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r10 = "Start REFRESH with loadKey "
            r7.<init>(r10)
            Key r10 = r2.f32515a
            r7.append(r10)
            java.lang.String r10 = " on "
            r7.append(r10)
            r7.append(r15)
            java.lang.String r7 = r7.toString()
            kotlin.jvm.internal.l.g(r7, r5)
        L141:
            r0.f20888a = r2
            r0.f20889b = r9
            r0.f20894g = r3
            java.lang.Object r15 = r15.d(r14, r0)
            if (r15 != r1) goto L14f
            goto L246
        L14f:
            r10 = r2
        L150:
            r14 = r15
            androidx.paging.b0$b r14 = (androidx.paging.b0.b) r14
            boolean r15 = r14 instanceof androidx.paging.b0.b.C0388b
            if (r15 == 0) goto L217
            androidx.paging.N$a<Key, Value> r2 = r10.f32522h
            Zj.c r15 = r2.f32592a
            r0.f20888a = r10
            r0.f20889b = r14
            r0.f20890c = r2
            r0.f20891d = r15
            r7 = 4
            r0.f20894g = r7
            java.lang.Object r7 = r15.a(r0)
            if (r7 != r1) goto L16e
            goto L246
        L16e:
            r7 = r14
            r14 = r15
        L170:
            androidx.paging.N<Key, Value> r15 = r2.f32593b     // Catch: java.lang.Throwable -> L191
            T4.D r2 = T4.D.REFRESH     // Catch: java.lang.Throwable -> L191
            r11 = r7
            androidx.paging.b0$b$b r11 = (androidx.paging.b0.b.C0388b) r11     // Catch: java.lang.Throwable -> L191
            boolean r8 = r15.e(r8, r2, r11)     // Catch: java.lang.Throwable -> L191
            androidx.paging.B r15 = r15.l
            androidx.paging.x$c r11 = androidx.paging.AbstractC2950x.c.f32877c     // Catch: java.lang.Throwable -> L191
            r15.b(r2, r11)     // Catch: java.lang.Throwable -> L191
            r11 = r7
            androidx.paging.b0$b$b r11 = (androidx.paging.b0.b.C0388b) r11     // Catch: java.lang.Throwable -> L191
            Key r11 = r11.f32698b     // Catch: java.lang.Throwable -> L191
            androidx.paging.x$c r12 = androidx.paging.AbstractC2950x.c.f32876b
            if (r11 != 0) goto L194
            T4.D r11 = T4.D.PREPEND     // Catch: java.lang.Throwable -> L191
            r15.b(r11, r12)     // Catch: java.lang.Throwable -> L191
            goto L194
        L191:
            r15 = move-exception
            goto L213
        L194:
            r11 = r7
            androidx.paging.b0$b$b r11 = (androidx.paging.b0.b.C0388b) r11     // Catch: java.lang.Throwable -> L191
            Key r11 = r11.f32699c     // Catch: java.lang.Throwable -> L191
            if (r11 != 0) goto L1a0
            T4.D r11 = T4.D.APPEND     // Catch: java.lang.Throwable -> L191
            r15.b(r11, r12)     // Catch: java.lang.Throwable -> L191
        L1a0:
            r14.b(r9)
            if (r8 == 0) goto L1fc
            java.lang.String r14 = android.os.Build.ID
            if (r14 == 0) goto L1b8
            boolean r14 = android.util.Log.isLoggable(r6, r3)
            if (r14 == 0) goto L1b8
            Key r14 = r10.f32515a
            java.lang.String r14 = h(r2, r14, r7)
            kotlin.jvm.internal.l.g(r14, r5)
        L1b8:
            androidx.paging.N$a<Key, Value> r2 = r10.f32522h
            Zj.c r14 = r2.f32592a
            r0.f20888a = r10
            r0.f20889b = r7
            r0.f20890c = r2
            r0.f20891d = r14
            r15 = 5
            r0.f20894g = r15
            java.lang.Object r15 = r14.a(r0)
            if (r15 != r1) goto L1cf
            goto L246
        L1cf:
            r3 = r7
            r4 = r10
        L1d1:
            androidx.paging.N<Key, Value> r15 = r2.f32593b     // Catch: java.lang.Throwable -> L92
            Pj.c r2 = r4.f32521g     // Catch: java.lang.Throwable -> L92
            r5 = r3
            androidx.paging.b0$b$b r5 = (androidx.paging.b0.b.C0388b) r5     // Catch: java.lang.Throwable -> L92
            T4.D r6 = T4.D.REFRESH     // Catch: java.lang.Throwable -> L92
            androidx.paging.C$b r15 = r15.f(r6, r5)     // Catch: java.lang.Throwable -> L92
            r0.f20888a = r4     // Catch: java.lang.Throwable -> L92
            r0.f20889b = r3     // Catch: java.lang.Throwable -> L92
            r0.f20890c = r14     // Catch: java.lang.Throwable -> L92
            r0.f20891d = r9     // Catch: java.lang.Throwable -> L92
            r3 = 6
            r0.f20894g = r3     // Catch: java.lang.Throwable -> L92
            java.lang.Object r15 = r2.I(r15, r0)     // Catch: java.lang.Throwable -> L92
            if (r15 != r1) goto L1f0
            goto L246
        L1f0:
            r0 = r4
        L1f1:
            kotlin.Unit r15 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L92
            r14.b(r9)
            r10 = r0
            goto L20f
        L1f8:
            r14.b(r9)
            throw r15
        L1fc:
            java.lang.String r14 = android.os.Build.ID
            if (r14 == 0) goto L20f
            boolean r14 = android.util.Log.isLoggable(r6, r4)
            if (r14 == 0) goto L20f
            Key r14 = r10.f32515a
            java.lang.String r14 = h(r2, r14, r9)
            kotlin.jvm.internal.l.g(r14, r5)
        L20f:
            r10.getClass()
            goto L25b
        L213:
            r14.b(r9)
            throw r15
        L217:
            boolean r15 = r14 instanceof androidx.paging.b0.b.a
            if (r15 == 0) goto L25b
            java.lang.String r15 = android.os.Build.ID
            if (r15 == 0) goto L230
            boolean r15 = android.util.Log.isLoggable(r6, r4)
            if (r15 == 0) goto L230
            T4.D r15 = T4.D.REFRESH
            Key r2 = r10.f32515a
            java.lang.String r15 = h(r15, r2, r14)
            kotlin.jvm.internal.l.g(r15, r5)
        L230:
            androidx.paging.N$a<Key, Value> r15 = r10.f32522h
            Zj.c r2 = r15.f32592a
            r0.f20888a = r10
            r0.f20889b = r14
            r0.f20890c = r15
            r0.f20891d = r2
            r3 = 8
            r0.f20894g = r3
            java.lang.Object r0 = r2.a(r0)
            if (r0 != r1) goto L247
        L246:
            return r1
        L247:
            r0 = r14
            r1 = r15
            r14 = r2
        L24a:
            androidx.paging.N<Key, Value> r15 = r1.f32593b     // Catch: java.lang.Throwable -> L41
            androidx.paging.b0$b$a r0 = (androidx.paging.b0.b.a) r0     // Catch: java.lang.Throwable -> L41
            r0.getClass()     // Catch: java.lang.Throwable -> L41
            java.lang.String r15 = "error"
            kotlin.jvm.internal.l.g(r9, r15)     // Catch: java.lang.Throwable -> L41
            throw r9     // Catch: java.lang.Throwable -> L41
        L257:
            r14.b(r9)
            throw r15
        L25b:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L25e:
            r13 = r15
            r15 = r14
            r14 = r13
            goto L264
        L262:
            r14 = move-exception
            goto L25e
        L264:
            r14.b(r9)
            throw r15
    }

    public final androidx.paging.b0.a<Key> g(T4.D r3, Key r4) {
            r2 = this;
            T4.D r0 = T4.D.REFRESH
            T4.b0 r2 = r2.f32517c
            if (r3 != r0) goto L9
            int r0 = r2.f20935d
            goto Lb
        L9:
            int r0 = r2.f20932a
        Lb:
            java.lang.String r1 = "loadType"
            kotlin.jvm.internal.l.g(r3, r1)
            int[] r1 = androidx.paging.c0.f32704a
            int r3 = r3.ordinal()
            r3 = r1[r3]
            r1 = 1
            boolean r2 = r2.f20934c
            if (r3 == r1) goto L49
            r1 = 2
            if (r3 == r1) goto L39
            r1 = 3
            if (r3 != r1) goto L33
            if (r4 == 0) goto L2b
            androidx.paging.b0$a$a r3 = new androidx.paging.b0$a$a
            r3.<init>(r0, r4, r2)
            return r3
        L2b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "key cannot be null for append"
            r2.<init>(r3)
            throw r2
        L33:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L39:
            if (r4 == 0) goto L41
            androidx.paging.b0$a$b r3 = new androidx.paging.b0$a$b
            r3.<init>(r0, r4, r2)
            return r3
        L41:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "key cannot be null for prepend"
            r2.<init>(r3)
            throw r2
        L49:
            androidx.paging.b0$a$c r3 = new androidx.paging.b0$a$c
            r3.<init>(r0, r4, r2)
            return r3
    }

    public final Key i(androidx.paging.N<Key, Value> r3, T4.D r4, int r5, int r6) {
            r2 = this;
            r3.getClass()
            int[] r0 = androidx.paging.N.b.f32594a
            int r1 = r4.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L4d
            r1 = 2
            if (r0 == r1) goto L1d
            r1 = 3
            if (r0 != r1) goto L17
            int r0 = r3.f32588h
            goto L1f
        L17:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L1d:
            int r0 = r3.f32587g
        L1f:
            if (r5 == r0) goto L22
            goto L33
        L22:
            androidx.paging.B r5 = r3.l
            androidx.paging.x r5 = r5.a(r4)
            boolean r5 = r5 instanceof androidx.paging.AbstractC2950x.a
            if (r5 == 0) goto L2d
            goto L33
        L2d:
            T4.b0 r2 = r2.f32517c
            int r2 = r2.f20933b
            if (r6 < r2) goto L35
        L33:
            r2 = 0
            return r2
        L35:
            T4.D r2 = T4.D.PREPEND
            java.util.ArrayList r3 = r3.f32583c
            if (r4 != r2) goto L44
            java.lang.Object r2 = p042bi.v.b0(r3)
            androidx.paging.b0$b$b r2 = (androidx.paging.b0.b.C0388b) r2
            Key r2 = r2.f32698b
            return r2
        L44:
            java.lang.Object r2 = p042bi.v.l0(r3)
            androidx.paging.b0$b$b r2 = (androidx.paging.b0.b.C0388b) r2
            Key r2 = r2.f32699c
            return r2
        L4d:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Cannot get loadId for loadType: REFRESH"
            r2.<init>(r3)
            throw r2
    }

    public final java.lang.Object j(androidx.paging.N r3, T4.D r4, p150gi.c r5) {
            r2 = this;
            androidx.paging.B r0 = r3.l
            androidx.paging.x r0 = r0.a(r4)
            androidx.paging.x$b r1 = androidx.paging.AbstractC2950x.b.f32875b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2b
            androidx.paging.B r3 = r3.l
            r3.b(r4, r1)
            Pj.c r2 = r2.f32521g
            androidx.paging.C$c r4 = new androidx.paging.C$c
            androidx.paging.y r3 = r3.d()
            r0 = 0
            r4.<init>(r3, r0)
            java.lang.Object r2 = r2.I(r4, r5)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L28
            return r2
        L28:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L2b:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
