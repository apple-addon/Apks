package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.platform.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameNanos$2", f = "InfiniteAnimationPolicy.kt", l = {66}, m = "invokeSuspend", v = 1)
public final class E0 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S1.C2122q.a f67789b;

    public E0(S1.C2122q.a r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f67789b = r1
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            p1.E0 r0 = new p1.E0
            S1.q$a r1 = r1.f67789b
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<java.lang.Object> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            p1.E0 r0 = (p312p1.E0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f67788a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            return r4
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            r3.f67788a = r2
            ei.e r4 = r3.getContext()
            z0.k0 r4 = p506z0.C6987m0.a(r4)
            S1.q$a r1 = r3.f67789b
            java.lang.Object r3 = r4.o(r1, r3)
            if (r3 != r0) goto L2b
            return r0
        L2b:
            return r3
    }
}
