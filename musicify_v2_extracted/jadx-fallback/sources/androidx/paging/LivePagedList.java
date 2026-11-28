package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00050\u0004B[\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001c\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!R\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\"R&\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010$R\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00170\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010#R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Landroidx/paging/LivePagedList;", "", "Key", "Value", "Landroidx/lifecycle/H;", "Landroidx/paging/T;", "LNj/G;", "coroutineScope", "initialKey", "Landroidx/paging/T$d;", "config", "Landroidx/paging/T$a;", "boundaryCallback", "Lkotlin/Function0;", "Landroidx/paging/b0;", "pagingSourceFactory", "LNj/C;", "notifyDispatcher", "fetchDispatcher", "<init>", "(LNj/G;Ljava/lang/Object;Landroidx/paging/T$d;Landroidx/paging/T$a;Loi/a;LNj/C;LNj/C;)V", "", "force", "", "invalidate", "(Z)V", "previous", "next", "onItemUpdate", "(Landroidx/paging/T;Landroidx/paging/T;)V", "onActive", "()V", "LNj/G;", "Landroidx/paging/T$d;", "Landroidx/paging/T$a;", "Loi/a;", "LNj/C;", "currentData", "Landroidx/paging/T;", "LNj/r0;", "currentJob", "LNj/r0;", "callback", "Ljava/lang/Runnable;", "refreshRetryCallback", "Ljava/lang/Runnable;", "paging-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LivePagedList<Key, Value> extends androidx.lifecycle.H<androidx.paging.T<Value>> {
    private final androidx.paging.T.a<Value> boundaryCallback;
    private final p308oi.a<kotlin.Unit> callback;
    private final androidx.paging.T.d config;
    private final Nj.G coroutineScope;
    private androidx.paging.T<Value> currentData;
    private Nj.InterfaceC1721r0 currentJob;
    private final Nj.C fetchDispatcher;
    private final Nj.C notifyDispatcher;
    private final p308oi.a<androidx.paging.b0<Key, Value>> pagingSourceFactory;
    private final java.lang.Runnable refreshRetryCallback;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.LivePagedList<Key, Value> f32570a;

        public a(androidx.paging.LivePagedList<Key, Value> r1) {
                r0 = this;
                r0.f32570a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r1 = this;
                androidx.paging.LivePagedList<Key, Value> r1 = r1.f32570a
                r0 = 1
                androidx.paging.LivePagedList.access$invalidate(r1, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.LivePagedList$invalidate$1", f = "LivePagedList.kt", l = {82, 90}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.paging.b0 f32571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Object f32572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32573c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.LivePagedList<Key, Value> f32574d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.paging.LivePagedList$invalidate$1$1", f = "LivePagedList.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.paging.LivePagedList<Key, Value> f32575a;

            public a(androidx.paging.LivePagedList<Key, Value> r1, kotlin.coroutines.Continuation<? super androidx.paging.LivePagedList.b.a> r2) {
                    r0 = this;
                    r0.f32575a = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    androidx.paging.LivePagedList$b$a r1 = new androidx.paging.LivePagedList$b$a
                    androidx.paging.LivePagedList<Key, Value> r0 = r0.f32575a
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    androidx.paging.LivePagedList$b$a r0 = (androidx.paging.LivePagedList.b.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    androidx.paging.LivePagedList<Key, Value> r1 = r1.f32575a
                    androidx.paging.T r1 = androidx.paging.LivePagedList.access$getCurrentData$p(r1)
                    T4.D r2 = T4.D.REFRESH
                    androidx.paging.x$b r0 = androidx.paging.AbstractC2950x.b.f32875b
                    r1.D(r2, r0)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public b(androidx.paging.LivePagedList<Key, Value> r1, kotlin.coroutines.Continuation<? super androidx.paging.LivePagedList.b> r2) {
                r0 = this;
                r0.f32574d = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                androidx.paging.LivePagedList$b r1 = new androidx.paging.LivePagedList$b
                androidx.paging.LivePagedList<Key, Value> r0 = r0.f32574d
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.paging.LivePagedList$b r0 = (androidx.paging.LivePagedList.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r14.f32573c
                androidx.paging.LivePagedList<Key, Value> r2 = r14.f32574d
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L29
                if (r1 == r4) goto L22
                if (r1 != r3) goto L1a
                java.lang.Object r0 = r14.f32572b
                androidx.paging.b0 r14 = r14.f32571a
                p020ai.r.b(r15)
                r12 = r14
                r13 = r0
                goto Lac
            L1a:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L22:
                androidx.paging.b0 r1 = r14.f32571a
                p020ai.r.b(r15)
                r15 = r1
                goto L82
            L29:
                p020ai.r.b(r15)
                androidx.paging.T r15 = androidx.paging.LivePagedList.access$getCurrentData$p(r2)
                androidx.paging.b0 r15 = r15.n()
                oi.a r1 = androidx.paging.LivePagedList.access$getCallback$p(r2)
                r15.getClass()
                java.lang.String r6 = "onInvalidatedCallback"
                kotlin.jvm.internal.l.g(r1, r6)
                T4.A<oi.a<kotlin.Unit>> r15 = r15.f32690a
                r15.c(r1)
                oi.a r15 = androidx.paging.LivePagedList.access$getPagingSourceFactory$p(r2)
                java.lang.Object r15 = r15.invoke()
                androidx.paging.b0 r15 = (androidx.paging.b0) r15
                oi.a r1 = androidx.paging.LivePagedList.access$getCallback$p(r2)
                r15.getClass()
                kotlin.jvm.internal.l.g(r1, r6)
                T4.A<oi.a<kotlin.Unit>> r6 = r15.f32690a
                r6.b(r1)
                boolean r1 = r15 instanceof androidx.paging.C2947u
                if (r1 == 0) goto L6e
                r1 = r15
                androidx.paging.u r1 = (androidx.paging.C2947u) r1
                androidx.paging.T$d r6 = androidx.paging.LivePagedList.access$getConfig$p(r2)
                int r6 = r6.f32614a
                r1.a(r6)
            L6e:
                Nj.C r1 = androidx.paging.LivePagedList.access$getNotifyDispatcher$p(r2)
                androidx.paging.LivePagedList$b$a r6 = new androidx.paging.LivePagedList$b$a
                r6.<init>(r2, r5)
                r14.f32571a = r15
                r14.f32573c = r4
                java.lang.Object r1 = Nj.C1699g.f(r1, r6, r14)
                if (r1 != r0) goto L82
                goto La8
            L82:
                androidx.paging.T r1 = androidx.paging.LivePagedList.access$getCurrentData$p(r2)
                java.lang.Object r1 = r1.g()
                androidx.paging.T$d r4 = androidx.paging.LivePagedList.access$getConfig$p(r2)
                java.lang.String r6 = "<this>"
                kotlin.jvm.internal.l.g(r4, r6)
                androidx.paging.b0$a$c r6 = new androidx.paging.b0$a$c
                int r7 = r4.f32617d
                boolean r4 = r4.f32616c
                r6.<init>(r7, r1, r4)
                r14.f32571a = r15
                r14.f32572b = r1
                r14.f32573c = r3
                java.lang.Object r14 = r15.d(r6, r14)
                if (r14 != r0) goto La9
            La8:
                return r0
            La9:
                r12 = r15
                r13 = r1
                r15 = r14
            Lac:
                androidx.paging.b0$b r15 = (androidx.paging.b0.b) r15
                boolean r14 = r15 instanceof androidx.paging.b0.b.a
                if (r14 != 0) goto Le3
                boolean r14 = r15 instanceof androidx.paging.b0.b.C0388b
                if (r14 == 0) goto Le0
                int r14 = androidx.paging.T.f32604k
                r11 = r15
                androidx.paging.b0$b$b r11 = (androidx.paging.b0.b.C0388b) r11
                Nj.G r8 = androidx.paging.LivePagedList.access$getCoroutineScope$p(r2)
                Nj.C r6 = androidx.paging.LivePagedList.access$getNotifyDispatcher$p(r2)
                Nj.C r7 = androidx.paging.LivePagedList.access$getFetchDispatcher$p(r2)
                androidx.paging.T$a r9 = androidx.paging.LivePagedList.access$getBoundaryCallback$p(r2)
                androidx.paging.T$d r10 = androidx.paging.LivePagedList.access$getConfig$p(r2)
                androidx.paging.g r14 = androidx.paging.T.c.a(r6, r7, r8, r9, r10, r11, r12, r13)
                androidx.paging.T r15 = androidx.paging.LivePagedList.access$getCurrentData$p(r2)
                androidx.paging.LivePagedList.access$onItemUpdate(r2, r15, r14)
                androidx.paging.LivePagedList.access$setCurrentData$p(r2, r14)
                androidx.paging.LivePagedList.access$postValue(r2, r14)
            Le0:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
            Le3:
                androidx.paging.LivePagedList.access$getCurrentData$p(r2)
                androidx.paging.b0$b$a r15 = (androidx.paging.b0.b.a) r15
                r15.getClass()
                java.lang.String r14 = "error"
                kotlin.jvm.internal.l.g(r5, r14)
                throw r5
        }
    }

    public LivePagedList(Nj.G r10, Key r11, androidx.paging.T.d r12, androidx.paging.T.a<Value> r13, p308oi.a<? extends androidx.paging.b0<Key, Value>> r14, Nj.C r15, Nj.C r16) {
            r9 = this;
            r2 = r16
            java.lang.String r0 = "coroutineScope"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "config"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "pagingSourceFactory"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "notifyDispatcher"
            kotlin.jvm.internal.l.g(r15, r0)
            java.lang.String r0 = "fetchDispatcher"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.paging.q r0 = new androidx.paging.q
            androidx.paging.u r7 = new androidx.paging.u
            androidx.paging.p r3 = new androidx.paging.p
            androidx.paging.h$d r4 = androidx.paging.AbstractC2935h.d.PAGE_KEYED
            r3.<init>(r4)
            r7.<init>(r15, r3)
            androidx.paging.b0$b$b r6 = androidx.paging.b0.b.C0388b.f32696f
            java.lang.String r3 = "null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Page<Key of androidx.paging.PagingSource.LoadResult.Page.Companion.empty, Value of androidx.paging.PagingSource.LoadResult.Page.Companion.empty>"
            kotlin.jvm.internal.l.e(r6, r3)
            r4 = 0
            r3 = r10
            r8 = r11
            r5 = r12
            r1 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.<init>(r0)
            r9.coroutineScope = r10
            r9.config = r12
            r9.boundaryCallback = r13
            r9.pagingSourceFactory = r14
            r9.notifyDispatcher = r15
            r9.fetchDispatcher = r2
            androidx.paging.LivePagedList$a r10 = new androidx.paging.LivePagedList$a
            r10.<init>(r9)
            r9.callback = r10
            T4.C r10 = new T4.C
            r11 = 0
            r10.<init>(r9, r11)
            r9.refreshRetryCallback = r10
            java.lang.Object r11 = r9.getValue()
            kotlin.jvm.internal.l.d(r11)
            androidx.paging.T r11 = (androidx.paging.T) r11
            r9.currentData = r11
            r11.f32610f = r10
            return
    }

    public static /* synthetic */ void a(androidx.paging.LivePagedList r0) {
            refreshRetryCallback$lambda$0(r0)
            return
    }

    public static final /* synthetic */ androidx.paging.T.a access$getBoundaryCallback$p(androidx.paging.LivePagedList r0) {
            androidx.paging.T$a<Value> r0 = r0.boundaryCallback
            return r0
    }

    public static final /* synthetic */ p308oi.a access$getCallback$p(androidx.paging.LivePagedList r0) {
            oi.a<kotlin.Unit> r0 = r0.callback
            return r0
    }

    public static final /* synthetic */ androidx.paging.T.d access$getConfig$p(androidx.paging.LivePagedList r0) {
            androidx.paging.T$d r0 = r0.config
            return r0
    }

    public static final /* synthetic */ Nj.G access$getCoroutineScope$p(androidx.paging.LivePagedList r0) {
            Nj.G r0 = r0.coroutineScope
            return r0
    }

    public static final /* synthetic */ androidx.paging.T access$getCurrentData$p(androidx.paging.LivePagedList r0) {
            androidx.paging.T<Value> r0 = r0.currentData
            return r0
    }

    public static final /* synthetic */ Nj.C access$getFetchDispatcher$p(androidx.paging.LivePagedList r0) {
            Nj.C r0 = r0.fetchDispatcher
            return r0
    }

    public static final /* synthetic */ Nj.C access$getNotifyDispatcher$p(androidx.paging.LivePagedList r0) {
            Nj.C r0 = r0.notifyDispatcher
            return r0
    }

    public static final /* synthetic */ p308oi.a access$getPagingSourceFactory$p(androidx.paging.LivePagedList r0) {
            oi.a<androidx.paging.b0<Key, Value>> r0 = r0.pagingSourceFactory
            return r0
    }

    public static final /* synthetic */ void access$invalidate(androidx.paging.LivePagedList r0, boolean r1) {
            r0.invalidate(r1)
            return
    }

    public static final /* synthetic */ void access$onItemUpdate(androidx.paging.LivePagedList r0, androidx.paging.T r1, androidx.paging.T r2) {
            r0.onItemUpdate(r1, r2)
            return
    }

    public static final /* synthetic */ void access$postValue(androidx.paging.LivePagedList r0, androidx.paging.T r1) {
            r0.postValue(r1)
            return
    }

    public static final /* synthetic */ void access$setCurrentData$p(androidx.paging.LivePagedList r0, androidx.paging.T r1) {
            r0.currentData = r1
            return
    }

    private final void invalidate(boolean r5) {
            r4 = this;
            Nj.r0 r0 = r4.currentJob
            if (r0 == 0) goto L7
            if (r5 != 0) goto L7
            return
        L7:
            r5 = 0
            if (r0 == 0) goto Ld
            r0.a(r5)
        Ld:
            Nj.G r0 = r4.coroutineScope
            Nj.C r1 = r4.fetchDispatcher
            androidx.paging.LivePagedList$b r2 = new androidx.paging.LivePagedList$b
            r2.<init>(r4, r5)
            r3 = 2
            Nj.J0 r5 = Nj.C1699g.c(r0, r1, r5, r2, r3)
            r4.currentJob = r5
            return
    }

    private final void onItemUpdate(androidx.paging.T<Value> r1, androidx.paging.T<Value> r2) {
            r0 = this;
            r1.getClass()
            java.lang.Runnable r0 = r0.refreshRetryCallback
            r2.f32610f = r0
            return
    }

    private static final void refreshRetryCallback$lambda$0(androidx.paging.LivePagedList r1) {
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1
            r1.invalidate(r0)
            return
    }

    @Override // androidx.lifecycle.H
    public void onActive() {
            r1 = this;
            super.onActive()
            r0 = 0
            r1.invalidate(r0)
            return
    }
}
