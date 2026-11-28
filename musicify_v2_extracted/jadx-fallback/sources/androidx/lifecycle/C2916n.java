package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2916n {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.lifecycle.n$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", f = "FlowLiveData.kt", l = {105, 106, 108}, m = "invokeSuspend", v = 1)
    public static final class a<T> extends p150gi.i implements p308oi.p<Pj.t<? super T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f31579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.H<T> f31580c;

        /* JADX INFO: renamed from: androidx.lifecycle.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1", f = "FlowLiveData.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class C0366a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.lifecycle.H<T> f31581a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ androidx.lifecycle.C2915m f31582b;

            public C0366a(androidx.lifecycle.H r1, androidx.lifecycle.C2915m r2, kotlin.coroutines.Continuation r3) {
                    r0 = this;
                    r0.f31581a = r1
                    r0.f31582b = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    androidx.lifecycle.n$a$a r2 = new androidx.lifecycle.n$a$a
                    androidx.lifecycle.m r0 = r1.f31582b
                    androidx.lifecycle.H<T> r1 = r1.f31581a
                    r2.<init>(r1, r0, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    androidx.lifecycle.n$a$a r0 = (androidx.lifecycle.C2916n.a.C0366a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    androidx.lifecycle.m r2 = r1.f31582b
                    androidx.lifecycle.H<T> r1 = r1.f31581a
                    r1.observeForever(r2)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.n$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2", f = "FlowLiveData.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.lifecycle.H<T> f31583a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ androidx.lifecycle.K<T> f31584b;

            public b(androidx.lifecycle.H<T> r1, androidx.lifecycle.K<T> r2, kotlin.coroutines.Continuation<? super androidx.lifecycle.C2916n.a.b> r3) {
                    r0 = this;
                    r0.f31583a = r1
                    r0.f31584b = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    androidx.lifecycle.n$a$b r2 = new androidx.lifecycle.n$a$b
                    androidx.lifecycle.H<T> r0 = r1.f31583a
                    androidx.lifecycle.K<T> r1 = r1.f31584b
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    androidx.lifecycle.n$a$b r0 = (androidx.lifecycle.C2916n.a.b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    androidx.lifecycle.H<T> r2 = r1.f31583a
                    androidx.lifecycle.K<T> r1 = r1.f31584b
                    r2.removeObserver(r1)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public a(androidx.lifecycle.H<T> r1, kotlin.coroutines.Continuation<? super androidx.lifecycle.C2916n.a> r2) {
                r0 = this;
                r0.f31580c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                androidx.lifecycle.n$a r0 = new androidx.lifecycle.n$a
                androidx.lifecycle.H<T> r1 = r1.f31580c
                r0.<init>(r1, r3)
                r0.f31579b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(java.lang.Object r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Pj.t r1 = (Pj.t) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.lifecycle.n$a r0 = (androidx.lifecycle.C2916n.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f31578a
                r2 = 0
                androidx.lifecycle.H<T> r3 = r8.f31580c
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L34
                if (r1 == r6) goto L2c
                if (r1 == r5) goto L22
                if (r1 == r4) goto L1a
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1a:
                java.lang.Object r8 = r8.f31579b
                java.lang.Throwable r8 = (java.lang.Throwable) r8
                p020ai.r.b(r9)
                goto L89
            L22:
                java.lang.Object r1 = r8.f31579b
                androidx.lifecycle.K r1 = (androidx.lifecycle.K) r1
                p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L2a
                goto L64
            L2a:
                r9 = move-exception
                goto L6a
            L2c:
                java.lang.Object r1 = r8.f31579b
                androidx.lifecycle.K r1 = (androidx.lifecycle.K) r1
                p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L2a
                goto L59
            L34:
                p020ai.r.b(r9)
                java.lang.Object r9 = r8.f31579b
                Pj.t r9 = (Pj.t) r9
                androidx.lifecycle.m r1 = new androidx.lifecycle.m
                r7 = 0
                r1.<init>(r9, r7)
                Xj.c r9 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L2a
                Oj.e r9 = Uj.q.f22955a     // Catch: java.lang.Throwable -> L2a
                Oj.e r9 = r9.z0()     // Catch: java.lang.Throwable -> L2a
                androidx.lifecycle.n$a$a r7 = new androidx.lifecycle.n$a$a     // Catch: java.lang.Throwable -> L2a
                r7.<init>(r3, r1, r2)     // Catch: java.lang.Throwable -> L2a
                r8.f31579b = r1     // Catch: java.lang.Throwable -> L2a
                r8.f31578a = r6     // Catch: java.lang.Throwable -> L2a
                java.lang.Object r9 = Nj.C1699g.f(r9, r7, r8)     // Catch: java.lang.Throwable -> L2a
                if (r9 != r0) goto L59
                goto L87
            L59:
                r8.f31579b = r1     // Catch: java.lang.Throwable -> L2a
                r8.f31578a = r5     // Catch: java.lang.Throwable -> L2a
                fi.a r9 = Nj.S.a(r8)     // Catch: java.lang.Throwable -> L2a
                if (r9 != r0) goto L64
                goto L87
            L64:
                ai.h r9 = new ai.h     // Catch: java.lang.Throwable -> L2a
                r9.<init>()     // Catch: java.lang.Throwable -> L2a
                throw r9     // Catch: java.lang.Throwable -> L2a
            L6a:
                Xj.c r5 = Nj.Y.f13596a
                Oj.e r5 = Uj.q.f22955a
                Oj.e r5 = r5.z0()
                Nj.C0 r6 = Nj.C0.f13560a
                ei.e r5 = r5.plus(r6)
                androidx.lifecycle.n$a$b r6 = new androidx.lifecycle.n$a$b
                r6.<init>(r3, r1, r2)
                r8.f31579b = r9
                r8.f31578a = r4
                java.lang.Object r8 = Nj.C1699g.f(r5, r6, r8)
                if (r8 != r0) goto L88
            L87:
                return r0
            L88:
                r8 = r9
            L89:
                throw r8
        }
    }

    public static final <T> Qj.InterfaceC1832g<T> a(androidx.lifecycle.H<T> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.n$a r0 = new androidx.lifecycle.n$a
            r1 = 0
            r0.<init>(r2, r1)
            Qj.b r2 = com.apple.android.music.library3.Q0.h(r0)
            r0 = -1
            Qj.g r2 = com.apple.android.music.library3.Q0.g(r2, r0)
            return r2
    }

    public static androidx.lifecycle.CoroutineLiveData b(Qj.InterfaceC1832g r3, p108ei.e r4, int r5) {
            r5 = r5 & 1
            if (r5 == 0) goto L6
            ei.f r4 = p108ei.f.f57341a
        L6:
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.l.g(r3, r5)
            java.lang.String r5 = "context"
            kotlin.jvm.internal.l.g(r4, r5)
            androidx.lifecycle.o r5 = new androidx.lifecycle.o
            r0 = 0
            r5.<init>(r3, r0)
            androidx.lifecycle.CoroutineLiveData r0 = new androidx.lifecycle.CoroutineLiveData
            r1 = 5000(0x1388, double:2.4703E-320)
            r0.<init>(r4, r1, r5)
            boolean r4 = r3 instanceof Qj.x0
            if (r4 == 0) goto L40
            r.c r4 = p349r.c.h1()
            r.d r4 = r4.f74652b
            boolean r4 = r4.h1()
            if (r4 == 0) goto L37
            Qj.x0 r3 = (Qj.x0) r3
            java.lang.Object r3 = r3.getValue()
            r0.setValue(r3)
            return r0
        L37:
            Qj.x0 r3 = (Qj.x0) r3
            java.lang.Object r3 = r3.getValue()
            r0.postValue(r3)
        L40:
            return r0
    }
}
