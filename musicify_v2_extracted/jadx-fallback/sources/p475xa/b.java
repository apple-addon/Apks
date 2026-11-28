package p475xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends androidx.paging.e0<com.apple.android.music.mediaapi.models.MediaEntity> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f83691j = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f83692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.Map<java.lang.String, java.lang.String> f83693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> f83694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p413u3.a f83695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f83696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.Set<java.lang.Integer> f83697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile java.lang.String f83698i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.lang.Exception {
    }

    /* JADX INFO: renamed from: xa.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0887b extends java.lang.Exception {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.room.datasource.PathRoomPositionalDataSource$loadRange$1", f = "PathRoomPositionalDataSource.kt", l = {81}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f83699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f83700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p475xa.b f83701c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f83702d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.e0.d f83703e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.e0.c<com.apple.android.music.mediaapi.models.MediaEntity> f83704f;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.room.datasource.PathRoomPositionalDataSource$loadRange$1$1", f = "PathRoomPositionalDataSource.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super java.lang.Integer>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p475xa.b f83705a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ androidx.paging.e0.c<com.apple.android.music.mediaapi.models.MediaEntity> f83706b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f83707c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ androidx.paging.e0.d f83708d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f83709e;

            public a(p475xa.b r1, androidx.paging.e0.c<com.apple.android.music.mediaapi.models.MediaEntity> r2, int r3, androidx.paging.e0.d r4, java.lang.String r5, kotlin.coroutines.Continuation<? super xa.b.c.a> r6) {
                    r0 = this;
                    r0.f83705a = r1
                    r0.f83706b = r2
                    r0.f83707c = r3
                    r0.f83708d = r4
                    r0.f83709e = r5
                    r1 = 1
                    r0.<init>(r1, r6)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r8) {
                    r7 = this;
                    xa.b$c$a r0 = new xa.b$c$a
                    androidx.paging.e0$d r4 = r7.f83708d
                    java.lang.String r5 = r7.f83709e
                    xa.b r1 = r7.f83705a
                    androidx.paging.e0$c<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r7.f83706b
                    int r3 = r7.f83707c
                    r6 = r8
                    r0.<init>(r1, r2, r3, r4, r5, r6)
                    return r0
            }

            @Override // p308oi.l
            public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super java.lang.Integer> r1) {
                    r0 = this;
                    kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                    kotlin.coroutines.Continuation r0 = r0.create(r1)
                    xa.b$c$a r0 = (xa.b.c.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                    r6 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r7)
                    java.lang.Integer r7 = new java.lang.Integer
                    int r0 = r6.f83707c
                    r7.<init>(r0)
                    androidx.paging.e0$d r1 = r6.f83708d
                    java.lang.Integer r2 = new java.lang.Integer
                    int r1 = r1.f32720b
                    r2.<init>(r1)
                    r3 = 0
                    java.lang.String r4 = r6.f83709e
                    xa.b r5 = r6.f83705a
                    java.util.ArrayList r7 = r5.k(r3, r7, r2, r4)
                    androidx.paging.e0$c<com.apple.android.music.mediaapi.models.MediaEntity> r6 = r6.f83706b
                    r5.j(r6, r7)
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    java.lang.String r7 = "loadRange(): success for "
                    r6.<init>(r7)
                    java.lang.String r7 = r5.f83692c
                    java.lang.String r2 = "   offset: "
                    java.lang.String r3 = "   limit: "
                    J3.B.e(r6, r7, r2, r0, r3)
                    r6.append(r1)
                    java.lang.String r6 = r6.toString()
                    java.lang.String r7 = "b"
                    int r6 = android.util.Log.i(r7, r6)
                    java.lang.Integer r7 = new java.lang.Integer
                    r7.<init>(r6)
                    return r7
            }
        }

        public c(p475xa.b r1, java.lang.String r2, androidx.paging.e0.d r3, androidx.paging.e0.c<com.apple.android.music.mediaapi.models.MediaEntity> r4, kotlin.coroutines.Continuation<? super xa.b.c> r5) {
                r0 = this;
                r0.f83701c = r1
                r0.f83702d = r2
                r0.f83703e = r3
                r0.f83704f = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                xa.b$c r0 = new xa.b$c
                androidx.paging.e0$d r3 = r6.f83703e
                androidx.paging.e0$c<com.apple.android.music.mediaapi.models.MediaEntity> r4 = r6.f83704f
                xa.b r1 = r6.f83701c
                java.lang.String r2 = r6.f83702d
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.f83700b = r7
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                xa.b$c r0 = (xa.b.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r14.f83699a
                androidx.paging.e0$d r5 = r14.f83703e
                xa.b r10 = r14.f83701c
                r11 = 1
                if (r0 == 0) goto L23
                if (r0 != r11) goto L1b
                java.lang.Object r0 = r14.f83700b
                r1 = r0
                Nj.G r1 = (Nj.G) r1
                p020ai.r.b(r15)     // Catch: java.lang.Exception -> L17
                goto Lab
            L17:
                r0 = move-exception
                r13 = r5
                goto L86
            L1b:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L23:
                p020ai.r.b(r15)
                java.lang.Object r0 = r14.f83700b
                r12 = r0
                Nj.G r12 = (Nj.G) r12
                java.lang.String r0 = r14.f83702d     // Catch: java.lang.Exception -> L77
                if (r0 == 0) goto L7a
                boolean r1 = r10.f83696g     // Catch: java.lang.Exception -> L77
                if (r1 == 0) goto L36
                java.lang.String r1 = "offset[contents]"
                goto L38
            L36:
                java.lang.String r1 = "offset"
            L38:
                android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L41
                java.lang.String r0 = r0.getQueryParameter(r1)     // Catch: java.lang.Exception -> L41
                goto L42
            L41:
                r0 = 0
            L42:
                r1 = -1
                if (r0 == 0) goto L49
                int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L49 java.lang.Exception -> L77
            L49:
                int r0 = r5.f32719a     // Catch: java.lang.Exception -> L77
                if (r1 >= r0) goto L4f
                r4 = r0
                goto L50
            L4f:
                r4 = r1
            L50:
                xa.b r0 = r14.f83701c     // Catch: java.lang.Exception -> L77
                xa.b$c$a r1 = new xa.b$c$a     // Catch: java.lang.Exception -> L77
                androidx.paging.e0$c<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r14.f83704f     // Catch: java.lang.Exception -> L77
                java.lang.String r6 = r14.f83702d     // Catch: java.lang.Exception -> L77
                r7 = 0
                r2 = r0
                r1.<init>(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L77
                r13 = r5
                r14.f83700b = r12     // Catch: java.lang.Exception -> L75
                r14.f83699a = r11     // Catch: java.lang.Exception -> L75
                r7 = r1
                r1 = 10
                r2 = 1000(0x3e8, double:4.94E-321)
                r4 = 16000(0x3e80, double:7.905E-320)
                r6 = 1073741824(0x40000000, float:2.0)
                r8 = r14
                java.lang.Object r0 = p475xa.b.i(r0, r1, r2, r4, r6, r7, r8)     // Catch: java.lang.Exception -> L75
                if (r0 != r9) goto Lab
                return r9
            L73:
                r1 = r12
                goto L86
            L75:
                r0 = move-exception
                goto L73
            L77:
                r0 = move-exception
                r13 = r5
                goto L73
            L7a:
                r13 = r5
                r10.getClass()     // Catch: java.lang.Exception -> L75
                xa.b$a r0 = new xa.b$a     // Catch: java.lang.Exception -> L75
                java.lang.String r1 = "No `next` Uri available. End of paged data reached."
                r0.<init>(r1)     // Catch: java.lang.Exception -> L75
                throw r0     // Catch: java.lang.Exception -> L75
            L86:
                java.lang.String r2 = r10.f83692c
                java.lang.String r3 = "loadRange(): Error on last retry attempt for "
                java.lang.String r4 = "   offset: "
                java.lang.StringBuilder r2 = H.C1151a.h(r3, r2, r4)
                int r3 = r13.f32719a
                r2.append(r3)
                java.lang.String r3 = "   limit: "
                r2.append(r3)
                int r3 = r13.f32720b
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                xa.b$b r3 = new xa.b$b
                r3.<init>(r0)
                Nj.H.c(r1, r2, r3)
            Lab:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public b(java.lang.String r2, java.util.Map r3, androidx.lifecycle.MutableLiveData r4, p413u3.a r5, boolean r6) {
            r1 = this;
            java.lang.String r0 = "mPathQueryParams"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "mPaginationStatusResult"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "mRetryScope"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f83692c = r2
            r1.f83693d = r3
            r1.f83694e = r4
            r1.f83695f = r5
            r1.f83696g = r6
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            java.util.Set r2 = java.util.Collections.synchronizedSet(r2)
            r1.f83697h = r2
            return
    }

    public static final java.lang.Object i(p475xa.b r17, int r18, long r19, long r21, float r23, xa.b.c.a r24, p150gi.c r25) {
            r0 = r25
            r17.getClass()
            boolean r1 = r0 instanceof p475xa.e
            if (r1 == 0) goto L18
            r1 = r0
            xa.e r1 = (p475xa.e) r1
            int r2 = r1.f83728j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.f83728j = r2
            goto L1f
        L18:
            xa.e r1 = new xa.e
            r2 = r17
            r1.<init>(r2, r0)
        L1f:
            java.lang.Object r0 = r1.f83726g
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f83728j
            r4 = 3
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L65
            if (r3 == r6) goto L53
            if (r3 == r5) goto L3c
            if (r3 != r4) goto L34
            p020ai.r.b(r0)
            return r0
        L34:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3c:
            int r3 = r1.f83725f
            int r7 = r1.f83724e
            float r8 = r1.f83721b
            long r9 = r1.f83720a
            kotlin.jvm.internal.E r11 = r1.f83723d
            oi.l r12 = r1.f83722c
            p020ai.r.b(r0)
        L4b:
            r15 = r9
            r10 = r1
            r1 = r8
            r9 = r11
            r11 = r7
            r7 = r15
            goto Lc5
        L53:
            int r3 = r1.f83725f
            int r7 = r1.f83724e
            float r8 = r1.f83721b
            long r9 = r1.f83720a
            kotlin.jvm.internal.E r11 = r1.f83723d
            oi.l r12 = r1.f83722c
            p020ai.r.b(r0)     // Catch: java.lang.Exception -> L63
            return r0
        L63:
            r0 = move-exception
            goto La1
        L65:
            p020ai.r.b(r0)
            kotlin.jvm.internal.E r0 = new kotlin.jvm.internal.E
            r0.<init>()
            r7 = r19
            r0.f62968a = r7
            int r3 = r18 + (-1)
            r7 = 0
            r9 = r0
            r10 = r1
            r11 = r3
            r12 = r7
            r7 = r21
            r1 = r23
            r3 = r24
        L7e:
            if (r12 >= r11) goto Lda
            r10.f83722c = r3     // Catch: java.lang.Exception -> L97
            r10.f83723d = r9     // Catch: java.lang.Exception -> L97
            r10.f83720a = r7     // Catch: java.lang.Exception -> L97
            r10.f83721b = r1     // Catch: java.lang.Exception -> L97
            r10.f83724e = r11     // Catch: java.lang.Exception -> L97
            r10.f83725f = r12     // Catch: java.lang.Exception -> L97
            r10.f83728j = r6     // Catch: java.lang.Exception -> L97
            java.lang.Object r0 = r3.invoke(r10)     // Catch: java.lang.Exception -> L97
            if (r0 != r2) goto L95
            goto Le7
        L95:
            r2 = r0
            goto Le7
        L97:
            r0 = move-exception
            r15 = r12
            r12 = r3
            r3 = r15
            r15 = r7
            r8 = r1
            r1 = r10
            r7 = r11
            r11 = r9
            r9 = r15
        La1:
            java.lang.Class r0 = r0.getClass()
            kotlin.jvm.internal.H r13 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r13.b(r0)
            r0.i()
            long r13 = r11.f62968a
            r1.f83722c = r12
            r1.f83723d = r11
            r1.f83720a = r9
            r1.f83721b = r8
            r1.f83724e = r7
            r1.f83725f = r3
            r1.f83728j = r5
            java.lang.Object r0 = Nj.S.b(r13, r1)
            if (r0 != r2) goto L4b
            goto Le7
        Lc5:
            long r13 = r9.f62968a
            float r0 = (float) r13
            float r0 = r0 * r1
            double r13 = (double) r0
            long r13 = p347qi.a.c(r13)
            int r0 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r0 <= 0) goto Ld3
            r13 = r7
        Ld3:
            r9.f62968a = r13
            int r0 = r3 + 1
            r3 = r12
            r12 = r0
            goto L7e
        Lda:
            r0 = 0
            r10.f83722c = r0
            r10.f83723d = r0
            r10.f83728j = r4
            java.lang.Object r0 = r3.invoke(r10)
            if (r0 != r2) goto L95
        Le7:
            return r2
    }

    @Override // androidx.paging.e0
    public final void g(androidx.paging.e0.b r3, androidx.paging.e0.a<com.apple.android.music.mediaapi.models.MediaEntity> r4) {
            r2 = this;
            int r3 = r3.f32717c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0 = 1
            r1 = 0
            java.util.ArrayList r2 = r2.k(r0, r1, r3, r1)
            r3 = 0
            r4.b(r3, r2)
            return
    }

    @Override // androidx.paging.e0
    public final void h(androidx.paging.e0.d r9, androidx.paging.e0.c<com.apple.android.music.mediaapi.models.MediaEntity> r10) {
            r8 = this;
            java.lang.String r2 = r8.f83698i
            u3.a r6 = r8.f83695f
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r7 = Xj.b.f26480b
            xa.b$c r0 = new xa.b$c
            r5 = 0
            r1 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r8 = 2
            r9 = 0
            Nj.J0 r8 = Nj.C1699g.c(r6, r7, r9, r0, r8)
            I.y0 r9 = new I.y0
            r10 = 4
            r9.<init>(r1, r10, r4)
            r8.G(r9)
            return
    }

    public final <T> void j(androidx.paging.e0.c<T> r4, java.util.List<? extends T> r5) {
            r3 = this;
            java.util.Set<java.lang.Integer> r0 = r3.f83697h
            java.lang.String r1 = "mInvokedRangeCallbacks"
            kotlin.jvm.internal.l.f(r0, r1)
            monitor-enter(r0)
            java.util.Set<java.lang.Integer> r1 = r3.f83697h     // Catch: java.lang.Throwable -> L2e
            int r2 = r4.hashCode()     // Catch: java.lang.Throwable -> L2e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L2e
            boolean r1 = r1.contains(r2)     // Catch: java.lang.Throwable -> L2e
            if (r1 != 0) goto L30
            r4.hashCode()     // Catch: java.lang.Throwable -> L2e
            java.util.Set<java.lang.Integer> r3 = r3.f83697h     // Catch: java.lang.Throwable -> L2e
            int r1 = r4.hashCode()     // Catch: java.lang.Throwable -> L2e
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L2e
            r3.add(r1)     // Catch: java.lang.Throwable -> L2e
            r4.a(r5)     // Catch: java.lang.Throwable -> L2e
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2e
            goto L33
        L2e:
            r3 = move-exception
            goto L35
        L30:
            r4.hashCode()     // Catch: java.lang.Throwable -> L2e
        L33:
            monitor-exit(r0)
            return
        L35:
            monitor-exit(r0)
            throw r3
    }

    public final java.util.ArrayList k(boolean r11, java.lang.Integer r12, java.lang.Integer r13, java.lang.String r14) throws java.lang.Exception {
            r10 = this;
            if (r11 != 0) goto L9
            boolean r0 = r10.f83696g
            if (r0 == 0) goto L9
            r0 = 1
        L7:
            r3 = r0
            goto Lb
        L9:
            r0 = 0
            goto L7
        Lb:
            if (r3 == 0) goto Lf
        Ld:
            r2 = r14
            goto L12
        Lf:
            java.lang.String r14 = r10.f83692c
            goto Ld
        L12:
            if (r2 != 0) goto L25
            if (r3 == 0) goto L19
            java.lang.String r10 = "cursorSnapshot MUST be non-null before attempting a paginated load. The previous load did not populate a next-page cursor."
            goto L1b
        L19:
            java.lang.String r10 = "path MUST be set to a non-null value first before attempting to load the result!"
        L1b:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
        L25:
            xa.c r14 = new xa.c
            r14.<init>(r2, r11, r10)
            kotlin.jvm.internal.F r8 = new kotlin.jvm.internal.F
            r8.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r8.f62969a = r0
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            ei.e r14 = r0.plus(r14)
            xa.d r1 = new xa.d
            r9 = 0
            r4 = r10
            r7 = r11
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            Nj.C1699g.d(r14, r1)
            T r10 = r8.f62969a
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r10 = r10.iterator()
        L58:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto L6f
            java.lang.Object r12 = r10.next()
            r13 = r12
            com.apple.android.music.mediaapi.models.MediaEntity r13 = (com.apple.android.music.mediaapi.models.MediaEntity) r13
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r13.getAttributes()
            if (r13 == 0) goto L58
            r11.add(r12)
            goto L58
        L6f:
            return r11
    }
}
