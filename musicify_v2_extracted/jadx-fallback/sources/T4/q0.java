package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q0<T> implements T4.p0<T>, Nj.G, Pj.w<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pj.c f21058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.G f21059b;

    public q0(Nj.G r2, Pj.c r3) {
            r1 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f21058a = r3
            r1.f21059b = r2
            return
    }

    @Override // Pj.w
    public final boolean H(java.lang.Throwable r2) {
            r1 = this;
            Pj.c r1 = r1.f21058a
            r2 = 0
            r0 = 0
            boolean r1 = r1.h(r0, r2)
            return r1
    }

    @Override // Pj.w
    public final java.lang.Object I(T r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Pj.c r0 = r0.f21058a
            java.lang.Object r0 = r0.I(r1, r2)
            return r0
    }

    @Override // Pj.w
    public final java.lang.Object e(T r1) {
            r0 = this;
            Pj.c r0 = r0.f21058a
            java.lang.Object r0 = r0.e(r1)
            return r0
    }

    @Override // Nj.G
    public final p108ei.e getCoroutineContext() {
            r0 = this;
            Nj.G r0 = r0.f21059b
            ei.e r0 = r0.getCoroutineContext()
            return r0
    }
}
