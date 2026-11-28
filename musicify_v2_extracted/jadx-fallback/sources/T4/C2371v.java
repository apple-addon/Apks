package T4;

/* JADX INFO: renamed from: T4.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.FlowExtKt$simpleScan$1", f = "FlowExt.kt", l = {54, 55}, m = "invokeSuspend")
public final class C2371v extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.F f21107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f21109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Qj.C1849y f21110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.G.b f21111e;

    /* JADX INFO: renamed from: T4.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<java.lang.Object> f21112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.G.b f21113b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h<java.lang.Object> f21114c;

        /* JADX INFO: renamed from: T4.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.paging.FlowExtKt$simpleScan$1$1", f = "FlowExt.kt", l = {56, 57}, m = "emit")
        public static final class C0218a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public T4.C2371v.a f21115a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public kotlin.jvm.internal.F f21116b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f21117c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ T4.C2371v.a<T> f21118d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f21119e;

            public C0218a(T4.C2371v.a<? super T> r1, kotlin.coroutines.Continuation<? super T4.C2371v.a.C0218a> r2) {
                    r0 = this;
                    r0.f21118d = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f21117c = r2
                    int r2 = r1.f21119e
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f21119e = r2
                    T4.v$a<T> r2 = r1.f21118d
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(kotlin.jvm.internal.F r1, androidx.paging.G.b r2, Qj.InterfaceC1833h r3) {
                r0 = this;
                r0.<init>()
                r0.f21112a = r1
                r0.f21113b = r2
                r0.f21114c = r3
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(T r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
                r6 = this;
                boolean r0 = r8 instanceof T4.C2371v.a.C0218a
                if (r0 == 0) goto L13
                r0 = r8
                T4.v$a$a r0 = (T4.C2371v.a.C0218a) r0
                int r1 = r0.f21119e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f21119e = r1
                goto L18
            L13:
                T4.v$a$a r0 = new T4.v$a$a
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.f21117c
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f21119e
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3a
                if (r2 == r4) goto L32
                if (r2 != r3) goto L2a
                p020ai.r.b(r8)
                goto L6a
            L2a:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L32:
                kotlin.jvm.internal.F r6 = r0.f21116b
                T4.v$a r7 = r0.f21115a
                p020ai.r.b(r8)
                goto L54
            L3a:
                p020ai.r.b(r8)
                kotlin.jvm.internal.F<java.lang.Object> r8 = r6.f21112a
                T r2 = r8.f62969a
                r0.f21115a = r6
                r0.f21116b = r8
                r0.f21119e = r4
                androidx.paging.G$b r4 = r6.f21113b
                java.lang.Object r7 = r4.invoke(r2, r7, r0)
                if (r7 != r1) goto L50
                goto L69
            L50:
                r5 = r7
                r7 = r6
                r6 = r8
                r8 = r5
            L54:
                r6.f62969a = r8
                Qj.h<java.lang.Object> r6 = r7.f21114c
                kotlin.jvm.internal.F<java.lang.Object> r7 = r7.f21112a
                T r7 = r7.f62969a
                r8 = 0
                r0.f21115a = r8
                r0.f21116b = r8
                r0.f21119e = r3
                java.lang.Object r6 = r6.emit(r7, r0)
                if (r6 != r1) goto L6a
            L69:
                return r1
            L6a:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public C2371v(Qj.C1849y r1, androidx.paging.G.b r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f21110d = r1
            r0.f21111e = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            T4.v r0 = new T4.v
            Qj.y r1 = r2.f21110d
            androidx.paging.G$b r2 = r2.f21111e
            r0.<init>(r1, r2, r4)
            r0.f21109c = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            T4.v r0 = (T4.C2371v) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f21108b
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L23
            if (r1 == r4) goto L19
            if (r1 != r3) goto L11
            p020ai.r.b(r7)
            goto L55
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L19:
            kotlin.jvm.internal.F r1 = r6.f21107a
            java.lang.Object r4 = r6.f21109c
            Qj.h r4 = (Qj.InterfaceC1833h) r4
            p020ai.r.b(r7)
            goto L3f
        L23:
            p020ai.r.b(r7)
            java.lang.Object r7 = r6.f21109c
            Qj.h r7 = (Qj.InterfaceC1833h) r7
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            r1.f62969a = r2
            r6.f21109c = r7
            r6.f21107a = r1
            r6.f21108b = r4
            java.lang.Object r4 = r7.emit(r2, r6)
            if (r4 != r0) goto L3e
            goto L54
        L3e:
            r4 = r7
        L3f:
            T4.v$a r7 = new T4.v$a
            androidx.paging.G$b r5 = r6.f21111e
            r7.<init>(r1, r5, r4)
            r6.f21109c = r2
            r6.f21107a = r2
            r6.f21108b = r3
            Qj.y r1 = r6.f21110d
            java.lang.Object r6 = r1.collect(r7, r6)
            if (r6 != r0) goto L55
        L54:
            return r0
        L55:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
