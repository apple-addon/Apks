package O;

/* JADX INFO: renamed from: O.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4", f = "AnchoredDraggable.kt", l = {1175}, m = "invokeSuspend", v = 1)
public final class C1764n extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O.C1768p<java.lang.Object> f14103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f14105d;

    /* JADX INFO: renamed from: O.n$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4$2", f = "AnchoredDraggable.kt", l = {1177}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<kotlin.Pair<? extends O.Y<java.lang.Object>, java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f14107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f14108c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ O.C1768p<java.lang.Object> f14109d;

        public a(p308oi.r<? super O.InterfaceC1739b, ? super O.Y<java.lang.Object>, java.lang.Object, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, O.C1768p<java.lang.Object> r2, kotlin.coroutines.Continuation<? super O.C1764n.a> r3) {
                r0 = this;
                gi.i r1 = (p150gi.i) r1
                r0.f14108c = r1
                r0.f14109d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                O.n$a r0 = new O.n$a
                gi.i r1 = r2.f14108c
                O.p<java.lang.Object> r2 = r2.f14109d
                r0.<init>(r1, r2, r4)
                r0.f14107b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(kotlin.Pair<? extends O.Y<java.lang.Object>, java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.Pair r1 = (kotlin.Pair) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                O.n$a r0 = (O.C1764n.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f14106a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L35
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.f14107b
                kotlin.Pair r5 = (kotlin.Pair) r5
                java.lang.Object r1 = r5.component1()
                O.Y r1 = (O.Y) r1
                java.lang.Object r5 = r5.component2()
                O.p<java.lang.Object> r3 = r4.f14109d
                O.o r3 = r3.f14172n
                r4.f14106a = r2
                gi.i r2 = r4.f14108c
                java.lang.Object r4 = r2.invoke(r3, r1, r5, r4)
                if (r4 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public C1764n(O.C1768p<java.lang.Object> r1, java.lang.Object r2, p308oi.r<? super O.InterfaceC1739b, ? super O.Y<java.lang.Object>, java.lang.Object, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super O.C1764n> r4) {
            r0 = this;
            r0.f14103b = r1
            r0.f14104c = r2
            gi.i r3 = (p150gi.i) r3
            r0.f14105d = r3
            r1 = 1
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            O.n r0 = new O.n
            gi.i r1 = r3.f14105d
            O.p<java.lang.Object> r2 = r3.f14103b
            java.lang.Object r3 = r3.f14104c
            r0.<init>(r2, r3, r1, r4)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            O.n r0 = (O.C1764n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f14102a
            r2 = 1
            java.lang.Object r3 = r7.f14104c
            O.p<java.lang.Object> r4 = r7.f14103b
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            p020ai.r.b(r8)
            goto L38
        L11:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L19:
            p020ai.r.b(r8)
            z0.C0 r8 = r4.l
            r8.setValue(r3)
            Ck.e0 r8 = new Ck.e0
            r1 = 1
            r8.<init>(r4, r1)
            O.n$a r1 = new O.n$a
            gi.i r5 = r7.f14105d
            r6 = 0
            r1.<init>(r5, r4, r6)
            r7.f14102a = r2
            java.lang.Object r7 = O.C1758k.b(r8, r1, r7)
            if (r7 != r0) goto L38
            return r0
        L38:
            oi.l<? super T, java.lang.Boolean> r7 = r4.f14160a
            java.lang.Object r7 = r7.invoke(r3)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L63
            O.Y r7 = r4.c()
            float r7 = r7.c(r3)
            z0.z0 r8 = r4.f14170k
            float r8 = r8.a()
            O.o r0 = r4.f14172n
            r0.a(r7, r8)
            z0.C0 r7 = r4.f14167h
            r7.setValue(r3)
            z0.C0 r7 = r4.f14166g
            r7.setValue(r3)
        L63:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
