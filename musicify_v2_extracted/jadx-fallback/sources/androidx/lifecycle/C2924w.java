package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", f = "Lifecycle.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C2924w extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f31595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C2925x f31596b;

    public C2924w(androidx.lifecycle.C2925x r1, kotlin.coroutines.Continuation<? super androidx.lifecycle.C2924w> r2) {
            r0 = this;
            r0.f31596b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            androidx.lifecycle.w r0 = new androidx.lifecycle.w
            androidx.lifecycle.x r1 = r1.f31596b
            r0.<init>(r1, r3)
            r0.f31595a = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.lifecycle.w r0 = (androidx.lifecycle.C2924w) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            java.lang.Object r4 = r3.f31595a
            Nj.G r4 = (Nj.G) r4
            androidx.lifecycle.x r3 = r3.f31596b
            androidx.lifecycle.u r0 = r3.f31597a
            androidx.lifecycle.u$b r1 = r0.b()
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.INITIALIZED
            int r1 = r1.compareTo(r2)
            if (r1 < 0) goto L1d
            r0.a(r3)
            goto L25
        L1d:
            ei.e r3 = r4.getCoroutineContext()
            r4 = 0
            Nj.C1727u0.e(r3, r4)
        L25:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
