package Rj;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z<T> implements Continuation<T>, p150gi.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Continuation<T> f18544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p108ei.e f18545b;

    /* JADX WARN: Multi-variable type inference failed */
    public z(Continuation<? super T> continuation, p108ei.e eVar) {
        this.f18544a = continuation;
        this.f18545b = eVar;
    }

    @Override // p150gi.d
    public final p150gi.d getCallerFrame() {
        Continuation<T> continuation = this.f18544a;
        if (continuation instanceof p150gi.d) {
            return (p150gi.d) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
        return this.f18545b;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.f18544a.resumeWith(obj);
    }
}
