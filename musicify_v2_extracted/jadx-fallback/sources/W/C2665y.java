package W;

/* JADX INFO: renamed from: W.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$cancelPlacementAnimation$1", f = "LazyLayoutItemAnimation.kt", l = {106}, m = "invokeSuspend", v = 1)
public final class C2665y extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W.C2659s f24644b;

    public C2665y(W.C2659s r1, kotlin.coroutines.Continuation<? super W.C2665y> r2) {
            r0 = this;
            r0.f24644b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            W.y r1 = new W.y
            W.s r0 = r0.f24644b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            W.y r0 = (W.C2665y) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f24643a
            r2 = 0
            r4 = 1
            W.s r5 = r6.f24644b
            if (r1 == 0) goto L19
            if (r1 != r4) goto L11
            p020ai.r.b(r7)
            goto L2c
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L19:
            p020ai.r.b(r7)
            I.c<O1.j, I.p> r7 = r5.f24593o
            O1.j r1 = new O1.j
            r1.<init>(r2)
            r6.f24643a = r4
            java.lang.Object r6 = r7.e(r1, r6)
            if (r6 != r0) goto L2c
            return r0
        L2c:
            int r6 = W.C2659s.f24579t
            r5.g(r2)
            r6 = 0
            r5.f(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
