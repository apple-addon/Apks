package p251m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$2", f = "TextFieldSelectionState.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super Nj.InterfaceC1721r0>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f64638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p251m0.q f64639b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$2$1", f = "TextFieldSelectionState.kt", l = {538}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p251m0.q f64641b;

        public a(p251m0.q r1, kotlin.coroutines.Continuation<? super m0.C.a> r2) {
                r0 = this;
                r0.f64641b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                m0.C$a r1 = new m0.C$a
                m0.q r0 = r0.f64641b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                m0.C$a r0 = (m0.C.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f64640a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L50
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                r6.f64640a = r2
                m0.q r7 = r6.f64641b
                r7.getClass()
                Ba.i r1 = new Ba.i
                r3 = 9
                r1.<init>(r7, r3)
                Qj.m0 r1 = C4.f.l(r1)
                m0.v r3 = p251m0.v.f64809a
                K.o r4 = Qj.C1844t.f16209a
                java.lang.String r5 = "null cannot be cast to non-null type kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Boolean>"
                kotlin.jvm.internal.l.e(r3, r5)
                r5 = 2
                kotlin.jvm.internal.J.d(r5, r3)
                Qj.e r1 = Qj.C1844t.a(r1, r4, r3)
                Qj.D r1 = com.apple.android.music.library3.Q0.p(r1, r2)
                m0.w r2 = new m0.w
                r2.<init>(r7)
                java.lang.Object r6 = r1.collect(r2, r6)
                if (r6 != r0) goto L4b
                goto L4d
            L4b:
                kotlin.Unit r6 = kotlin.Unit.f62964a
            L4d:
                if (r6 != r0) goto L50
                return r0
            L50:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$2$2", f = "TextFieldSelectionState.kt", l = {539}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p251m0.q f64643b;

        public b(p251m0.q r1, kotlin.coroutines.Continuation<? super m0.C.b> r2) {
                r0 = this;
                r0.f64643b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                m0.C$b r1 = new m0.C$b
                m0.q r0 = r0.f64643b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                m0.C$b r0 = (m0.C.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f64642a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L46
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                r4.f64642a = r2
                m0.q r5 = r4.f64643b
                r5.getClass()
                K.L0 r1 = new K.L0
                r2 = 7
                r1.<init>(r5, r2)
                Qj.m0 r1 = C4.f.l(r1)
                S.Z r2 = new S.Z
                r3 = 6
                r2.<init>(r3)
                Qj.s r3 = Qj.C1844t.f16210b
                Qj.e r1 = Qj.C1844t.a(r1, r2, r3)
                m0.x r2 = new m0.x
                r2.<init>(r5)
                java.lang.Object r4 = r1.collect(r2, r4)
                if (r4 != r0) goto L41
                goto L43
            L41:
                kotlin.Unit r4 = kotlin.Unit.f62964a
            L43:
                if (r4 != r0) goto L46
                return r0
            L46:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public C(p251m0.q r1, kotlin.coroutines.Continuation<? super p251m0.C> r2) {
            r0 = this;
            r0.f64639b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            m0.C r0 = new m0.C
            m0.q r1 = r1.f64639b
            r0.<init>(r1, r3)
            r0.f64638a = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super Nj.InterfaceC1721r0> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            m0.C r0 = (p251m0.C) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            java.lang.Object r4 = r3.f64638a
            Nj.G r4 = (Nj.G) r4
            m0.C$a r0 = new m0.C$a
            m0.q r3 = r3.f64639b
            r1 = 0
            r0.<init>(r3, r1)
            r2 = 3
            Nj.C1699g.c(r4, r1, r1, r0, r2)
            m0.C$b r0 = new m0.C$b
            r0.<init>(r3, r1)
            Nj.J0 r3 = Nj.C1699g.c(r4, r1, r1, r0, r2)
            return r3
    }
}
