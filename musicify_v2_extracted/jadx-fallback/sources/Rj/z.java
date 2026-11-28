package Rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z<T> implements kotlin.coroutines.Continuation<T>, p150gi.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.Continuation<T> f18544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p108ei.e f18545b;

    public z(kotlin.coroutines.Continuation<? super T> r1, p108ei.e r2) {
            r0 = this;
            r0.<init>()
            r0.f18544a = r1
            r0.f18545b = r2
            return
    }

    @Override // p150gi.d
    public final p150gi.d getCallerFrame() {
            r1 = this;
            kotlin.coroutines.Continuation<T> r1 = r1.f18544a
            boolean r0 = r1 instanceof p150gi.d
            if (r0 == 0) goto L9
            gi.d r1 = (p150gi.d) r1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
            r0 = this;
            ei.e r0 = r0.f18545b
            return r0
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(java.lang.Object r1) {
            r0 = this;
            kotlin.coroutines.Continuation<T> r0 = r0.f18544a
            r0.resumeWith(r1)
            return
    }
}
