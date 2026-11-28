package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1", f = "InvalidationTracker.kt", l = {301, 309}, m = "invokeSuspend")
public final class S extends p150gi.i implements p308oi.p<androidx.room.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f33704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.room.I f33705c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1", f = "InvalidationTracker.kt", l = {313, 314}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<androidx.room.F<kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.room.C2982p.a[] f33706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.room.I f33707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.room.G f33708c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33709d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33710e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f33711f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f33712g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ androidx.room.C2982p.a[] f33713h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ androidx.room.I f33714j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ androidx.room.G f33715k;

        /* JADX INFO: renamed from: androidx.room.S$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0399a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f33716a = null;

            static {
                    androidx.room.p$a[] r0 = androidx.room.C2982p.a.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    androidx.room.p$a r1 = androidx.room.C2982p.a.NO_OP     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    androidx.room.p$a r1 = androidx.room.C2982p.a.ADD     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    androidx.room.p$a r1 = androidx.room.C2982p.a.REMOVE     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    androidx.room.S.a.C0399a.f33716a = r0
                    return
            }
        }

        public a(androidx.room.C2982p.a[] r1, androidx.room.I r2, androidx.room.G r3, kotlin.coroutines.Continuation<? super androidx.room.S.a> r4) {
                r0 = this;
                r0.f33713h = r1
                r0.f33714j = r2
                r0.f33715k = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                androidx.room.S$a r3 = new androidx.room.S$a
                androidx.room.I r0 = r2.f33714j
                androidx.room.G r1 = r2.f33715k
                androidx.room.p$a[] r2 = r2.f33713h
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(androidx.room.F<kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                androidx.room.F r1 = (androidx.room.F) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.room.S$a r0 = (androidx.room.S.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f33712g
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L24
                if (r1 == r2) goto Lc
                if (r1 != r3) goto L1c
            Lc:
                int r1 = r11.f33711f
                int r4 = r11.f33710e
                int r5 = r11.f33709d
                androidx.room.G r6 = r11.f33708c
                androidx.room.I r7 = r11.f33707b
                androidx.room.p$a[] r8 = r11.f33706a
                p020ai.r.b(r12)
                goto L5d
            L1c:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L24:
                p020ai.r.b(r12)
                androidx.room.p$a[] r12 = r11.f33713h
                int r1 = r12.length
                r4 = 0
                androidx.room.I r5 = r11.f33714j
                androidx.room.G r6 = r11.f33715k
                r8 = r12
                r12 = r4
                r7 = r5
            L32:
                if (r4 >= r1) goto L7d
                r5 = r8[r4]
                int r9 = r12 + 1
                int[] r10 = androidx.room.S.a.C0399a.f33716a
                int r5 = r5.ordinal()
                r5 = r10[r5]
                if (r5 == r2) goto L7a
                if (r5 == r3) goto L65
                r10 = 3
                if (r5 != r10) goto L5f
                r11.f33706a = r8
                r11.f33707b = r7
                r11.f33708c = r6
                r11.f33709d = r9
                r11.f33710e = r4
                r11.f33711f = r1
                r11.f33712g = r3
                java.lang.Object r12 = androidx.room.I.d(r7, r6, r12, r11)
                if (r12 != r0) goto L5c
                goto L79
            L5c:
                r5 = r9
            L5d:
                r12 = r5
                goto L7b
            L5f:
                ai.n r11 = new ai.n
                r11.<init>()
                throw r11
            L65:
                r11.f33706a = r8
                r11.f33707b = r7
                r11.f33708c = r6
                r11.f33709d = r9
                r11.f33710e = r4
                r11.f33711f = r1
                r11.f33712g = r2
                java.lang.Object r12 = androidx.room.I.c(r7, r6, r12, r11)
                if (r12 != r0) goto L5c
            L79:
                return r0
            L7a:
                r12 = r9
            L7b:
                int r4 = r4 + r2
                goto L32
            L7d:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    public S(androidx.room.I r1, kotlin.coroutines.Continuation<? super androidx.room.S> r2) {
            r0 = this;
            r0.f33705c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            androidx.room.S r0 = new androidx.room.S
            androidx.room.I r1 = r1.f33705c
            r0.<init>(r1, r3)
            r0.f33704b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(androidx.room.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            androidx.room.G r1 = (androidx.room.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.room.S r0 = (androidx.room.S) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            r19 = this;
            r0 = r19
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f33703a
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L25
            if (r2 == r3) goto L1b
            if (r2 != r4) goto L13
            p020ai.r.b(r20)
            goto La4
        L13:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1b:
            java.lang.Object r2 = r0.f33704b
            androidx.room.G r2 = (androidx.room.G) r2
            p020ai.r.b(r20)
            r5 = r20
            goto L38
        L25:
            p020ai.r.b(r20)
            java.lang.Object r2 = r0.f33704b
            androidx.room.G r2 = (androidx.room.G) r2
            r0.f33704b = r2
            r0.f33703a = r3
            java.lang.Object r5 = r2.b(r0)
            if (r5 != r1) goto L38
            goto La3
        L38:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L43
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L43:
            androidx.room.I r5 = r0.f33705c
            androidx.room.p r6 = r5.f33629h
            long[] r7 = r6.f33794b
            java.util.concurrent.locks.ReentrantLock r8 = r6.f33793a
            r8.lock()
            boolean r9 = r6.f33796d     // Catch: java.lang.Throwable -> L7b
            r10 = 0
            if (r9 != 0) goto L58
            r8.unlock()
            r12 = r10
            goto L90
        L58:
            r9 = 0
            r6.f33796d = r9     // Catch: java.lang.Throwable -> L7b
            int r11 = r7.length     // Catch: java.lang.Throwable -> L7b
            androidx.room.p$a[] r12 = new androidx.room.C2982p.a[r11]     // Catch: java.lang.Throwable -> L7b
            r13 = r9
            r14 = r13
        L60:
            if (r13 >= r11) goto L89
            r15 = r7[r13]     // Catch: java.lang.Throwable -> L7b
            r17 = 0
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 <= 0) goto L6c
            r15 = r3
            goto L6d
        L6c:
            r15 = r9
        L6d:
            boolean[] r3 = r6.f33795c     // Catch: java.lang.Throwable -> L7b
            boolean r9 = r3[r13]     // Catch: java.lang.Throwable -> L7b
            if (r15 == r9) goto L80
            r3[r13] = r15     // Catch: java.lang.Throwable -> L7b
            if (r15 == 0) goto L7d
            androidx.room.p$a r3 = androidx.room.C2982p.a.ADD     // Catch: java.lang.Throwable -> L7b
        L79:
            r14 = 1
            goto L82
        L7b:
            r0 = move-exception
            goto La7
        L7d:
            androidx.room.p$a r3 = androidx.room.C2982p.a.REMOVE     // Catch: java.lang.Throwable -> L7b
            goto L79
        L80:
            androidx.room.p$a r3 = androidx.room.C2982p.a.NO_OP     // Catch: java.lang.Throwable -> L7b
        L82:
            r12[r13] = r3     // Catch: java.lang.Throwable -> L7b
            int r13 = r13 + 1
            r3 = 1
            r9 = 0
            goto L60
        L89:
            if (r14 == 0) goto L8c
            goto L8d
        L8c:
            r12 = r10
        L8d:
            r8.unlock()
        L90:
            if (r12 == 0) goto La4
            androidx.room.G$a r3 = androidx.room.G.a.IMMEDIATE
            androidx.room.S$a r6 = new androidx.room.S$a
            r6.<init>(r12, r5, r2, r10)
            r0.f33704b = r10
            r0.f33703a = r4
            java.lang.Object r0 = r2.a(r3, r6, r0)
            if (r0 != r1) goto La4
        La3:
            return r1
        La4:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        La7:
            r8.unlock()
            throw r0
    }
}
