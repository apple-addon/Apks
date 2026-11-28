package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PagedList$dispatchStateChangeAsync$1", f = "PagedList.kt", l = {}, m = "invokeSuspend")
public final class W extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.C2934g f20911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T4.D f20912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.AbstractC2950x f20913c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<java.lang.ref.WeakReference<p308oi.p<? super T4.D, ? super androidx.paging.AbstractC2950x, ? extends kotlin.Unit>>, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final T4.W.a f20914a = null;

        static {
                T4.W$a r0 = new T4.W$a
                r1 = 1
                r0.<init>(r1)
                T4.W.a.f20914a = r0
                return
        }

        @Override // p308oi.l
        public final java.lang.Boolean invoke(java.lang.ref.WeakReference<p308oi.p<? super T4.D, ? super androidx.paging.AbstractC2950x, ? extends kotlin.Unit>> r1) {
                r0 = this;
                java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.Object r0 = r1.get()
                if (r0 != 0) goto Lf
                r0 = 1
                goto L10
            Lf:
                r0 = 0
            L10:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    public W(androidx.paging.C2934g r1, T4.D r2, androidx.paging.AbstractC2950x r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f20911a = r1
            r0.f20912b = r2
            r0.f20913c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            T4.W r3 = new T4.W
            androidx.paging.g r0 = r2.f20911a
            T4.D r1 = r2.f20912b
            androidx.paging.x r2 = r2.f20913c
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            T4.W r0 = (T4.W) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            androidx.paging.g r4 = r3.f20911a
            java.util.ArrayList r4 = r4.f32613j
            T4.W$a r0 = T4.W.a.f20914a
            p042bi.s.K(r4, r0)
            java.util.Iterator r4 = r4.iterator()
        L12:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r4.next()
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r0 = r0.get()
            oi.p r0 = (p308oi.p) r0
            if (r0 == 0) goto L12
            T4.D r1 = r3.f20912b
            androidx.paging.x r2 = r3.f20913c
            r0.invoke(r1, r2)
            goto L12
        L2e:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
