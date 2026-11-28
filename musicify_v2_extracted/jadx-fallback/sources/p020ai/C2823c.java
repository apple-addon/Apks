package p020ai;

/* JADX INFO: renamed from: ai.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2823c<T, R> extends p020ai.AbstractC2822b<T, R> implements kotlin.coroutines.Continuation<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public hk.O f29100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.Unit f29101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlin.coroutines.Continuation<java.lang.Object> f29102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Object f29103d;

    @Override // p020ai.AbstractC2822b
    public final p129fi.a a(kotlin.Unit r1, hk.P r2) {
            r0 = this;
            r0.f29102c = r2
            r0.f29101b = r1
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            return r0
    }

    @Override // kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
            r0 = this;
            ei.f r0 = p108ei.f.f57341a
            return r0
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(java.lang.Object r2) {
            r1 = this;
            r0 = 0
            r1.f29102c = r0
            r1.f29103d = r2
            return
    }
}
