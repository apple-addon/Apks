package androidx.work;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001:\u0001\"B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH¦@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\rJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0018\u0010\u000bJ\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR \u0010\u001d\u001a\u00020\u001c8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\u001a\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/c;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "LZf/q;", "Landroidx/work/c$a;", "startWork", "()LZf/q;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LM5/k;", "getForegroundInfo", "Landroidx/work/b;", "data", "", "setProgress", "(Landroidx/work/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foregroundInfo", "setForeground", "(LM5/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getForegroundInfoAsync", "onStopped", "()V", "Landroidx/work/WorkerParameters;", "LNj/C;", "coroutineContext", "LNj/C;", "getCoroutineContext", "()LNj/C;", "getCoroutineContext$annotations", "a", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class CoroutineWorker extends androidx.work.c {
    private final Nj.C coroutineContext;
    private final androidx.work.WorkerParameters params;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Nj.C {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final androidx.work.CoroutineWorker.a f34030b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Xj.c f34031c = null;

        static {
                androidx.work.CoroutineWorker$a r0 = new androidx.work.CoroutineWorker$a
                r0.<init>()
                androidx.work.CoroutineWorker.a.f34030b = r0
                Xj.c r0 = Nj.Y.f13596a
                androidx.work.CoroutineWorker.a.f34031c = r0
                return
        }

        @Override // Nj.C
        public final void c0(p108ei.e r1, java.lang.Runnable r2) {
                r0 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "block"
                kotlin.jvm.internal.l.g(r2, r0)
                Xj.c r0 = androidx.work.CoroutineWorker.a.f34031c
                r0.c0(r1, r2)
                return
        }

        @Override // Nj.C
        public final boolean o0(p108ei.e r1) {
                r0 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r1, r0)
                Xj.c r0 = androidx.work.CoroutineWorker.a.f34031c
                r0.getClass()
                r0 = 0
                r0 = r0 ^ 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.work.CoroutineWorker$getForegroundInfoAsync$1", f = "CoroutineWorker.kt", l = {121}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super M5.k>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.work.CoroutineWorker f34033b;

        public b(androidx.work.CoroutineWorker r1, kotlin.coroutines.Continuation<? super androidx.work.CoroutineWorker.b> r2) {
                r0 = this;
                r0.f34033b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                androidx.work.CoroutineWorker$b r1 = new androidx.work.CoroutineWorker$b
                androidx.work.CoroutineWorker r0 = r0.f34033b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super M5.k> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.work.CoroutineWorker$b r0 = (androidx.work.CoroutineWorker.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f34032a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f34032a = r2
                androidx.work.CoroutineWorker r4 = r3.f34033b
                java.lang.Object r3 = r4.getForegroundInfo(r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.work.CoroutineWorker$startWork$1", f = "CoroutineWorker.kt", l = {67}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super androidx.work.c.a>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.work.CoroutineWorker f34035b;

        public c(androidx.work.CoroutineWorker r1, kotlin.coroutines.Continuation<? super androidx.work.CoroutineWorker.c> r2) {
                r0 = this;
                r0.f34035b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                androidx.work.CoroutineWorker$c r1 = new androidx.work.CoroutineWorker$c
                androidx.work.CoroutineWorker r0 = r0.f34035b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super androidx.work.c.a> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.work.CoroutineWorker$c r0 = (androidx.work.CoroutineWorker.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f34034a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f34034a = r2
                androidx.work.CoroutineWorker r4 = r3.f34035b
                java.lang.Object r3 = r4.doWork(r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                return r3
        }
    }

    public CoroutineWorker(android.content.Context r2, androidx.work.WorkerParameters r3) {
            r1 = this;
            java.lang.String r0 = "appContext"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            r1.params = r3
            androidx.work.CoroutineWorker$a r2 = androidx.work.CoroutineWorker.a.f34030b
            r1.coroutineContext = r2
            return
    }

    @p020ai.InterfaceC2824d
    public static /* synthetic */ void getCoroutineContext$annotations() {
            return
    }

    public static /* synthetic */ java.lang.Object getForegroundInfo$suspendImpl(androidx.work.CoroutineWorker r0, kotlin.coroutines.Continuation<? super M5.k> r1) {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Not implemented"
            r0.<init>(r1)
            throw r0
    }

    public abstract java.lang.Object doWork(kotlin.coroutines.Continuation<? super androidx.work.c.a> r1);

    public Nj.C getCoroutineContext() {
            r0 = this;
            Nj.C r0 = r0.coroutineContext
            return r0
    }

    public java.lang.Object getForegroundInfo(kotlin.coroutines.Continuation<? super M5.k> r1) {
            r0 = this;
            java.lang.Object r0 = getForegroundInfo$suspendImpl(r0, r1)
            return r0
    }

    @Override // androidx.work.c
    public final Zf.q<M5.k> getForegroundInfoAsync() {
            r3 = this;
            Nj.C r0 = r3.getCoroutineContext()
            Nj.t0 r1 = Nj.C1727u0.c()
            ei.e r0 = r0.plus(r1)
            androidx.work.CoroutineWorker$b r1 = new androidx.work.CoroutineWorker$b
            r2 = 0
            r1.<init>(r3, r2)
            T1.c$d r3 = M5.q.b(r0, r1)
            return r3
    }

    @Override // androidx.work.c
    public final void onStopped() {
            r0 = this;
            super.onStopped()
            return
    }

    public final java.lang.Object setForeground(M5.k r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Zf.q r0 = r0.setForegroundAsync(r1)
            java.lang.String r1 = "setForegroundAsync(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = p221k8.V.b(r0, r2)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto L12
            return r0
        L12:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public final java.lang.Object setProgress(androidx.work.b r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Zf.q r0 = r0.setProgressAsync(r1)
            java.lang.String r1 = "setProgressAsync(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = p221k8.V.b(r0, r2)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto L12
            return r0
        L12:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // androidx.work.c
    public final Zf.q<androidx.work.c.a> startWork() {
            r3 = this;
            Nj.C r0 = r3.getCoroutineContext()
            androidx.work.CoroutineWorker$a r1 = androidx.work.CoroutineWorker.a.f34030b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L11
            Nj.C r0 = r3.getCoroutineContext()
            goto L15
        L11:
            androidx.work.WorkerParameters r0 = r3.params
            Nj.C r0 = r0.f34042g
        L15:
            kotlin.jvm.internal.l.d(r0)
            Nj.t0 r1 = Nj.C1727u0.c()
            ei.e r0 = r0.plus(r1)
            androidx.work.CoroutineWorker$c r1 = new androidx.work.CoroutineWorker$c
            r2 = 0
            r1.<init>(r3, r2)
            T1.c$d r3 = M5.q.b(r0, r1)
            return r3
    }
}
