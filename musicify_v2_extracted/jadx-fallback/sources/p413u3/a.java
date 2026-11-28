package p413u3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements java.lang.AutoCloseable, Nj.G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f76407a;

    public a(p108ei.e r2) {
            r1 = this;
            java.lang.String r0 = "coroutineContext"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f76407a = r2
            return
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
            r1 = this;
            r0 = 0
            ei.e r1 = r1.f76407a
            Nj.C1727u0.e(r1, r0)
            return
    }

    @Override // Nj.G
    public final p108ei.e getCoroutineContext() {
            r0 = this;
            ei.e r0 = r0.f76407a
            return r0
    }
}
