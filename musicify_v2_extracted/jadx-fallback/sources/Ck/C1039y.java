package Ck;

/* JADX INFO: renamed from: Ck.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.ReorderableLazyCollectionKt$ReorderableCollectionItem$3$1", f = "ReorderableLazyCollection.kt", l = {}, m = "invokeSuspend")
public final class C1039y extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f2450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ck.K<?> f2451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2452c;

    public C1039y(boolean r1, Ck.K<?> r2, java.lang.Object r3, kotlin.coroutines.Continuation<? super Ck.C1039y> r4) {
            r0 = this;
            r0.f2450a = r1
            r0.f2451b = r2
            r0.f2452c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Ck.y r3 = new Ck.y
            java.lang.Object r0 = r2.f2452c
            boolean r1 = r2.f2450a
            Ck.K<?> r2 = r2.f2451b
            r3.<init>(r1, r2, r0, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Ck.y r0 = (Ck.C1039y) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            java.lang.Object r2 = r1.f2452c
            boolean r0 = r1.f2450a
            Ck.K<?> r1 = r1.f2451b
            if (r0 == 0) goto L13
            java.util.HashSet<java.lang.Object> r1 = r1.f2234r
            r1.add(r2)
            goto L18
        L13:
            java.util.HashSet<java.lang.Object> r1 = r1.f2234r
            r1.remove(r2)
        L18:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
