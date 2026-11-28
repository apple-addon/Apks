package U4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$1$1", f = "LazyPagingItems.kt", l = {210, 212}, m = "invokeSuspend")
public final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p108ei.e f22071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U4.e<java.lang.Object> f22072c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$1$1$1", f = "LazyPagingItems.kt", l = {213}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U4.e<java.lang.Object> f22074b;

        public a(U4.e<java.lang.Object> r1, kotlin.coroutines.Continuation<? super U4.f.a> r2) {
                r0 = this;
                r0.f22074b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                U4.f$a r1 = new U4.f$a
                U4.e<java.lang.Object> r0 = r0.f22074b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                U4.f$a r0 = (U4.f.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f22073a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L33
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f22073a = r2
                U4.e<java.lang.Object> r4 = r3.f22074b
                r4.getClass()
                U4.d r1 = new U4.d
                r2 = 0
                r1.<init>(r4, r2)
                Qj.g<androidx.paging.W<T>> r4 = r4.f22064a
                java.lang.Object r3 = com.apple.android.music.library3.Q0.k(r4, r1, r3)
                if (r3 != r0) goto L2e
                goto L30
            L2e:
                kotlin.Unit r3 = kotlin.Unit.f62964a
            L30:
                if (r3 != r0) goto L33
                return r0
            L33:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public f(p108ei.e r1, U4.e<java.lang.Object> r2, kotlin.coroutines.Continuation<? super U4.f> r3) {
            r0 = this;
            r0.f22071b = r1
            r0.f22072c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            U4.f r2 = new U4.f
            ei.e r0 = r1.f22071b
            U4.e<java.lang.Object> r1 = r1.f22072c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            U4.f r0 = (U4.f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f22070a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            goto L4f
        L19:
            p020ai.r.b(r7)
            ei.f r7 = p108ei.f.f57341a
            ei.e r1 = r6.f22071b
            boolean r7 = kotlin.jvm.internal.l.c(r1, r7)
            r4 = 0
            U4.e<java.lang.Object> r5 = r6.f22072c
            if (r7 == 0) goto L41
            r6.f22070a = r3
            r5.getClass()
            U4.d r7 = new U4.d
            r7.<init>(r5, r4)
            Qj.g<androidx.paging.W<T>> r1 = r5.f22064a
            java.lang.Object r6 = com.apple.android.music.library3.Q0.k(r1, r7, r6)
            if (r6 != r0) goto L3c
            goto L3e
        L3c:
            kotlin.Unit r6 = kotlin.Unit.f62964a
        L3e:
            if (r6 != r0) goto L4f
            goto L4e
        L41:
            U4.f$a r7 = new U4.f$a
            r7.<init>(r5, r4)
            r6.f22070a = r2
            java.lang.Object r6 = Nj.C1699g.f(r1, r7, r6)
            if (r6 != r0) goto L4f
        L4e:
            return r0
        L4f:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
