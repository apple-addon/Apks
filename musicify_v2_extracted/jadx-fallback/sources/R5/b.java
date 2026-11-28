package R5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.impl.constraints.controllers.BaseConstraintController$track$1", f = "ContraintControllers.kt", l = {63}, m = "invokeSuspend")
public final class b extends p150gi.i implements p308oi.p<Pj.t<? super Q5.b>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f16932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ R5.c<java.lang.Object> f16933c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Q5.a<java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ R5.c<java.lang.Object> f16934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Pj.t<Q5.b> f16935b;

        public a(R5.c<java.lang.Object> r1, Pj.t<? super Q5.b> r2) {
                r0 = this;
                r0.<init>()
                r0.f16934a = r1
                r0.f16935b = r2
                return
        }

        @Override // Q5.a
        public final void a(java.lang.Object r2) {
                r1 = this;
                R5.c<java.lang.Object> r0 = r1.f16934a
                boolean r2 = r0.d(r2)
                if (r2 == 0) goto L12
                Q5.b$b r2 = new Q5.b$b
                int r0 = r0.c()
                r2.<init>(r0)
                goto L14
            L12:
                Q5.b$a r2 = Q5.b.a.f15658a
            L14:
                Pj.t<Q5.b> r1 = r1.f16935b
                Pj.s r1 = r1.j()
                r1.e(r2)
                return
        }
    }

    public b(R5.c<java.lang.Object> r1, kotlin.coroutines.Continuation<? super R5.b> r2) {
            r0 = this;
            r0.f16933c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            R5.b r0 = new R5.b
            R5.c<java.lang.Object> r1 = r1.f16933c
            r0.<init>(r1, r3)
            r0.f16932b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Pj.t<? super Q5.b> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Pj.t r1 = (Pj.t) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            R5.b r0 = (R5.b) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f16931a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            goto L6e
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f16932b
            Pj.t r8 = (Pj.t) r8
            R5.b$a r1 = new R5.b$a
            R5.c<java.lang.Object> r3 = r7.f16933c
            r1.<init>(r3, r8)
            S5.i<T> r3 = r3.f16936a
            r3.getClass()
            java.lang.Object r4 = r3.f19130c
            monitor-enter(r4)
            java.util.LinkedHashSet<Q5.a<T>> r5 = r3.f19131d     // Catch: java.lang.Throwable -> L53
            boolean r5 = r5.add(r1)     // Catch: java.lang.Throwable -> L53
            if (r5 == 0) goto L5a
            java.util.LinkedHashSet<Q5.a<T>> r5 = r3.f19131d     // Catch: java.lang.Throwable -> L53
            int r5 = r5.size()     // Catch: java.lang.Throwable -> L53
            if (r5 != r2) goto L55
            java.lang.Object r5 = r3.a()     // Catch: java.lang.Throwable -> L53
            r3.f19132e = r5     // Catch: java.lang.Throwable -> L53
            M5.r r5 = M5.r.a()     // Catch: java.lang.Throwable -> L53
            int r6 = S5.j.f19133a     // Catch: java.lang.Throwable -> L53
            T r6 = r3.f19132e     // Catch: java.lang.Throwable -> L53
            java.util.Objects.toString(r6)     // Catch: java.lang.Throwable -> L53
            r5.getClass()     // Catch: java.lang.Throwable -> L53
            r3.c()     // Catch: java.lang.Throwable -> L53
            goto L55
        L53:
            r7 = move-exception
            goto L71
        L55:
            T r3 = r3.f19132e     // Catch: java.lang.Throwable -> L53
            r1.a(r3)     // Catch: java.lang.Throwable -> L53
        L5a:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L53
            monitor-exit(r4)
            R5.c<java.lang.Object> r3 = r7.f16933c
            R5.a r4 = new R5.a
            r5 = 0
            r4.<init>(r3, r5, r1)
            r7.f16931a = r2
            java.lang.Object r7 = Pj.r.a(r8, r4, r7)
            if (r7 != r0) goto L6e
            return r0
        L6e:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L71:
            monitor-exit(r4)
            throw r7
    }
}
