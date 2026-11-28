package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e1 implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p233l0.b1 f63200a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1", f = "TextFieldDecoratorModifier.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f63201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p233l0.b1 f63202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p173i1.E f63203c;

        /* JADX INFO: renamed from: l0.e1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$1", f = "TextFieldDecoratorModifier.kt", l = {248}, m = "invokeSuspend", v = 1)
        public static final class C0751a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f63204a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p251m0.q f63205b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p173i1.E f63206c;

            public C0751a(p173i1.E r1, kotlin.coroutines.Continuation r2, p251m0.q r3) {
                    r0 = this;
                    r0.f63205b = r3
                    r0.f63206c = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    l0.e1$a$a r2 = new l0.e1$a$a
                    m0.q r0 = r1.f63205b
                    i1.E r1 = r1.f63206c
                    r2.<init>(r1, r3, r0)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    l0.e1$a$a r0 = (l0.e1.a.C0751a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f63204a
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
                    r3.f63204a = r2
                    m0.q r4 = r3.f63205b
                    i1.E r1 = r3.f63206c
                    java.lang.Object r3 = r4.i(r1, r3)
                    if (r3 != r0) goto L25
                    return r0
                L25:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$2", f = "TextFieldDecoratorModifier.kt", l = {250}, m = "invokeSuspend", v = 1)
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f63207a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p233l0.b1 f63208b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p251m0.q f63209c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ p173i1.E f63210d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ p033b9.C3095i f63211e;

            public b(p233l0.b1 r1, p251m0.q r2, p173i1.E r3, p033b9.C3095i r4, kotlin.coroutines.Continuation r5) {
                    r0 = this;
                    r0.f63208b = r1
                    r0.f63209c = r2
                    r0.f63210d = r3
                    r0.f63211e = r4
                    r1 = 2
                    r0.<init>(r1, r5)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                    r6 = this;
                    l0.e1$a$b r0 = new l0.e1$a$b
                    b9.i r4 = r6.f63211e
                    l0.b1 r1 = r6.f63208b
                    m0.q r2 = r6.f63209c
                    i1.E r3 = r6.f63210d
                    r5 = r8
                    r0.<init>(r1, r2, r3, r4, r5)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    l0.e1$a$b r0 = (l0.e1.a.b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                    r5 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r5.f63207a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r6)
                    goto L4f
                Ld:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L15:
                    p020ai.r.b(r6)
                    l0.b1 r6 = r5.f63208b
                    Q.k r1 = r6.f63160Z
                    F7.j r3 = new F7.j
                    r4 = 10
                    r3.<init>(r6, r4)
                    r5.f63207a = r2
                    m0.q r6 = r5.f63209c
                    r6.getClass()
                    m0.E r2 = new m0.E
                    r4 = 0
                    r2.<init>(r1, r6, r4)
                    m0.D r1 = new m0.D
                    b9.i r4 = r5.f63211e
                    r1.<init>(r4, r6, r3)
                    i1.E r6 = r5.f63210d
                    java.lang.Object r5 = O.n1.d(r6, r2, r1, r5)
                    if (r5 != r0) goto L40
                    goto L42
                L40:
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                L42:
                    if (r5 != r0) goto L45
                    goto L47
                L45:
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                L47:
                    if (r5 != r0) goto L4a
                    goto L4c
                L4a:
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                L4c:
                    if (r5 != r0) goto L4f
                    return r0
                L4f:
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                    return r5
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$3", f = "TextFieldDecoratorModifier.kt", l = {264}, m = "invokeSuspend", v = 1)
        public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f63212a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p251m0.q f63213b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p173i1.E f63214c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ p033b9.C3095i f63215d;

            public c(p251m0.q r1, p173i1.E r2, p033b9.C3095i r3, kotlin.coroutines.Continuation r4) {
                    r0 = this;
                    r0.f63213b = r1
                    r0.f63214c = r2
                    r0.f63215d = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    l0.e1$a$c r3 = new l0.e1$a$c
                    b9.i r0 = r2.f63215d
                    m0.q r1 = r2.f63213b
                    i1.E r2 = r2.f63214c
                    r3.<init>(r1, r2, r0, r4)
                    return r3
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    l0.e1$a$c r0 = (l0.e1.a.c) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f63212a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r5)
                    goto L43
                Ld:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L15:
                    p020ai.r.b(r5)
                    r4.f63212a = r2
                    m0.q r5 = r4.f63213b
                    r5.getClass()
                    m0.q$b r1 = new m0.q$b
                    b9.i r2 = r4.f63215d
                    r1.<init>(r5, r2)
                    m0.q$c r3 = new m0.q$c
                    r3.<init>(r5, r2)
                    i1.E r5 = r4.f63214c
                    java.lang.Object r4 = p311p0.J.c(r5, r1, r3, r4)
                    if (r4 != r0) goto L34
                    goto L36
                L34:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                L36:
                    if (r4 != r0) goto L39
                    goto L3b
                L39:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                L3b:
                    if (r4 != r0) goto L3e
                    goto L40
                L3e:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                L40:
                    if (r4 != r0) goto L43
                    return r0
                L43:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public a(p233l0.b1 r1, p173i1.E r2, kotlin.coroutines.Continuation<? super l0.e1.a> r3) {
                r0 = this;
                r0.f63202b = r1
                r0.f63203c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                l0.e1$a r0 = new l0.e1$a
                l0.b1 r1 = r2.f63202b
                i1.E r2 = r2.f63203c
                r0.<init>(r1, r2, r4)
                r0.f63201a = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                l0.e1$a r0 = (l0.e1.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r9)
                java.lang.Object r9 = r8.f63201a
                Nj.G r9 = (Nj.G) r9
                l0.b1 r1 = r8.f63202b
                m0.q r2 = r1.f63155U
                b9.i r4 = new b9.i
                r0 = 5
                r4.<init>(r2, r0, r1)
                Nj.I r6 = Nj.I.UNDISPATCHED
                l0.e1$a$a r0 = new l0.e1$a$a
                i1.E r3 = r8.f63203c
                r8 = 0
                r0.<init>(r3, r8, r2)
                r7 = 1
                Nj.C1699g.c(r9, r8, r6, r0, r7)
                l0.e1$a$b r0 = new l0.e1$a$b
                r5 = 0
                r0.<init>(r1, r2, r3, r4, r5)
                Nj.C1699g.c(r9, r8, r6, r0, r7)
                l0.e1$a$c r0 = new l0.e1$a$c
                r0.<init>(r2, r3, r4, r8)
                Nj.C1699g.c(r9, r8, r6, r0, r7)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    public e1(p233l0.b1 r1) {
            r0 = this;
            r0.<init>()
            r0.f63200a = r1
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final java.lang.Object invoke(p173i1.E r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            l0.e1$a r0 = new l0.e1$a
            l0.b1 r2 = r2.f63200a
            r1 = 0
            r0.<init>(r2, r3, r1)
            java.lang.Object r2 = Nj.H.e(r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L11
            return r2
        L11:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
