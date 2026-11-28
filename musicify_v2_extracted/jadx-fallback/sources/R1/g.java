package R1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.viewinterop.BringIntoViewNode$requester$1$1", f = "AndroidViewHolder.android.kt", l = {763}, m = "invokeSuspend", v = 1)
public final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R1.i f16403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U0.d f16404c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<U0.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U0.d f16405a;

        public a(U0.d r1) {
                r0 = this;
                r0.f16405a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final U0.d invoke() {
                r0 = this;
                U0.d r0 = r0.f16405a
                return r0
        }
    }

    public g(R1.i r1, U0.d r2, kotlin.coroutines.Continuation<? super R1.g> r3) {
            r0 = this;
            r0.f16403b = r1
            r0.f16404c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            R1.g r2 = new R1.g
            R1.i r0 = r1.f16403b
            U0.d r1 = r1.f16404c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            R1.g r0 = (R1.g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f16402a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L2a
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            R1.g$a r4 = new R1.g$a
            U0.d r1 = r3.f16404c
            r4.<init>(r1)
            r3.f16402a = r2
            R1.i r1 = r3.f16403b
            java.lang.Object r3 = p391t1.c.a(r1, r4, r3)
            if (r3 != r0) goto L2a
            return r0
        L2a:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
