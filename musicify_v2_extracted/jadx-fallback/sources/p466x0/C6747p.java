package p466x0;

/* JADX INFO: renamed from: x0.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", l = {518}, m = "invokeSuspend")
public final class C6747p extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p466x0.C6752v<java.lang.Object> f82658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p466x0.C6750t f82659c;

    /* JADX INFO: renamed from: x0.p$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", l = {519}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<p466x0.V<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f82660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f82661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p466x0.C6750t f82662c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p466x0.C6752v<java.lang.Object> f82663d;

        public a(kotlin.coroutines.Continuation r1, p466x0.C6750t r2, p466x0.C6752v r3) {
                r0 = this;
                r0.f82662c = r2
                r0.f82663d = r3
                r2 = 2
                r0.<init>(r2, r1)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                x0.p$a r0 = new x0.p$a
                x0.t r1 = r2.f82662c
                x0.v<java.lang.Object> r2 = r2.f82663d
                r0.<init>(r4, r1, r2)
                r0.f82661b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(p466x0.V<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                x0.V r1 = (p466x0.V) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                x0.p$a r0 = (p466x0.C6747p.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f82660a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2b
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.f82661b
                x0.V r4 = (p466x0.V) r4
                x0.v<java.lang.Object> r1 = r3.f82663d
                x0.s r1 = r1.f82721n
                r3.f82660a = r2
                x0.t r2 = r3.f82662c
                java.lang.Object r3 = r2.invoke(r1, r4, r3)
                if (r3 != r0) goto L2b
                return r0
            L2b:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public C6747p(kotlin.coroutines.Continuation r1, p466x0.C6750t r2, p466x0.C6752v r3) {
            r0 = this;
            r0.f82658b = r3
            r0.f82659c = r2
            r2 = 1
            r0.<init>(r2, r1)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
            r2 = this;
            x0.p r0 = new x0.p
            x0.v<java.lang.Object> r1 = r2.f82658b
            x0.t r2 = r2.f82659c
            r0.<init>(r3, r2, r1)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            x0.p r0 = (p466x0.C6747p) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f82657a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L32
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            Ck.F r7 = new Ck.F
            x0.v<java.lang.Object> r1 = r6.f82658b
            r3 = 9
            r7.<init>(r1, r3)
            x0.p$a r3 = new x0.p$a
            x0.t r4 = r6.f82659c
            r5 = 0
            r3.<init>(r5, r4, r1)
            r6.f82657a = r2
            java.lang.Object r6 = p466x0.C6745n.a(r7, r3, r6)
            if (r6 != r0) goto L32
            return r0
        L32:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
