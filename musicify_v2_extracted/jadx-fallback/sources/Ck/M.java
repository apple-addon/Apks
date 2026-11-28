package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.ReorderableLazyCollectionState$moveDraggingItemToEnd$job$1", f = "ReorderableLazyCollection.kt", l = {573}, m = "invokeSuspend")
public final class M extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ck.K<java.lang.Object> f2248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ck.InterfaceC1027l<java.lang.Object> f2249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ck.InterfaceC1027l<java.lang.Object> f2250d;

    public M(Ck.K<java.lang.Object> r1, Ck.InterfaceC1027l<java.lang.Object> r2, Ck.InterfaceC1027l<java.lang.Object> r3, kotlin.coroutines.Continuation<? super Ck.M> r4) {
            r0 = this;
            r0.f2248b = r1
            r0.f2249c = r2
            r0.f2250d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Ck.M r3 = new Ck.M
            Ck.l<java.lang.Object> r0 = r2.f2249c
            Ck.l<java.lang.Object> r1 = r2.f2250d
            Ck.K<java.lang.Object> r2 = r2.f2248b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Ck.M r0 = (Ck.M) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f2247a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L27
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            r3.f2247a = r2
            Ck.K<java.lang.Object> r4 = r3.f2248b
            Ck.l<java.lang.Object> r1 = r3.f2249c
            Ck.l<java.lang.Object> r2 = r3.f2250d
            java.lang.Object r3 = Ck.K.b(r4, r1, r2, r3)
            if (r3 != r0) goto L27
            return r0
        L27:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
