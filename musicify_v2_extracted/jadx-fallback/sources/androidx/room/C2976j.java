package androidx.room;

/* JADX INFO: renamed from: androidx.room.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2976j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.room.w f33751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String[] f33752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.room.I f33753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashMap f33754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.locks.ReentrantLock f33755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Sa.r f33756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Sa.C2144s f33757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.content.Intent f33758h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.room.C2981o f33759i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.Object f33760j;

    /* JADX INFO: renamed from: androidx.room.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String[] f33761a;

        public a(java.lang.String[] r2) {
                r1 = this;
                java.lang.String r0 = "tables"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f33761a = r2
                return
        }

        public abstract void a(java.util.Set<java.lang.String> r1);
    }

    /* JADX INFO: renamed from: androidx.room.j$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.InvalidationTracker$removeObserver$1", f = "InvalidationTracker.android.kt", l = {310}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.room.C2976j f33763b;

        public b(androidx.room.C2976j r1, kotlin.coroutines.Continuation<? super androidx.room.C2976j.b> r2) {
                r0 = this;
                r0.f33763b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                androidx.room.j$b r1 = new androidx.room.j$b
                androidx.room.j r0 = r0.f33763b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.room.j$b r0 = (androidx.room.C2976j.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f33762a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                androidx.room.j r4 = r3.f33763b
                androidx.room.I r4 = r4.f33753c
                r3.f33762a = r2
                java.lang.Object r3 = r4.f(r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public C2976j(androidx.room.w r11, java.util.LinkedHashMap r12, java.util.LinkedHashMap r13, java.lang.String... r14) {
            r10 = this;
            r10.<init>()
            r10.f33751a = r11
            r7 = r14
            r10.f33752b = r7
            androidx.room.I r8 = new androidx.room.I
            boolean r9 = r11.getUseTempTrackingTable$room_runtime_release()
            androidx.room.l r0 = new androidx.room.l
            java.lang.String r5 = "notifyInvalidatedObservers(Ljava/util/Set;)V"
            r6 = 0
            r1 = 1
            java.lang.Class<androidx.room.j> r3 = androidx.room.C2976j.class
            java.lang.String r4 = "notifyInvalidatedObservers"
            r2 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1 = r11
            r2 = r12
            r3 = r13
            r6 = r0
            r4 = r7
            r0 = r8
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r10.f33753c = r0
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r10.f33754d = r1
            java.util.concurrent.locks.ReentrantLock r1 = new java.util.concurrent.locks.ReentrantLock
            r1.<init>()
            r10.f33755e = r1
            Sa.r r1 = new Sa.r
            r2 = 1
            r1.<init>(r10, r2)
            r10.f33756f = r1
            Sa.s r1 = new Sa.s
            r2 = 2
            r1.<init>(r10, r2)
            r10.f33757g = r1
            java.util.IdentityHashMap r1 = new java.util.IdentityHashMap
            r1.<init>()
            java.util.Set r1 = java.util.Collections.newSetFromMap(r1)
            java.lang.String r2 = "newSetFromMap(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r10.f33760j = r1
            N5.B r1 = new N5.B
            r2 = 4
            r1.<init>(r10, r2)
            r0.f33632k = r1
            return
    }

    public final boolean a(androidx.room.C2976j.a r6) {
            r5 = this;
            java.lang.String[] r0 = r6.f33761a
            androidx.room.I r1 = r5.f33753c
            kotlin.Pair r0 = r1.g(r0)
            java.lang.Object r2 = r0.component1()
            java.lang.String[] r2 = (java.lang.String[]) r2
            java.lang.Object r0 = r0.component2()
            int[] r0 = (int[]) r0
            androidx.room.r r3 = new androidx.room.r
            r3.<init>(r6, r0, r2)
            java.util.concurrent.locks.ReentrantLock r2 = r5.f33755e
            r2.lock()
            java.util.LinkedHashMap r5 = r5.f33754d
            boolean r4 = r5.containsKey(r6)     // Catch: java.lang.Throwable -> L2d
            if (r4 == 0) goto L2f
            java.lang.Object r5 = p042bi.H.q(r6, r5)     // Catch: java.lang.Throwable -> L2d
            androidx.room.r r5 = (androidx.room.r) r5     // Catch: java.lang.Throwable -> L2d
            goto L35
        L2d:
            r5 = move-exception
            goto L46
        L2f:
            java.lang.Object r5 = r5.put(r6, r3)     // Catch: java.lang.Throwable -> L2d
            androidx.room.r r5 = (androidx.room.r) r5     // Catch: java.lang.Throwable -> L2d
        L35:
            r2.unlock()
            if (r5 != 0) goto L44
            androidx.room.p r5 = r1.f33629h
            boolean r5 = r5.a(r0)
            if (r5 == 0) goto L44
            r5 = 1
            return r5
        L44:
            r5 = 0
            return r5
        L46:
            r2.unlock()
            throw r5
    }

    public final void b(androidx.room.C2976j.a r3) {
            r2 = this;
            java.lang.String r0 = "observer"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.concurrent.locks.ReentrantLock r0 = r2.f33755e
            r0.lock()
            java.util.LinkedHashMap r1 = r2.f33754d     // Catch: java.lang.Throwable -> L35
            java.lang.Object r3 = r1.remove(r3)     // Catch: java.lang.Throwable -> L35
            androidx.room.r r3 = (androidx.room.r) r3     // Catch: java.lang.Throwable -> L35
            r0.unlock()
            if (r3 == 0) goto L34
            androidx.room.I r0 = r2.f33753c
            r0.getClass()
            java.lang.String r1 = "tableIds"
            int[] r3 = r3.f33801b
            kotlin.jvm.internal.l.g(r3, r1)
            androidx.room.p r0 = r0.f33629h
            boolean r3 = r0.b(r3)
            if (r3 == 0) goto L34
            androidx.room.j$b r3 = new androidx.room.j$b
            r0 = 0
            r3.<init>(r2, r0)
            p116f5.o.a(r3)
        L34:
            return
        L35:
            r2 = move-exception
            r0.unlock()
            throw r2
    }

    public final java.lang.Object c(p150gi.i r3) {
            r2 = this;
            androidx.room.w r0 = r2.f33751a
            boolean r1 = r0.inCompatibilityMode$room_runtime_release()
            if (r1 == 0) goto L11
            boolean r0 = r0.isOpenInternal()
            if (r0 != 0) goto L11
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L11:
            androidx.room.I r2 = r2.f33753c
            java.lang.Object r2 = r2.f(r3)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L1c
            return r2
        L1c:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
