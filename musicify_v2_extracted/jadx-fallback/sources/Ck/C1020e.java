package Ck;

/* JADX INFO: renamed from: Ck.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.DraggableKt$draggable$3$1$1$1$1$1", f = "draggable.kt", l = {36}, m = "invokeSuspend")
public final class C1020e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q.k f2313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q.b f2314c;

    public C1020e(Q.k r1, Q.b r2, kotlin.coroutines.Continuation<? super Ck.C1020e> r3) {
            r0 = this;
            r0.f2313b = r1
            r0.f2314c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Ck.e r2 = new Ck.e
            Q.k r0 = r1.f2313b
            Q.b r1 = r1.f2314c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Ck.e r0 = (Ck.C1020e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f2312a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L2c
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            Q.k r5 = r4.f2313b
            if (r5 == 0) goto L2c
            Q.a r1 = new Q.a
            Q.b r3 = r4.f2314c
            r1.<init>(r3)
            r4.f2312a = r2
            java.lang.Object r4 = r5.b(r1, r4)
            if (r4 != r0) goto L2c
            return r0
        L2c:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
