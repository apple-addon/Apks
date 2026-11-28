package O;

/* JADX INFO: renamed from: O.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", l = {1549}, m = "invokeSuspend", v = 1)
public final class C1754i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ck.e0 f14018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O.C1764n.a f14019d;

    /* JADX INFO: renamed from: O.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<Nj.InterfaceC1721r0> f14020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Nj.G f14021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ O.C1764n.a f14022c;

        /* JADX INFO: renamed from: O.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", l = {1556}, m = "invokeSuspend", v = 1)
        public static final class C0137a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f14023a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ O.C1764n.a f14024b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ java.lang.Object f14025c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Nj.G f14026d;

            public C0137a(O.C1764n.a r1, java.lang.Object r2, Nj.G r3, kotlin.coroutines.Continuation r4) {
                    r0 = this;
                    r0.f14024b = r1
                    r0.f14025c = r2
                    r0.f14026d = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    O.i$a$a r3 = new O.i$a$a
                    Nj.G r0 = r2.f14026d
                    O.n$a r1 = r2.f14024b
                    java.lang.Object r2 = r2.f14025c
                    r3.<init>(r1, r2, r0, r4)
                    return r3
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    O.i$a$a r0 = (O.C1754i.a.C0137a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f14023a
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
                    r3.f14023a = r2
                    O.n$a r4 = r3.f14024b
                    java.lang.Object r1 = r3.f14025c
                    java.lang.Object r4 = r4.invoke(r1, r3)
                    if (r4 != r0) goto L25
                    return r0
                L25:
                    O.a r4 = new O.a
                    r4.<init>()
                    Nj.G r3 = r3.f14026d
                    Nj.H.d(r3, r4)
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        /* JADX INFO: renamed from: O.i$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", l = {1552}, m = "emit", v = 1)
        public static final class b extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public java.lang.Object f14027a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Nj.InterfaceC1721r0 f14028b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f14029c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ O.C1754i.a<T> f14030d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f14031e;

            public b(O.C1754i.a<? super T> r1, kotlin.coroutines.Continuation<? super O.C1754i.a.b> r2) {
                    r0 = this;
                    r0.f14030d = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f14029c = r2
                    int r2 = r1.f14031e
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f14031e = r2
                    O.i$a<T> r2 = r1.f14030d
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(kotlin.jvm.internal.F r1, Nj.G r2, O.C1764n.a r3) {
                r0 = this;
                r0.<init>()
                r0.f14020a = r1
                r0.f14021b = r2
                r0.f14022c = r3
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                r5 = this;
                boolean r0 = r7 instanceof O.C1754i.a.b
                if (r0 == 0) goto L13
                r0 = r7
                O.i$a$b r0 = (O.C1754i.a.b) r0
                int r1 = r0.f14031e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f14031e = r1
                goto L18
            L13:
                O.i$a$b r0 = new O.i$a$b
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.f14029c
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f14031e
                kotlin.jvm.internal.F<Nj.r0> r3 = r5.f14020a
                r4 = 1
                if (r2 == 0) goto L33
                if (r2 != r4) goto L2b
                java.lang.Object r6 = r0.f14027a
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
                O.a r2 = new O.a
                r2.<init>()
                r7.a(r2)
                r0.f14027a = r6
                r0.f14028b = r7
                r0.f14031e = r4
                java.lang.Object r7 = r7.L(r0)
                if (r7 != r1) goto L51
                return r1
            L51:
                Nj.I r7 = Nj.I.UNDISPATCHED
                O.i$a$a r0 = new O.i$a$a
                O.n$a r1 = r5.f14022c
                Nj.G r5 = r5.f14021b
                r2 = 0
                r0.<init>(r1, r6, r5, r2)
                Nj.J0 r5 = Nj.C1699g.c(r5, r2, r7, r0, r4)
                r3.f62969a = r5
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public C1754i(Ck.e0 r1, O.C1764n.a r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f14018c = r1
            r0.f14019d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            O.i r0 = new O.i
            Ck.e0 r1 = r2.f14018c
            O.n$a r2 = r2.f14019d
            r0.<init>(r1, r2, r4)
            r0.f14017b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.i r0 = (O.C1754i) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f14016a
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
            java.lang.Object r7 = r6.f14017b
            Nj.G r7 = (Nj.G) r7
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            Ck.e0 r3 = r6.f14018c
            Qj.m0 r3 = C4.f.l(r3)
            O.i$a r4 = new O.i$a
            O.n$a r5 = r6.f14019d
            r4.<init>(r1, r7, r5)
            r6.f14016a = r2
            java.lang.Object r6 = r3.collect(r4, r6)
            if (r6 != r0) goto L37
            return r0
        L37:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
