package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.ReorderableLazyCollectionState$onDragStop$1", f = "ReorderableLazyCollection.kt", l = {398}, m = "invokeSuspend")
public final class U extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ck.K<java.lang.Object> f2277b;

    public U(Ck.K<java.lang.Object> r1, kotlin.coroutines.Continuation<? super Ck.U> r2) {
            r0 = this;
            r0.f2277b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            Ck.U r1 = new Ck.U
            Ck.K<java.lang.Object> r0 = r0.f2277b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Ck.U r0 = (Ck.U) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f2276a
            Ck.K<java.lang.Object> r2 = r6.f2277b
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            p020ai.r.b(r7)
            goto L2c
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L17:
            p020ai.r.b(r7)
            I.c<U0.c, I.p> r7 = r2.f2236t
            U0.c r1 = new U0.c
            r4 = 0
            r1.<init>(r4)
            r6.f2276a = r3
            java.lang.Object r6 = r7.e(r1, r6)
            if (r6 != r0) goto L2c
            return r0
        L2c:
            z0.C0 r6 = r2.f2235s
            r7 = 0
            r6.setValue(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
