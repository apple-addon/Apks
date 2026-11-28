package p482xh;

/* JADX INFO: renamed from: xh.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", l = {718}, m = "invokeSuspend")
public final class C6863h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f84020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.n f84021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f84022d;

    /* JADX INFO: renamed from: xh.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<Nj.InterfaceC1721r0> f84023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Nj.G f84024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f84025c;

        /* JADX INFO: renamed from: xh.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", l = {724}, m = "invokeSuspend")
        public static final class C0890a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f84026a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p150gi.i f84027b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ java.lang.Object f84028c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Nj.G f84029d;

            public C0890a(p308oi.p<java.lang.Object, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, java.lang.Object r2, Nj.G r3, kotlin.coroutines.Continuation<? super p482xh.C6863h.a.C0890a> r4) {
                    r0 = this;
                    gi.i r1 = (p150gi.i) r1
                    r0.f84027b = r1
                    r0.f84028c = r2
                    r0.f84029d = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    xh.h$a$a r3 = new xh.h$a$a
                    gi.i r0 = r2.f84027b
                    java.lang.Object r1 = r2.f84028c
                    Nj.G r2 = r2.f84029d
                    r3.<init>(r0, r1, r2, r4)
                    return r3
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    xh.h$a$a r0 = (p482xh.C6863h.a.C0890a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f84026a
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
                    r3.f84026a = r2
                    gi.i r4 = r3.f84027b
                    java.lang.Object r1 = r3.f84028c
                    java.lang.Object r4 = r4.invoke(r1, r3)
                    if (r4 != r0) goto L25
                    return r0
                L25:
                    xh.a r4 = new xh.a
                    r4.<init>()
                    Nj.G r3 = r3.f84029d
                    Nj.H.d(r3, r4)
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        /* JADX INFO: renamed from: xh.h$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", l = {721}, m = "emit")
        public static final class b extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public p482xh.C6863h.a f84030a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public java.lang.Object f84031b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Nj.InterfaceC1721r0 f84032c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f84033d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ p482xh.C6863h.a<T> f84034e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f84035f;

            public b(p482xh.C6863h.a<? super T> r1, kotlin.coroutines.Continuation<? super p482xh.C6863h.a.b> r2) {
                    r0 = this;
                    r0.f84034e = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f84033d = r2
                    int r2 = r1.f84035f
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f84035f = r2
                    xh.h$a<T> r2 = r1.f84034e
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(kotlin.jvm.internal.F<Nj.InterfaceC1721r0> r1, Nj.G r2, p308oi.p<java.lang.Object, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3) {
                r0 = this;
                r0.<init>()
                r0.f84023a = r1
                r0.f84024b = r2
                gi.i r3 = (p150gi.i) r3
                r0.f84025c = r3
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                r5 = this;
                boolean r0 = r7 instanceof p482xh.C6863h.a.b
                if (r0 == 0) goto L13
                r0 = r7
                xh.h$a$b r0 = (p482xh.C6863h.a.b) r0
                int r1 = r0.f84035f
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f84035f = r1
                goto L18
            L13:
                xh.h$a$b r0 = new xh.h$a$b
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.f84033d
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f84035f
                r3 = 1
                if (r2 == 0) goto L33
                if (r2 != r3) goto L2b
                java.lang.Object r6 = r0.f84031b
                xh.h$a r5 = r0.f84030a
                p020ai.r.b(r7)
                goto L55
            L2b:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L33:
                p020ai.r.b(r7)
                kotlin.jvm.internal.F<Nj.r0> r7 = r5.f84023a
                T r7 = r7.f62969a
                Nj.r0 r7 = (Nj.InterfaceC1721r0) r7
                if (r7 == 0) goto L55
                xh.a r2 = new xh.a
                r2.<init>()
                r7.a(r2)
                r0.f84030a = r5
                r0.f84031b = r6
                r0.f84032c = r7
                r0.f84035f = r3
                java.lang.Object r7 = r7.L(r0)
                if (r7 != r1) goto L55
                return r1
            L55:
                kotlin.jvm.internal.F<Nj.r0> r7 = r5.f84023a
                Nj.I r0 = Nj.I.UNDISPATCHED
                xh.h$a$a r1 = new xh.h$a$a
                gi.i r2 = r5.f84025c
                Nj.G r5 = r5.f84024b
                r4 = 0
                r1.<init>(r2, r6, r5, r4)
                Nj.J0 r5 = Nj.C1699g.c(r5, r4, r0, r1, r3)
                r7.f62969a = r5
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public C6863h(p308oi.a<java.lang.Object> r1, p308oi.p<java.lang.Object, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super p482xh.C6863h> r3) {
            r0 = this;
            kotlin.jvm.internal.n r1 = (kotlin.jvm.internal.n) r1
            r0.f84021c = r1
            gi.i r2 = (p150gi.i) r2
            r0.f84022d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            xh.h r0 = new xh.h
            kotlin.jvm.internal.n r1 = r2.f84021c
            gi.i r2 = r2.f84022d
            r0.<init>(r1, r2, r4)
            r0.f84020b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            xh.h r0 = (p482xh.C6863h) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f84019a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L37
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            java.lang.Object r7 = r6.f84020b
            Nj.G r7 = (Nj.G) r7
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            kotlin.jvm.internal.n r3 = r6.f84021c
            Qj.m0 r3 = C4.f.l(r3)
            xh.h$a r4 = new xh.h$a
            gi.i r5 = r6.f84022d
            r4.<init>(r1, r7, r5)
            r6.f84019a = r2
            java.lang.Object r6 = r3.collect(r4, r6)
            if (r6 != r0) goto L37
            return r0
        L37:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
