package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J<T> implements androidx.lifecycle.I<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.CoroutineLiveData<T> f31450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p108ei.e f31451b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.lifecycle.LiveDataScopeImpl$emit$2", f = "CoroutineLiveData.kt", l = {100}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.J<T> f31453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ T f31454c;

        public a(androidx.lifecycle.J<T> r1, T r2, kotlin.coroutines.Continuation<? super androidx.lifecycle.J.a> r3) {
                r0 = this;
                r0.f31453b = r1
                r0.f31454c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                androidx.lifecycle.J$a r2 = new androidx.lifecycle.J$a
                androidx.lifecycle.J<T> r0 = r1.f31453b
                T r1 = r1.f31454c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.lifecycle.J$a r0 = (androidx.lifecycle.J.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f31452a
                androidx.lifecycle.J<T> r2 = r4.f31453b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L25
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                androidx.lifecycle.CoroutineLiveData<T> r5 = r2.f31450a
                r4.f31452a = r3
                java.lang.Object r5 = r5.clearSource$lifecycle_livedata(r4)
                if (r5 != r0) goto L25
                return r0
            L25:
                androidx.lifecycle.CoroutineLiveData<T> r5 = r2.f31450a
                T r4 = r4.f31454c
                r5.setValue(r4)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public J(androidx.lifecycle.CoroutineLiveData<T> r2, p108ei.e r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f31450a = r2
            Xj.c r2 = Nj.Y.f13596a
            Oj.e r2 = Uj.q.f22955a
            Oj.e r2 = r2.z0()
            ei.e r2 = r3.plus(r2)
            r1.f31451b = r2
            return
    }

    @Override // androidx.lifecycle.I
    @android.annotation.SuppressLint({"NullSafeMutableLiveData"})
    public final java.lang.Object emit(T r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            androidx.lifecycle.J$a r0 = new androidx.lifecycle.J$a
            r1 = 0
            r0.<init>(r2, r3, r1)
            ei.e r2 = r2.f31451b
            java.lang.Object r2 = Nj.C1699g.f(r2, r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L11
            return r2
        L11:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
