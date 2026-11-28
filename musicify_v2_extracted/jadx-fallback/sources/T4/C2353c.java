package T4;

/* JADX INFO: renamed from: T4.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1", f = "CachedPageEventFlow.kt", l = {102}, m = "invokeSuspend")
public final class C2353c extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super androidx.paging.C<java.lang.Object>>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f20938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.C2932e<java.lang.Object> f20939c;

    /* JADX INFO: renamed from: T4.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$1", f = "CachedPageEventFlow.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<p042bi.A<? extends androidx.paging.C<java.lang.Object>>, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f20940a;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                T4.c$a r1 = new T4.c$a
                r0 = 2
                r1.<init>(r0, r3)
                r1.f20940a = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(p042bi.A<? extends androidx.paging.C<java.lang.Object>> r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                bi.A r1 = (p042bi.A) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                T4.c$a r0 = (T4.C2353c.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r1 = r1.f20940a
                bi.A r1 = (p042bi.A) r1
                if (r1 == 0) goto Ld
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: T4.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.D f20941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h<androidx.paging.C<T>> f20942b;

        /* JADX INFO: renamed from: T4.c$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$2", f = "CachedPageEventFlow.kt", l = {105}, m = "emit")
        public static final class a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public T4.C2353c.b f20943a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public p042bi.A f20944b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f20945c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ T4.C2353c.b<T> f20946d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f20947e;

            public a(T4.C2353c.b<? super T> r1, kotlin.coroutines.Continuation<? super T4.C2353c.b.a> r2) {
                    r0 = this;
                    r0.f20946d = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f20945c = r2
                    int r2 = r1.f20947e
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f20947e = r2
                    T4.c$b<T> r2 = r1.f20946d
                    r0 = 0
                    java.lang.Object r1 = r2.c(r0, r1)
                    return r1
            }
        }

        public b(Qj.InterfaceC1833h r1, kotlin.jvm.internal.D r2) {
                r0 = this;
                r0.<init>()
                r0.f20941a = r2
                r0.f20942b = r1
                return
        }

        public final java.lang.Object c(p042bi.A<? extends androidx.paging.C<T>> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                r4 = this;
                boolean r0 = r6 instanceof T4.C2353c.b.a
                if (r0 == 0) goto L13
                r0 = r6
                T4.c$b$a r0 = (T4.C2353c.b.a) r0
                int r1 = r0.f20947e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f20947e = r1
                goto L18
            L13:
                T4.c$b$a r0 = new T4.c$b$a
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.f20945c
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f20947e
                r3 = 1
                if (r2 == 0) goto L33
                if (r2 != r3) goto L2b
                bi.A r5 = r0.f20944b
                T4.c$b r4 = r0.f20943a
                p020ai.r.b(r6)
                goto L52
            L2b:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L33:
                p020ai.r.b(r6)
                kotlin.jvm.internal.l.d(r5)
                kotlin.jvm.internal.D r6 = r4.f20941a
                int r6 = r6.f62967a
                int r2 = r5.f36208a
                if (r2 <= r6) goto L58
                r0.f20943a = r4
                r0.f20944b = r5
                r0.f20947e = r3
                Qj.h<androidx.paging.C<T>> r6 = r4.f20942b
                T r2 = r5.f36209b
                java.lang.Object r6 = r6.emit(r2, r0)
                if (r6 != r1) goto L52
                return r1
            L52:
                kotlin.jvm.internal.D r4 = r4.f20941a
                int r5 = r5.f36208a
                r4.f62967a = r5
            L58:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }

        @Override // Qj.InterfaceC1833h
        public final /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                bi.A r1 = (p042bi.A) r1
                java.lang.Object r0 = r0.c(r1, r2)
                return r0
        }
    }

    public C2353c(androidx.paging.C2932e<java.lang.Object> r1, kotlin.coroutines.Continuation<? super T4.C2353c> r2) {
            r0 = this;
            r0.f20939c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            T4.c r0 = new T4.c
            androidx.paging.e<java.lang.Object> r1 = r1.f20939c
            r0.<init>(r1, r3)
            r0.f20938b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super androidx.paging.C<java.lang.Object>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            T4.c r0 = (T4.C2353c) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f20937a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            goto L43
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f20938b
            Qj.h r8 = (Qj.InterfaceC1833h) r8
            kotlin.jvm.internal.D r1 = new kotlin.jvm.internal.D
            r1.<init>()
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r1.f62967a = r3
            androidx.paging.e<java.lang.Object> r3 = r7.f20939c
            Qj.D0 r3 = r3.f32712c
            T4.c$a r4 = new T4.c$a
            r5 = 2
            r6 = 0
            r4.<init>(r5, r6)
            Qj.K r5 = new Qj.K
            r5.<init>(r3, r4)
            T4.c$b r3 = new T4.c$b
            r3.<init>(r8, r1)
            r7.f20937a = r2
            java.lang.Object r7 = r5.collect(r3, r7)
            if (r7 != r0) goto L43
            return r0
        L43:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
