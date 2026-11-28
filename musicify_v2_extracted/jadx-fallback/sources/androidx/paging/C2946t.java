package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.LegacyPageFetcher$scheduleLoad$1", f = "LegacyPageFetcher.jvm.kt", l = {53}, m = "invokeSuspend")
public final class C2946t extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f32856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.r<java.lang.Object, java.lang.Object> f32857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.b0.a<java.lang.Object> f32858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ T4.D f32859e;

    /* JADX INFO: renamed from: androidx.paging.t$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.LegacyPageFetcher$scheduleLoad$1$1", f = "LegacyPageFetcher.jvm.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.b0.b<java.lang.Object, java.lang.Object> f32860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.r<java.lang.Object, java.lang.Object> f32861b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ T4.D f32862c;

        public a(androidx.paging.b0.b<java.lang.Object, java.lang.Object> r1, androidx.paging.r<java.lang.Object, java.lang.Object> r2, T4.D r3, kotlin.coroutines.Continuation<? super androidx.paging.C2946t.a> r4) {
                r0 = this;
                r0.f32860a = r1
                r0.f32861b = r2
                r0.f32862c = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                androidx.paging.t$a r3 = new androidx.paging.t$a
                androidx.paging.r<java.lang.Object, java.lang.Object> r0 = r2.f32861b
                T4.D r1 = r2.f32862c
                androidx.paging.b0$b<java.lang.Object, java.lang.Object> r2 = r2.f32860a
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.paging.t$a r0 = (androidx.paging.C2946t.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                androidx.paging.b0$b<java.lang.Object, java.lang.Object> r3 = r2.f32860a
                boolean r0 = r3 instanceof androidx.paging.b0.b.C0388b
                androidx.paging.r<java.lang.Object, java.lang.Object> r1 = r2.f32861b
                if (r0 == 0) goto L15
                androidx.paging.b0$b$b r3 = (androidx.paging.b0.b.C0388b) r3
                T4.D r2 = r2.f32862c
                r1.a(r2, r3)
                goto L2e
            L15:
                boolean r2 = r3 instanceof androidx.paging.b0.b.a
                if (r2 == 0) goto L2e
                androidx.paging.b0$b$a r3 = (androidx.paging.b0.b.a) r3
                r3.getClass()
                java.util.concurrent.atomic.AtomicBoolean r2 = r1.f32851h
                boolean r2 = r2.get()
                if (r2 == 0) goto L27
                goto L2e
            L27:
                java.lang.String r2 = "error"
                r3 = 0
                kotlin.jvm.internal.l.g(r3, r2)
                throw r3
            L2e:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public C2946t(androidx.paging.r<java.lang.Object, java.lang.Object> r1, androidx.paging.b0.a<java.lang.Object> r2, T4.D r3, kotlin.coroutines.Continuation<? super androidx.paging.C2946t> r4) {
            r0 = this;
            r0.f32857c = r1
            r0.f32858d = r2
            r0.f32859e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.paging.t r0 = new androidx.paging.t
            androidx.paging.b0$a<java.lang.Object> r1 = r3.f32858d
            T4.D r2 = r3.f32859e
            androidx.paging.r<java.lang.Object, java.lang.Object> r3 = r3.f32857c
            r0.<init>(r3, r1, r2, r5)
            r0.f32856b = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.paging.t r0 = (androidx.paging.C2946t) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f32855a
            r2 = 1
            androidx.paging.r<java.lang.Object, java.lang.Object> r3 = r5.f32857c
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r0 = r5.f32856b
            Nj.G r0 = (Nj.G) r0
            p020ai.r.b(r6)
            goto L33
        L13:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1b:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f32856b
            Nj.G r6 = (Nj.G) r6
            androidx.paging.b0<K, V> r1 = r3.f32846c
            r5.f32856b = r6
            r5.f32855a = r2
            androidx.paging.b0$a<java.lang.Object> r4 = r5.f32858d
            java.lang.Object r1 = r1.d(r4, r5)
            if (r1 != r0) goto L31
            return r0
        L31:
            r0 = r6
            r6 = r1
        L33:
            androidx.paging.b0$b r6 = (androidx.paging.b0.b) r6
            androidx.paging.b0<K, V> r1 = r3.f32846c
            T4.A<oi.a<kotlin.Unit>> r1 = r1.f32690a
            boolean r1 = r1.f20841e
            if (r1 == 0) goto L45
            java.util.concurrent.atomic.AtomicBoolean r5 = r3.f32851h
            r5.set(r2)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L45:
            androidx.paging.t$a r1 = new androidx.paging.t$a
            T4.D r5 = r5.f32859e
            r2 = 0
            r1.<init>(r6, r3, r5, r2)
            r5 = 2
            Nj.C r6 = r3.f32847d
            Nj.C1699g.c(r0, r6, r2, r1, r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
