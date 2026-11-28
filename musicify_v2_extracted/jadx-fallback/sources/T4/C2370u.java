package T4;

/* JADX INFO: renamed from: T4.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.FlowExtKt$simpleRunningReduce$1", f = "FlowExt.kt", l = {68}, m = "invokeSuspend")
public final class C2370u extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f21092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g<java.lang.Object> f21093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f21094d;

    /* JADX INFO: renamed from: T4.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<java.lang.Object> f21095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f21096b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h<T> f21097c;

        /* JADX INFO: renamed from: T4.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.paging.FlowExtKt$simpleRunningReduce$1$1", f = "FlowExt.kt", l = {73, 76}, m = "emit")
        public static final class C0217a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public T4.C2370u.a f21098a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public kotlin.jvm.internal.F f21099b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f21100c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ T4.C2370u.a<T> f21101d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f21102e;

            public C0217a(T4.C2370u.a<? super T> r1, kotlin.coroutines.Continuation<? super T4.C2370u.a.C0217a> r2) {
                    r0 = this;
                    r0.f21101d = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f21100c = r2
                    int r2 = r1.f21102e
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f21102e = r2
                    T4.u$a<T> r2 = r1.f21101d
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(kotlin.jvm.internal.F<java.lang.Object> r1, p308oi.q<? super T, ? super T, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r2, Qj.InterfaceC1833h<? super T> r3) {
                r0 = this;
                r0.<init>()
                r0.f21095a = r1
                gi.i r2 = (p150gi.i) r2
                r0.f21096b = r2
                r0.f21097c = r3
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(T r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
                r7 = this;
                boolean r0 = r9 instanceof T4.C2370u.a.C0217a
                if (r0 == 0) goto L13
                r0 = r9
                T4.u$a$a r0 = (T4.C2370u.a.C0217a) r0
                int r1 = r0.f21102e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f21102e = r1
                goto L18
            L13:
                T4.u$a$a r0 = new T4.u$a$a
                r0.<init>(r7, r9)
            L18:
                java.lang.Object r9 = r0.f21100c
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f21102e
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3a
                if (r2 == r4) goto L32
                if (r2 != r3) goto L2a
                p020ai.r.b(r9)
                goto L73
            L2a:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L32:
                kotlin.jvm.internal.F r7 = r0.f21099b
                T4.u$a r8 = r0.f21098a
                p020ai.r.b(r9)
                goto L59
            L3a:
                p020ai.r.b(r9)
                kotlin.jvm.internal.F<java.lang.Object> r9 = r7.f21095a
                T r2 = r9.f62969a
                java.lang.Object r5 = T4.C2373x.f21134a
                if (r2 != r5) goto L46
                goto L5d
            L46:
                r0.f21098a = r7
                r0.f21099b = r9
                r0.f21102e = r4
                gi.i r4 = r7.f21096b
                java.lang.Object r8 = r4.invoke(r2, r8, r0)
                if (r8 != r1) goto L55
                goto L72
            L55:
                r6 = r8
                r8 = r7
                r7 = r9
                r9 = r6
            L59:
                r6 = r9
                r9 = r7
                r7 = r8
                r8 = r6
            L5d:
                r9.f62969a = r8
                Qj.h<T> r8 = r7.f21097c
                kotlin.jvm.internal.F<java.lang.Object> r7 = r7.f21095a
                T r7 = r7.f62969a
                r9 = 0
                r0.f21098a = r9
                r0.f21099b = r9
                r0.f21102e = r3
                java.lang.Object r7 = r8.emit(r7, r0)
                if (r7 != r1) goto L73
            L72:
                return r1
            L73:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public C2370u(Qj.InterfaceC1832g<java.lang.Object> r1, p308oi.q<java.lang.Object, java.lang.Object, ? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super T4.C2370u> r3) {
            r0 = this;
            r0.f21093c = r1
            gi.i r2 = (p150gi.i) r2
            r0.f21094d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            T4.u r0 = new T4.u
            gi.i r1 = r2.f21094d
            Qj.g<java.lang.Object> r2 = r2.f21093c
            r0.<init>(r2, r1, r4)
            r0.f21092b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            T4.u r0 = (T4.C2370u) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f21091a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L37
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f21092b
            Qj.h r6 = (Qj.InterfaceC1833h) r6
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            java.lang.Object r3 = T4.C2373x.f21134a
            r1.f62969a = r3
            T4.u$a r3 = new T4.u$a
            gi.i r4 = r5.f21094d
            r3.<init>(r1, r4, r6)
            r5.f21091a = r2
            Qj.g<java.lang.Object> r6 = r5.f21093c
            java.lang.Object r5 = r6.collect(r3, r5)
            if (r5 != r0) goto L37
            return r0
        L37:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
