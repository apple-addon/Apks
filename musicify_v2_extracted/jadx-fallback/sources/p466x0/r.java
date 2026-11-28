package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4", f = "AnchoredDraggable.kt", l = {566}, m = "invokeSuspend")
public final class r extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p466x0.C6752v<java.lang.Object> f82689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f82690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f82691d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4$2", f = "AnchoredDraggable.kt", l = {568}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<kotlin.Pair<? extends p466x0.V<java.lang.Object>, java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f82692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f82693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f82694c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p466x0.C6752v<java.lang.Object> f82695d;

        public a(p308oi.r<? super p466x0.InterfaceC6738i, ? super p466x0.V<java.lang.Object>, java.lang.Object, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, p466x0.C6752v<java.lang.Object> r2, kotlin.coroutines.Continuation<? super x0.r.a> r3) {
                r0 = this;
                gi.i r1 = (p150gi.i) r1
                r0.f82694c = r1
                r0.f82695d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                x0.r$a r0 = new x0.r$a
                gi.i r1 = r2.f82694c
                x0.v<java.lang.Object> r2 = r2.f82695d
                r0.<init>(r1, r2, r4)
                r0.f82693b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(kotlin.Pair<? extends p466x0.V<java.lang.Object>, java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.Pair r1 = (kotlin.Pair) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                x0.r$a r0 = (x0.r.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f82692a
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
                java.lang.Object r5 = r4.f82693b
                kotlin.Pair r5 = (kotlin.Pair) r5
                java.lang.Object r1 = r5.component1()
                x0.V r1 = (p466x0.V) r1
                java.lang.Object r5 = r5.component2()
                x0.v<java.lang.Object> r3 = r4.f82695d
                x0.s r3 = r3.f82721n
                r4.f82692a = r2
                gi.i r2 = r4.f82694c
                java.lang.Object r4 = r2.invoke(r3, r1, r5, r4)
                if (r4 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public r(p466x0.C6752v<java.lang.Object> r1, java.lang.Object r2, p308oi.r<? super p466x0.InterfaceC6738i, ? super p466x0.V<java.lang.Object>, java.lang.Object, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super p466x0.r> r4) {
            r0 = this;
            r0.f82689b = r1
            r0.f82690c = r2
            gi.i r3 = (p150gi.i) r3
            r0.f82691d = r3
            r1 = 1
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            x0.r r0 = new x0.r
            gi.i r1 = r3.f82691d
            x0.v<java.lang.Object> r2 = r3.f82689b
            java.lang.Object r3 = r3.f82690c
            r0.<init>(r2, r3, r1, r4)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            x0.r r0 = (p466x0.r) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f82688a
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
            java.lang.Object r7 = r6.f82690c
            x0.v<java.lang.Object> r1 = r6.f82689b
            r1.i(r7)
            Ck.G r7 = new Ck.G
            r3 = 11
            r7.<init>(r1, r3)
            x0.r$a r3 = new x0.r$a
            gi.i r4 = r6.f82691d
            r5 = 0
            r3.<init>(r4, r1, r5)
            r6.f82688a = r2
            java.lang.Object r6 = p466x0.C6745n.a(r7, r3, r6)
            if (r6 != r0) goto L37
            return r0
        L37:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
