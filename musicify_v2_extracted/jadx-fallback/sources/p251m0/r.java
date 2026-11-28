package p251m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2", f = "TextFieldSelectionState.kt", l = {}, m = "invokeSuspend", v = 1)
public final class r extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super Nj.InterfaceC1721r0>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f64783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p251m0.q f64784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p173i1.E f64785c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$1", f = "TextFieldSelectionState.kt", l = {493}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p251m0.q f64787b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p173i1.E f64788c;

        public a(p173i1.E r1, kotlin.coroutines.Continuation r2, p251m0.q r3) {
                r0 = this;
                r0.f64787b = r3
                r0.f64788c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                m0.r$a r2 = new m0.r$a
                m0.q r0 = r1.f64787b
                i1.E r1 = r1.f64788c
                r2.<init>(r1, r3, r0)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                m0.r$a r0 = (m0.r.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f64786a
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
                r3.f64786a = r2
                m0.q r4 = r3.f64787b
                i1.E r1 = r3.f64788c
                java.lang.Object r3 = r4.i(r1, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$2", f = "TextFieldSelectionState.kt", l = {494}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p251m0.q f64790b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p173i1.E f64791c;

        public b(p173i1.E r1, kotlin.coroutines.Continuation r2, p251m0.q r3) {
                r0 = this;
                r0.f64790b = r3
                r0.f64791c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                m0.r$b r2 = new m0.r$b
                m0.q r0 = r1.f64790b
                i1.E r1 = r1.f64791c
                r2.<init>(r1, r3, r0)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                m0.r$b r0 = (m0.r.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f64789a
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
                r3.f64789a = r2
                m0.q r4 = r3.f64790b
                i1.E r1 = r3.f64791c
                java.lang.Object r3 = p251m0.q.a(r4, r1, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$3", f = "TextFieldSelectionState.kt", l = {496}, m = "invokeSuspend", v = 1)
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p173i1.E f64793b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p251m0.q f64794c;

        public c(p173i1.E r1, kotlin.coroutines.Continuation r2, p251m0.q r3) {
                r0 = this;
                r0.f64793b = r1
                r0.f64794c = r3
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                m0.r$c r2 = new m0.r$c
                i1.E r0 = r1.f64793b
                m0.q r1 = r1.f64794c
                r2.<init>(r0, r3, r1)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                m0.r$c r0 = (m0.r.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f64792a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L30
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                F7.r r4 = new F7.r
                m0.q r8 = r7.f64794c
                r1 = 13
                r4.<init>(r8, r1)
                r7.f64792a = r2
                r3 = 0
                r6 = 7
                i1.E r1 = r7.f64793b
                r2 = 0
                r5 = r7
                java.lang.Object r7 = O.n1.e(r1, r2, r3, r4, r5, r6)
                if (r7 != r0) goto L30
                return r0
            L30:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public r(p173i1.E r1, kotlin.coroutines.Continuation r2, p251m0.q r3) {
            r0 = this;
            r0.f64784b = r3
            r0.f64785c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            m0.r r0 = new m0.r
            m0.q r1 = r2.f64784b
            i1.E r2 = r2.f64785c
            r0.<init>(r2, r4, r1)
            r0.f64783a = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super Nj.InterfaceC1721r0> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            m0.r r0 = (p251m0.r) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f64783a
            Nj.G r6 = (Nj.G) r6
            Nj.I r0 = Nj.I.UNDISPATCHED
            m0.r$a r1 = new m0.r$a
            m0.q r2 = r5.f64784b
            i1.E r5 = r5.f64785c
            r3 = 0
            r1.<init>(r5, r3, r2)
            r4 = 1
            Nj.C1699g.c(r6, r3, r0, r1, r4)
            m0.r$b r1 = new m0.r$b
            r1.<init>(r5, r3, r2)
            Nj.C1699g.c(r6, r3, r0, r1, r4)
            m0.r$c r1 = new m0.r$c
            r1.<init>(r5, r3, r2)
            Nj.J0 r5 = Nj.C1699g.c(r6, r3, r0, r1, r4)
            return r5
    }
}
