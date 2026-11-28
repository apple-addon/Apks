package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1", f = "InvalidationTracker.kt", l = {413, 420}, m = "invokeSuspend")
public final class M extends p150gi.i implements p308oi.p<androidx.room.G, kotlin.coroutines.Continuation<? super java.util.Set<? extends java.lang.Integer>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f33659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.room.I f33660c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1$1", f = "InvalidationTracker.kt", l = {421}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<androidx.room.F<java.util.Set<? extends java.lang.Integer>>, kotlin.coroutines.Continuation<? super java.util.Set<? extends java.lang.Integer>>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f33662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.room.I f33663c;

        public a(androidx.room.I r1, kotlin.coroutines.Continuation<? super androidx.room.M.a> r2) {
                r0 = this;
                r0.f33663c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                androidx.room.M$a r0 = new androidx.room.M$a
                androidx.room.I r1 = r1.f33663c
                r0.<init>(r1, r3)
                r0.f33662b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(androidx.room.F<java.util.Set<? extends java.lang.Integer>> r1, kotlin.coroutines.Continuation<? super java.util.Set<? extends java.lang.Integer>> r2) {
                r0 = this;
                androidx.room.F r1 = (androidx.room.F) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.room.M$a r0 = (androidx.room.M.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f33661a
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
                java.lang.Object r4 = r3.f33662b
                androidx.room.F r4 = (androidx.room.F) r4
                r3.f33661a = r2
                androidx.room.I r1 = r3.f33663c
                java.lang.Object r3 = androidx.room.I.a(r1, r4, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                return r3
        }
    }

    public M(androidx.room.I r1, kotlin.coroutines.Continuation<? super androidx.room.M> r2) {
            r0 = this;
            r0.f33660c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            androidx.room.M r0 = new androidx.room.M
            androidx.room.I r1 = r1.f33660c
            r0.<init>(r1, r3)
            r0.f33659b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(androidx.room.G r1, kotlin.coroutines.Continuation<? super java.util.Set<? extends java.lang.Integer>> r2) {
            r0 = this;
            androidx.room.G r1 = (androidx.room.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.room.M r0 = (androidx.room.M) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f33658a
            bi.z r2 = p042bi.z.f36260a
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r8)     // Catch: android.database.SQLException -> L56
            goto L53
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            java.lang.Object r1 = r7.f33659b
            androidx.room.G r1 = (androidx.room.G) r1
            p020ai.r.b(r8)
            goto L35
        L22:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f33659b
            r1 = r8
            androidx.room.G r1 = (androidx.room.G) r1
            r7.f33659b = r1
            r7.f33658a = r4
            java.lang.Object r8 = r1.b(r7)
            if (r8 != r0) goto L35
            goto L52
        L35:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L3e
            goto L56
        L3e:
            androidx.room.G$a r8 = androidx.room.G.a.IMMEDIATE     // Catch: android.database.SQLException -> L56
            androidx.room.M$a r4 = new androidx.room.M$a     // Catch: android.database.SQLException -> L56
            androidx.room.I r5 = r7.f33660c     // Catch: android.database.SQLException -> L56
            r6 = 0
            r4.<init>(r5, r6)     // Catch: android.database.SQLException -> L56
            r7.f33659b = r6     // Catch: android.database.SQLException -> L56
            r7.f33658a = r3     // Catch: android.database.SQLException -> L56
            java.lang.Object r8 = r1.a(r8, r4, r7)     // Catch: android.database.SQLException -> L56
            if (r8 != r0) goto L53
        L52:
            return r0
        L53:
            java.util.Set r8 = (java.util.Set) r8     // Catch: android.database.SQLException -> L56
            return r8
        L56:
            return r2
    }
}
