package p482xh;

/* JADX INFO: renamed from: xh.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$anchoredDraggable$1", f = "AnchoredDraggable.kt", l = {}, m = "invokeSuspend")
public final class C6860e extends p150gi.i implements p308oi.q<Nj.G, java.lang.Float, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Nj.G f84003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ float f84004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p482xh.C6870o<java.lang.Object> f84005c;

    /* JADX INFO: renamed from: xh.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt$anchoredDraggable$1$1", f = "AnchoredDraggable.kt", l = {182}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f84006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p482xh.C6870o<java.lang.Object> f84007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f84008c;

        public a(p482xh.C6870o<java.lang.Object> r1, float r2, kotlin.coroutines.Continuation<? super p482xh.C6860e.a> r3) {
                r0 = this;
                r0.f84007b = r1
                r0.f84008c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                xh.e$a r2 = new xh.e$a
                xh.o<java.lang.Object> r0 = r1.f84007b
                float r1 = r1.f84008c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                xh.e$a r0 = (p482xh.C6860e.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f84006a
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
                r3.f84006a = r2
                xh.o<java.lang.Object> r4 = r3.f84007b
                float r1 = r3.f84008c
                java.lang.Object r3 = r4.i(r1, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public C6860e(p482xh.C6870o<java.lang.Object> r1, kotlin.coroutines.Continuation<? super p482xh.C6860e> r2) {
            r0 = this;
            r0.f84005c = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(Nj.G r2, java.lang.Float r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r1 = this;
            Nj.G r2 = (Nj.G) r2
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            xh.e r0 = new xh.e
            xh.o<java.lang.Object> r1 = r1.f84005c
            r0.<init>(r1, r4)
            r0.f84003a = r2
            r0.f84004b = r3
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r1 = r0.invokeSuspend(r1)
            return r1
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            Nj.G r4 = r3.f84003a
            float r0 = r3.f84004b
            xh.e$a r1 = new xh.e$a
            xh.o<java.lang.Object> r3 = r3.f84005c
            r2 = 0
            r1.<init>(r3, r0, r2)
            r3 = 3
            Nj.C1699g.c(r4, r2, r2, r1, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
