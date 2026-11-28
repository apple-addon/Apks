package T4;

/* JADX INFO: renamed from: T4.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.CancelableChannelFlowKt$cancelableChannelFlow$1", f = "CancelableChannelFlow.kt", l = {33}, m = "invokeSuspend")
public final class C2362l extends p150gi.i implements p308oi.p<T4.p0<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f21006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.C1725t0 f21007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f21008d;

    /* JADX INFO: renamed from: T4.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ T4.p0<java.lang.Object> f21009a;

        public a(T4.p0<java.lang.Object> r1) {
                r0 = this;
                r0.f21009a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Throwable r1) {
                r0 = this;
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                r1 = 0
                T4.p0<java.lang.Object> r0 = r0.f21009a
                r0.H(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public C2362l(Nj.C1725t0 r1, p308oi.p r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f21007c = r1
            gi.i r2 = (p150gi.i) r2
            r0.f21008d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            T4.l r0 = new T4.l
            Nj.t0 r1 = r2.f21007c
            gi.i r2 = r2.f21008d
            r0.<init>(r1, r2, r4)
            r0.f21006b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(T4.p0<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            T4.p0 r1 = (T4.p0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            T4.l r0 = (T4.C2362l) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f21005a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L31
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f21006b
            T4.p0 r5 = (T4.p0) r5
            T4.l$a r1 = new T4.l$a
            r1.<init>(r5)
            Nj.t0 r3 = r4.f21007c
            r3.G(r1)
            r4.f21005a = r2
            gi.i r1 = r4.f21008d
            java.lang.Object r4 = r1.invoke(r5, r4)
            if (r4 != r0) goto L31
            return r0
        L31:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
