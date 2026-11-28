package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E1 implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Nj.G f34197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<Q.m.b> f34198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q.k f34199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f34200d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1", f = "TextFieldPressGestureFilter.kt", l = {67}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.q<O.E0, U0.c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ O.E0 f34202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ long f34203c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Nj.G f34204d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<Q.m.b> f34205e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Q.k f34206f;

        /* JADX INFO: renamed from: b0.E1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1", f = "TextFieldPressGestureFilter.kt", l = {60, 64}, m = "invokeSuspend", v = 1)
        public static final class C0414a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public java.lang.Object f34207a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f34208b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p506z0.InterfaceC7000t0<Q.m.b> f34209c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ long f34210d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ Q.k f34211e;

            public C0414a(p506z0.InterfaceC7000t0<Q.m.b> r1, long r2, Q.k r4, kotlin.coroutines.Continuation<? super b0.E1.a.C0414a> r5) {
                    r0 = this;
                    r0.f34209c = r1
                    r0.f34210d = r2
                    r0.f34211e = r4
                    r1 = 2
                    r0.<init>(r1, r5)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                    r6 = this;
                    b0.E1$a$a r0 = new b0.E1$a$a
                    long r2 = r6.f34210d
                    Q.k r4 = r6.f34211e
                    z0.t0<Q.m$b> r1 = r6.f34209c
                    r5 = r8
                    r0.<init>(r1, r2, r4, r5)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    b0.E1$a$a r0 = (b0.E1.a.C0414a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                    r8 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r8.f34208b
                    Q.k r2 = r8.f34211e
                    r3 = 2
                    r4 = 1
                    z0.t0<Q.m$b> r5 = r8.f34209c
                    if (r1 == 0) goto L28
                    if (r1 == r4) goto L20
                    if (r1 != r3) goto L18
                    java.lang.Object r8 = r8.f34207a
                    Q.m$b r8 = (Q.m.b) r8
                    p020ai.r.b(r9)
                    goto L5f
                L18:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L20:
                    java.lang.Object r1 = r8.f34207a
                    z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
                    p020ai.r.b(r9)
                    goto L46
                L28:
                    p020ai.r.b(r9)
                    java.lang.Object r9 = r5.getValue()
                    Q.m$b r9 = (Q.m.b) r9
                    if (r9 == 0) goto L4a
                    Q.m$a r1 = new Q.m$a
                    r1.<init>(r9)
                    if (r2 == 0) goto L45
                    r8.f34207a = r5
                    r8.f34208b = r4
                    java.lang.Object r9 = r2.b(r1, r8)
                    if (r9 != r0) goto L45
                    goto L5d
                L45:
                    r1 = r5
                L46:
                    r9 = 0
                    r1.setValue(r9)
                L4a:
                    Q.m$b r9 = new Q.m$b
                    long r6 = r8.f34210d
                    r9.<init>(r6)
                    if (r2 == 0) goto L60
                    r8.f34207a = r9
                    r8.f34208b = r3
                    java.lang.Object r8 = r2.b(r9, r8)
                    if (r8 != r0) goto L5e
                L5d:
                    return r0
                L5e:
                    r8 = r9
                L5f:
                    r9 = r8
                L60:
                    r5.setValue(r9)
                    kotlin.Unit r8 = kotlin.Unit.f62964a
                    return r8
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2", f = "TextFieldPressGestureFilter.kt", l = {76}, m = "invokeSuspend", v = 1)
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public p506z0.InterfaceC7000t0 f34212a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f34213b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p506z0.InterfaceC7000t0<Q.m.b> f34214c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ boolean f34215d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ Q.k f34216e;

            public b(p506z0.InterfaceC7000t0<Q.m.b> r1, boolean r2, Q.k r3, kotlin.coroutines.Continuation<? super b0.E1.a.b> r4) {
                    r0 = this;
                    r0.f34214c = r1
                    r0.f34215d = r2
                    r0.f34216e = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    b0.E1$a$b r3 = new b0.E1$a$b
                    boolean r0 = r2.f34215d
                    Q.k r1 = r2.f34216e
                    z0.t0<Q.m$b> r2 = r2.f34214c
                    r3.<init>(r2, r0, r1, r4)
                    return r3
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    b0.E1$a$b r0 = (b0.E1.a.b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f34213b
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    z0.t0 r4 = r4.f34212a
                    p020ai.r.b(r5)
                    goto L43
                Lf:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L17:
                    p020ai.r.b(r5)
                    z0.t0<Q.m$b> r5 = r4.f34214c
                    java.lang.Object r1 = r5.getValue()
                    Q.m$b r1 = (Q.m.b) r1
                    if (r1 == 0) goto L48
                    boolean r3 = r4.f34215d
                    if (r3 == 0) goto L2e
                    Q.m$c r3 = new Q.m$c
                    r3.<init>(r1)
                    goto L33
                L2e:
                    Q.m$a r3 = new Q.m$a
                    r3.<init>(r1)
                L33:
                    Q.k r1 = r4.f34216e
                    if (r1 == 0) goto L44
                    r4.f34212a = r5
                    r4.f34213b = r2
                    java.lang.Object r4 = r1.b(r3, r4)
                    if (r4 != r0) goto L42
                    return r0
                L42:
                    r4 = r5
                L43:
                    r5 = r4
                L44:
                    r4 = 0
                    r5.setValue(r4)
                L48:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public a(Nj.G r1, p506z0.InterfaceC7000t0<Q.m.b> r2, Q.k r3, kotlin.coroutines.Continuation<? super b0.E1.a> r4) {
                r0 = this;
                r0.f34204d = r1
                r0.f34205e = r2
                r0.f34206f = r3
                r1 = 3
                r0.<init>(r1, r4)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(O.E0 r5, U0.c r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                r4 = this;
                O.E0 r5 = (O.E0) r5
                U0.c r6 = (U0.c) r6
                long r0 = r6.f21743a
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                b0.E1$a r6 = new b0.E1$a
                Nj.G r2 = r4.f34204d
                z0.t0<Q.m$b> r3 = r4.f34205e
                Q.k r4 = r4.f34206f
                r6.<init>(r2, r3, r4, r7)
                r6.f34202b = r5
                r6.f34203c = r0
                kotlin.Unit r4 = kotlin.Unit.f62964a
                java.lang.Object r4 = r6.invokeSuspend(r4)
                return r4
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f34201a
                Nj.G r2 = r12.f34204d
                r3 = 3
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L19
                if (r1 != r5) goto L11
                p020ai.r.b(r13)
                goto L36
            L11:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L19:
                p020ai.r.b(r13)
                O.E0 r13 = r12.f34202b
                long r8 = r12.f34203c
                b0.E1$a$a r6 = new b0.E1$a$a
                r11 = 0
                z0.t0<Q.m$b> r7 = r12.f34205e
                Q.k r10 = r12.f34206f
                r6.<init>(r7, r8, r10, r11)
                Nj.C1699g.c(r2, r4, r4, r6, r3)
                r12.f34201a = r5
                java.lang.Object r13 = r13.m0(r12)
                if (r13 != r0) goto L36
                return r0
            L36:
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                boolean r13 = r13.booleanValue()
                b0.E1$a$b r0 = new b0.E1$a$b
                Q.k r1 = r12.f34206f
                z0.t0<Q.m$b> r12 = r12.f34205e
                r0.<init>(r12, r13, r1, r4)
                Nj.C1699g.c(r2, r4, r4, r0, r3)
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    public E1(Nj.G r1, p506z0.InterfaceC7000t0 r2, Q.k r3, p506z0.InterfaceC7000t0 r4) {
            r0 = this;
            r0.<init>()
            r0.f34197a = r1
            r0.f34198b = r2
            r0.f34199c = r3
            r0.f34200d = r4
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final java.lang.Object invoke(p173i1.E r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r5 = this;
            b0.E1$a r0 = new b0.E1$a
            Nj.G r1 = r5.f34197a
            z0.t0<Q.m$b> r2 = r5.f34198b
            Q.k r3 = r5.f34199c
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            b0.D1 r1 = new b0.D1
            z0.t0 r5 = r5.f34200d
            r2 = 0
            r1.<init>(r5, r2)
            java.lang.Object r5 = O.n1.d(r6, r0, r1, r7)
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            if (r5 != r6) goto L1d
            return r5
        L1d:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
