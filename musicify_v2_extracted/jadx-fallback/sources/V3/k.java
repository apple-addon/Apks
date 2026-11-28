package V3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k<T> implements V3.j.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F3.n f23437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F3.A f23439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V3.k.a<? extends T> f23440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile T f23441f;

    /* JADX INFO: compiled from: MusicApp */
    public interface a<T> {
        java.lang.Object a(android.net.Uri r1, F3.l r2) throws java.io.IOException;
    }

    public k(F3.f r2, F3.n r3, V3.k.a r4) {
            r1 = this;
            r1.<init>()
            F3.A r0 = new F3.A
            r0.<init>(r2)
            r1.f23439d = r0
            r1.f23437b = r3
            r2 = 4
            r1.f23438c = r2
            r1.f23440e = r4
            java.util.concurrent.atomic.AtomicLong r2 = R3.C1867q.f16792g
            long r2 = r2.getAndIncrement()
            r1.f23436a = r2
            return
    }

    @Override // V3.j.d
    public final void cancelLoad() {
            r0 = this;
            return
    }

    @Override // V3.j.d
    public final void load() throws java.io.IOException {
            r3 = this;
            F3.A r0 = r3.f23439d
            r1 = 0
            r0.f3705b = r1
            F3.l r0 = new F3.l
            F3.A r1 = r3.f23439d
            F3.n r2 = r3.f23437b
            r0.<init>(r1, r2)
            r0.a()     // Catch: java.lang.Throwable -> L29
            F3.A r1 = r3.f23439d     // Catch: java.lang.Throwable -> L29
            F3.f r1 = r1.f3704a     // Catch: java.lang.Throwable -> L29
            android.net.Uri r1 = r1.getUri()     // Catch: java.lang.Throwable -> L29
            r1.getClass()     // Catch: java.lang.Throwable -> L29
            V3.k$a<? extends T> r2 = r3.f23440e     // Catch: java.lang.Throwable -> L29
            java.lang.Object r1 = r2.a(r1, r0)     // Catch: java.lang.Throwable -> L29
            r3.f23441f = r1     // Catch: java.lang.Throwable -> L29
            C3.d0.h(r0)
            return
        L29:
            r3 = move-exception
            C3.d0.h(r0)
            throw r3
    }
}
