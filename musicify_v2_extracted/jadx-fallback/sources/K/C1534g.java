package K;

/* JADX INFO: renamed from: K.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.AbstractClickableNode$onFocusChange$1$1", f = "Clickable.kt", l = {1458}, m = "invokeSuspend", v = 1)
public final class C1534g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K.AbstractC1526c f9675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q.m.b f9676c;

    public C1534g(K.AbstractC1526c r1, Q.m.b r2, kotlin.coroutines.Continuation<? super K.C1534g> r3) {
            r0 = this;
            r0.f9675b = r1
            r0.f9676c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            K.g r2 = new K.g
            K.c r0 = r1.f9675b
            Q.m$b r1 = r1.f9676c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            K.g r0 = (K.C1534g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f9674a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L2e
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            K.c r5 = r4.f9675b
            Q.k r5 = r5.f9583Q
            if (r5 == 0) goto L2e
            Q.m$a r1 = new Q.m$a
            Q.m$b r3 = r4.f9676c
            r1.<init>(r3)
            r4.f9674a = r2
            java.lang.Object r4 = r5.b(r1, r4)
            if (r4 != r0) goto L2e
            return r0
        L2e:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
