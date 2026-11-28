package p466x0;

/* JADX INFO: renamed from: x0.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", l = {708}, m = "invokeSuspend")
public final class C6744m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f82633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<java.lang.Object> f82634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f82635d;

    /* JADX INFO: renamed from: x0.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<Nj.InterfaceC1721r0> f82636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Nj.G f82637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f82638c;

        /* JADX INFO: renamed from: x0.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", l = {715}, m = "invokeSuspend")
        public static final class C0880a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f82639a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p150gi.i f82640b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ java.lang.Object f82641c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Nj.G f82642d;

            public C0880a(p308oi.p<java.lang.Object, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, java.lang.Object r2, Nj.G r3, kotlin.coroutines.Continuation<? super p466x0.C6744m.a.C0880a> r4) {
                    r0 = this;
                    gi.i r1 = (p150gi.i) r1
                    r0.f82640b = r1
                    r0.f82641c = r2
                    r0.f82642d = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    x0.m$a$a r3 = new x0.m$a$a
                    gi.i r0 = r2.f82640b
                    java.lang.Object r1 = r2.f82641c
                    Nj.G r2 = r2.f82642d
                    r3.<init>(r0, r1, r2, r4)
                    return r3
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    x0.m$a$a r0 = (p466x0.C6744m.a.C0880a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f82639a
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
                    r3.f82639a = r2
                    gi.i r4 = r3.f82640b
                    java.lang.Object r1 = r3.f82641c
                    java.lang.Object r4 = r4.invoke(r1, r3)
                    if (r4 != r0) goto L25
                    return r0
                L25:
                    x0.h r4 = new x0.h
                    r4.<init>()
                    Nj.G r3 = r3.f82642d
                    Nj.H.d(r3, r4)
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        /* JADX INFO: renamed from: x0.m$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", l = {711}, m = "emit")
        public static final class b extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public java.lang.Object f82643a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Nj.InterfaceC1721r0 f82644b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f82645c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ p466x0.C6744m.a<T> f82646d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f82647e;

            public b(p466x0.C6744m.a<? super T> r1, kotlin.coroutines.Continuation<? super p466x0.C6744m.a.b> r2) {
                    r0 = this;
                    r0.f82646d = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f82645c = r2
                    int r2 = r1.f82647e
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f82647e = r2
                    x0.m$a<T> r2 = r1.f82646d
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(kotlin.jvm.internal.F<Nj.InterfaceC1721r0> r1, Nj.G r2, p308oi.p<java.lang.Object, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3) {
                r0 = this;
                r0.<init>()
                r0.f82636a = r1
                r0.f82637b = r2
                gi.i r3 = (p150gi.i) r3
                r0.f82638c = r3
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                r5 = this;
                boolean r0 = r7 instanceof p466x0.C6744m.a.b
                if (r0 == 0) goto L13
                r0 = r7
                x0.m$a$b r0 = (p466x0.C6744m.a.b) r0
                int r1 = r0.f82647e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f82647e = r1
                goto L18
            L13:
                x0.m$a$b r0 = new x0.m$a$b
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.f82645c
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f82647e
                kotlin.jvm.internal.F<Nj.r0> r3 = r5.f82636a
                r4 = 1
                if (r2 == 0) goto L33
                if (r2 != r4) goto L2b
                java.lang.Object r6 = r0.f82643a
                p020ai.r.b(r7)
                goto L51
            L2b:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L33:
                p020ai.r.b(r7)
                T r7 = r3.f62969a
                Nj.r0 r7 = (Nj.InterfaceC1721r0) r7
                if (r7 == 0) goto L51
                x0.h r2 = new x0.h
                r2.<init>()
                r7.a(r2)
                r0.f82643a = r6
                r0.f82644b = r7
                r0.f82647e = r4
                java.lang.Object r7 = r7.L(r0)
                if (r7 != r1) goto L51
                return r1
            L51:
                Nj.I r7 = Nj.I.UNDISPATCHED
                x0.m$a$a r0 = new x0.m$a$a
                gi.i r1 = r5.f82638c
                Nj.G r5 = r5.f82637b
                r2 = 0
                r0.<init>(r1, r6, r5, r2)
                Nj.J0 r5 = Nj.C1699g.c(r5, r2, r7, r0, r4)
                r3.f62969a = r5
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public C6744m(p308oi.a<java.lang.Object> r1, p308oi.p<java.lang.Object, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super p466x0.C6744m> r3) {
            r0 = this;
            r0.f82634c = r1
            gi.i r2 = (p150gi.i) r2
            r0.f82635d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            x0.m r0 = new x0.m
            gi.i r1 = r2.f82635d
            oi.a<java.lang.Object> r2 = r2.f82634c
            r0.<init>(r2, r1, r4)
            r0.f82633b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            x0.m r0 = (p466x0.C6744m) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f82632a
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
            java.lang.Object r7 = r6.f82633b
            Nj.G r7 = (Nj.G) r7
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            oi.a<java.lang.Object> r3 = r6.f82634c
            Qj.m0 r3 = C4.f.l(r3)
            x0.m$a r4 = new x0.m$a
            gi.i r5 = r6.f82635d
            r4.<init>(r1, r7, r5)
            r6.f82632a = r2
            java.lang.Object r6 = r3.collect(r4, r6)
            if (r6 != r0) goto L37
            return r0
        L37:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
