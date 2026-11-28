package U4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$2$1", f = "LazyPagingItems.kt", l = {220, 222}, m = "invokeSuspend")
public final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p108ei.e f22076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U4.e<java.lang.Object> f22077c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$2$1$1", f = "LazyPagingItems.kt", l = {223}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U4.e<java.lang.Object> f22079b;

        public a(U4.e<java.lang.Object> r1, kotlin.coroutines.Continuation<? super U4.g.a> r2) {
                r0 = this;
                r0.f22079b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                U4.g$a r1 = new U4.g$a
                U4.e<java.lang.Object> r0 = r0.f22079b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                U4.g$a r0 = (U4.g.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f22078a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f22078a = r2
                U4.e<java.lang.Object> r4 = r3.f22079b
                java.lang.Object r3 = r4.a(r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public g(p108ei.e r1, U4.e<java.lang.Object> r2, kotlin.coroutines.Continuation<? super U4.g> r3) {
            r0 = this;
            r0.f22076b = r1
            r0.f22077c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            U4.g r2 = new U4.g
            ei.e r0 = r1.f22076b
            U4.e<java.lang.Object> r1 = r1.f22077c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            U4.g r0 = (U4.g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f22075a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            goto L40
        L19:
            p020ai.r.b(r6)
            ei.f r6 = p108ei.f.f57341a
            ei.e r1 = r5.f22076b
            boolean r6 = kotlin.jvm.internal.l.c(r1, r6)
            U4.e<java.lang.Object> r4 = r5.f22077c
            if (r6 == 0) goto L31
            r5.f22075a = r3
            java.lang.Object r5 = r4.a(r5)
            if (r5 != r0) goto L40
            goto L3f
        L31:
            U4.g$a r6 = new U4.g$a
            r3 = 0
            r6.<init>(r4, r3)
            r5.f22075a = r2
            java.lang.Object r5 = Nj.C1699g.f(r1, r6, r5)
            if (r5 != r0) goto L40
        L3f:
            return r0
        L40:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
