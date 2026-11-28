package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B1\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00018\u0000H¦@¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010$\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'\u0082\u0001\u0002()¨\u0006*"}, d2 = {"Landroidx/room/RoomTrackingLiveData;", "T", "Landroidx/lifecycle/H;", "Landroidx/room/w;", "database", "Landroidx/room/i;", "container", "", "inTransaction", "", "", "tableNames", "<init>", "(Landroidx/room/w;Landroidx/room/i;Z[Ljava/lang/String;)V", "", "refresh", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidated", "()V", "compute", "onActive", "onInactive", "Landroidx/room/w;", "getDatabase", "()Landroidx/room/w;", "Landroidx/room/i;", "Z", "getInTransaction", "()Z", "Landroidx/room/j$a;", "observer", "Landroidx/room/j$a;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "invalid", "Ljava/util/concurrent/atomic/AtomicBoolean;", "computing", "registeredObserver", "Lei/e;", "launchContext", "Lei/e;", "Landroidx/room/RoomCallableTrackingLiveData;", "Landroidx/room/RoomLambdaTrackingLiveData;", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RoomTrackingLiveData<T> extends androidx.lifecycle.H<T> {
    private final java.util.concurrent.atomic.AtomicBoolean computing;
    private final androidx.room.C2975i container;
    private final androidx.room.w database;
    private final boolean inTransaction;
    private final java.util.concurrent.atomic.AtomicBoolean invalid;
    private final p108ei.e launchContext;
    private final androidx.room.C2976j.a observer;
    private final java.util.concurrent.atomic.AtomicBoolean registeredObserver;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.RoomTrackingLiveData$invalidated$1", f = "RoomTrackingLiveData.android.kt", l = {113}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.room.RoomTrackingLiveData<T> f33696b;

        public a(androidx.room.RoomTrackingLiveData<T> r1, kotlin.coroutines.Continuation<? super androidx.room.RoomTrackingLiveData.a> r2) {
                r0 = this;
                r0.f33696b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                androidx.room.RoomTrackingLiveData$a r1 = new androidx.room.RoomTrackingLiveData$a
                androidx.room.RoomTrackingLiveData<T> r0 = r0.f33696b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.room.RoomTrackingLiveData$a r0 = (androidx.room.RoomTrackingLiveData.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f33695a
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
                r3.f33695a = r2
                androidx.room.RoomTrackingLiveData<T> r4 = r3.f33696b
                java.lang.Object r3 = androidx.room.RoomTrackingLiveData.access$refresh(r4, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends androidx.room.C2976j.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.room.RoomTrackingLiveData<T> f33697b;

        public b(java.lang.String[] r1, androidx.room.RoomTrackingLiveData<T> r2) {
                r0 = this;
                r0.f33697b = r2
                r0.<init>(r1)
                return
        }

        @Override // androidx.room.C2976j.a
        public final void a(java.util.Set<java.lang.String> r3) {
                r2 = this;
                java.lang.String r0 = "tables"
                kotlin.jvm.internal.l.g(r3, r0)
                r.c r3 = p349r.c.h1()
                androidx.room.C r0 = new androidx.room.C
                androidx.room.RoomTrackingLiveData<T> r2 = r2.f33697b
                r1 = 0
                r0.<init>(r2, r1)
                r.d r2 = r3.f74652b
                boolean r2 = r2.h1()
                if (r2 == 0) goto L1d
                r0.run()
                return
            L1d:
                r3.i1(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.RoomTrackingLiveData", f = "RoomTrackingLiveData.android.kt", l = {82}, m = "refresh")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.room.RoomTrackingLiveData f33698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f33700c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.room.RoomTrackingLiveData<T> f33701d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33702e;

        public c(androidx.room.RoomTrackingLiveData<T> r1, kotlin.coroutines.Continuation<? super androidx.room.RoomTrackingLiveData.c> r2) {
                r0 = this;
                r0.f33701d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f33700c = r2
                int r2 = r1.f33702e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f33702e = r2
                androidx.room.RoomTrackingLiveData<T> r2 = r1.f33701d
                java.lang.Object r1 = androidx.room.RoomTrackingLiveData.access$refresh(r2, r1)
                return r1
        }
    }

    private RoomTrackingLiveData(androidx.room.w r1, androidx.room.C2975i r2, boolean r3, java.lang.String[] r4) {
            r0 = this;
            r0.<init>()
            r0.database = r1
            r0.inTransaction = r3
            androidx.room.RoomTrackingLiveData$b r2 = new androidx.room.RoomTrackingLiveData$b
            r2.<init>(r4, r0)
            r0.observer = r2
            java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
            r4 = 1
            r2.<init>(r4)
            r0.invalid = r2
            java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
            r4 = 0
            r2.<init>(r4)
            r0.computing = r2
            java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
            r2.<init>(r4)
            r0.registeredObserver = r2
            boolean r2 = r1.inCompatibilityMode$room_runtime_release()
            if (r2 == 0) goto L37
            if (r3 == 0) goto L32
            ei.e r1 = r1.getTransactionContext$room_runtime_release()
            goto L39
        L32:
            ei.e r1 = r1.getQueryContext()
            goto L39
        L37:
            ei.f r1 = p108ei.f.f57341a
        L39:
            r0.launchContext = r1
            return
    }

    public /* synthetic */ RoomTrackingLiveData(androidx.room.w r1, androidx.room.C2975i r2, boolean r3, java.lang.String[] r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ void access$invalidated(androidx.room.RoomTrackingLiveData r0) {
            r0.invalidated()
            return
    }

    public static final /* synthetic */ java.lang.Object access$refresh(androidx.room.RoomTrackingLiveData r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.refresh(r1)
            return r0
    }

    private final void invalidated() {
            r4 = this;
            boolean r0 = r4.hasActiveObservers()
            java.util.concurrent.atomic.AtomicBoolean r1 = r4.invalid
            r2 = 0
            r3 = 1
            boolean r1 = r1.compareAndSet(r2, r3)
            if (r1 == 0) goto L22
            if (r0 == 0) goto L22
            androidx.room.w r0 = r4.database
            Nj.G r0 = r0.getCoroutineScope()
            ei.e r1 = r4.launchContext
            androidx.room.RoomTrackingLiveData$a r2 = new androidx.room.RoomTrackingLiveData$a
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
        L22:
            return
    }

    private final java.lang.Object refresh(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r7 = this;
            boolean r0 = r8 instanceof androidx.room.RoomTrackingLiveData.c
            if (r0 == 0) goto L13
            r0 = r8
            androidx.room.RoomTrackingLiveData$c r0 = (androidx.room.RoomTrackingLiveData.c) r0
            int r1 = r0.f33702e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33702e = r1
            goto L18
        L13:
            androidx.room.RoomTrackingLiveData$c r0 = new androidx.room.RoomTrackingLiveData$c
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f33700c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f33702e
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L3a
            if (r2 != r5) goto L32
            int r7 = r0.f33699b
            androidx.room.RoomTrackingLiveData r2 = r0.f33698a
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            goto L73
        L2d:
            r7 = move-exception
            goto L9d
        L30:
            r7 = move-exception
            goto L8a
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            p020ai.r.b(r8)
            java.util.concurrent.atomic.AtomicBoolean r8 = r7.registeredObserver
            boolean r8 = r8.compareAndSet(r4, r5)
            if (r8 == 0) goto L68
            androidx.room.w r8 = r7.database
            androidx.room.j r8 = r8.getInvalidationTracker()
            androidx.room.j$a r2 = r7.observer
            r8.getClass()
            java.lang.String r6 = "observer"
            kotlin.jvm.internal.l.g(r2, r6)
            androidx.room.T r6 = new androidx.room.T
            r6.<init>(r8, r2)
            boolean r2 = r8.a(r6)
            if (r2 == 0) goto L68
            androidx.room.k r2 = new androidx.room.k
            r2.<init>(r8, r3)
            p116f5.o.a(r2)
        L68:
            java.util.concurrent.atomic.AtomicBoolean r8 = r7.computing
            boolean r8 = r8.compareAndSet(r4, r5)
            r2 = r7
            if (r8 == 0) goto La3
            r8 = r3
            r7 = r4
        L73:
            java.util.concurrent.atomic.AtomicBoolean r6 = r2.invalid     // Catch: java.lang.Throwable -> L2d
            boolean r6 = r6.compareAndSet(r5, r4)     // Catch: java.lang.Throwable -> L2d
            if (r6 == 0) goto L92
            r0.f33698a = r2     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            r0.f33699b = r5     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            r0.f33702e = r5     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            java.lang.Object r8 = r2.compute(r0)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            if (r8 != r1) goto L88
            return r1
        L88:
            r7 = r5
            goto L73
        L8a:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L2d
            java.lang.String r0 = "Exception while computing database live data."
            r8.<init>(r0, r7)     // Catch: java.lang.Throwable -> L2d
            throw r8     // Catch: java.lang.Throwable -> L2d
        L92:
            if (r7 == 0) goto L97
            r2.postValue(r8)     // Catch: java.lang.Throwable -> L2d
        L97:
            java.util.concurrent.atomic.AtomicBoolean r8 = r2.computing
            r8.set(r4)
            goto La4
        L9d:
            java.util.concurrent.atomic.AtomicBoolean r8 = r2.computing
            r8.set(r4)
            throw r7
        La3:
            r7 = r4
        La4:
            if (r7 == 0) goto Lb1
            java.util.concurrent.atomic.AtomicBoolean r7 = r2.invalid
            boolean r7 = r7.get()
            if (r7 != 0) goto Laf
            goto Lb1
        Laf:
            r7 = r2
            goto L68
        Lb1:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    public abstract java.lang.Object compute(kotlin.coroutines.Continuation<? super T> r1);

    public final androidx.room.w getDatabase() {
            r0 = this;
            androidx.room.w r0 = r0.database
            return r0
    }

    public final boolean getInTransaction() {
            r0 = this;
            boolean r0 = r0.inTransaction
            return r0
    }

    @Override // androidx.lifecycle.H
    public void onActive() {
            r0 = this;
            super.onActive()
            r0 = 0
            throw r0
    }

    @Override // androidx.lifecycle.H
    public void onInactive() {
            r0 = this;
            super.onInactive()
            r0 = 0
            throw r0
    }
}
