package T4;

/* JADX INFO: renamed from: T4.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.FlowExtKt$simpleTransformLatest$1", f = "FlowExt.kt", l = {88}, m = "invokeSuspend")
public final class C2372w extends p150gi.i implements p308oi.p<T4.p0<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f21126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g<java.lang.Object> f21127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f21128d;

    /* JADX INFO: renamed from: T4.w$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.FlowExtKt$simpleTransformLatest$1$1", f = "FlowExt.kt", l = {89}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<java.lang.Object, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f21130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f21131c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ T4.C2363m<java.lang.Object> f21132d;

        public a(p308oi.q<? super Qj.InterfaceC1833h<java.lang.Object>, java.lang.Object, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, T4.C2363m<java.lang.Object> r2, kotlin.coroutines.Continuation<? super T4.C2372w.a> r3) {
                r0 = this;
                gi.i r1 = (p150gi.i) r1
                r0.f21131c = r1
                r0.f21132d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                T4.w$a r0 = new T4.w$a
                gi.i r1 = r2.f21131c
                T4.m<java.lang.Object> r2 = r2.f21132d
                r0.<init>(r1, r2, r4)
                r0.f21130b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(java.lang.Object r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                T4.w$a r0 = (T4.C2372w.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f21129a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.f21130b
                r3.f21129a = r2
                gi.i r1 = r3.f21131c
                T4.m<java.lang.Object> r2 = r3.f21132d
                java.lang.Object r3 = r1.invoke(r2, r4, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public C2372w(Qj.InterfaceC1832g<java.lang.Object> r1, p308oi.q<? super Qj.InterfaceC1833h<java.lang.Object>, java.lang.Object, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super T4.C2372w> r3) {
            r0 = this;
            r0.f21127c = r1
            gi.i r2 = (p150gi.i) r2
            r0.f21128d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            T4.w r0 = new T4.w
            Qj.g<java.lang.Object> r1 = r2.f21127c
            gi.i r2 = r2.f21128d
            r0.<init>(r1, r2, r4)
            r0.f21126b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(T4.p0<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            T4.p0 r1 = (T4.p0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            T4.w r0 = (T4.C2372w) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f21125a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L34
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f21126b
            T4.p0 r6 = (T4.p0) r6
            T4.m r1 = new T4.m
            r1.<init>(r6)
            T4.w$a r6 = new T4.w$a
            gi.i r3 = r5.f21128d
            r4 = 0
            r6.<init>(r3, r1, r4)
            r5.f21125a = r2
            Qj.g<java.lang.Object> r1 = r5.f21127c
            java.lang.Object r5 = com.apple.android.music.library3.Q0.k(r1, r6, r5)
            if (r5 != r0) goto L34
            return r0
        L34:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
