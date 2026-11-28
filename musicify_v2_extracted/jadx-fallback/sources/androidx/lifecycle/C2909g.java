package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.lifecycle.CoroutineLiveDataKt$addDisposableSource$2", f = "CoroutineLiveData.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C2909g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super androidx.lifecycle.C2912j>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.CoroutineLiveData f31557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.H<java.lang.Object> f31558b;

    public C2909g(androidx.lifecycle.CoroutineLiveData r1, androidx.lifecycle.H r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f31557a = r1
            r0.f31558b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            androidx.lifecycle.g r2 = new androidx.lifecycle.g
            androidx.lifecycle.CoroutineLiveData r0 = r1.f31557a
            androidx.lifecycle.H<java.lang.Object> r1 = r1.f31558b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super androidx.lifecycle.C2912j> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.lifecycle.g r0 = (androidx.lifecycle.C2909g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r3)
            I.t0 r3 = new I.t0
            androidx.lifecycle.CoroutineLiveData r0 = r2.f31557a
            r1 = 2
            r3.<init>(r0, r1)
            androidx.lifecycle.CoroutineLiveDataKt$sam$androidx_lifecycle_Observer$0 r1 = new androidx.lifecycle.CoroutineLiveDataKt$sam$androidx_lifecycle_Observer$0
            r1.<init>(r3)
            androidx.lifecycle.H<java.lang.Object> r2 = r2.f31558b
            r0.addSource(r2, r1)
            androidx.lifecycle.j r3 = new androidx.lifecycle.j
            r3.<init>(r2, r0)
            return r3
    }
}
