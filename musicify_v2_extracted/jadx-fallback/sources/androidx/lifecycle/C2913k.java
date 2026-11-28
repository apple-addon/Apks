package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.lifecycle.EmittedSource$disposeNow$2", f = "CoroutineLiveData.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C2913k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C2912j f31575a;

    public C2913k(androidx.lifecycle.C2912j r1, kotlin.coroutines.Continuation<? super androidx.lifecycle.C2913k> r2) {
            r0 = this;
            r0.f31575a = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            androidx.lifecycle.k r1 = new androidx.lifecycle.k
            androidx.lifecycle.j r0 = r0.f31575a
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.lifecycle.k r0 = (androidx.lifecycle.C2913k) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            androidx.lifecycle.j r1 = r1.f31575a
            boolean r2 = r1.f31569c
            if (r2 != 0) goto L15
            androidx.lifecycle.CoroutineLiveData r2 = r1.f31568b
            androidx.lifecycle.H<?> r0 = r1.f31567a
            r2.removeSource(r0)
            r2 = 1
            r1.f31569c = r2
        L15:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
