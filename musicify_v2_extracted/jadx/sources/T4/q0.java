package T4;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q0<T> implements p0<T>, Nj.G, Pj.w<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pj.c f21058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.G f21059b;

    public q0(Nj.G scope, Pj.c cVar) {
        kotlin.jvm.internal.l.g(scope, "scope");
        this.f21058a = cVar;
        this.f21059b = scope;
    }

    @Override // Pj.w
    public final boolean H(Throwable th2) {
        return this.f21058a.h(null, false);
    }

    @Override // Pj.w
    public final Object I(T t9, Continuation<? super Unit> continuation) {
        return this.f21058a.I(t9, continuation);
    }

    @Override // Pj.w
    public final Object e(T t9) {
        return this.f21058a.e(t9);
    }

    @Override // Nj.G
    public final p108ei.e getCoroutineContext() {
        return this.f21059b.getCoroutineContext();
    }
}
