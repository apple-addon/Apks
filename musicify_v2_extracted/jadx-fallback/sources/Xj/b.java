package Xj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Nj.AbstractC1704i0 implements java.util.concurrent.Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Xj.b f26480b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Nj.C f26481c = null;

    static {
            Xj.b r0 = new Xj.b
            r0.<init>()
            Xj.b.f26480b = r0
            Xj.j r0 = Xj.j.f26494b
            int r1 = Uj.z.f22965a
            r2 = 64
            if (r2 >= r1) goto L10
            goto L11
        L10:
            r1 = r2
        L11:
            r2 = 12
            java.lang.String r3 = "kotlinx.coroutines.io.parallelism"
            int r1 = Bh.b.i(r1, r2, r3)
            r2 = 0
            Nj.C r0 = r0.v0(r1, r2)
            Xj.b.f26481c = r0
            return
    }

    @Override // Nj.C
    public final void c0(p108ei.e r1, java.lang.Runnable r2) {
            r0 = this;
            Nj.C r0 = Xj.b.f26481c
            r0.c0(r1, r2)
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot be invoked on Dispatchers.IO"
            r1.<init>(r0)
            throw r1
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r2) {
            r1 = this;
            ei.f r0 = p108ei.f.f57341a
            r1.c0(r0, r2)
            return
    }

    @Override // Nj.C
    public final void l0(p108ei.e r1, java.lang.Runnable r2) {
            r0 = this;
            Nj.C r0 = Xj.b.f26481c
            r0.l0(r1, r2)
            return
    }

    @Override // Nj.C
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "Dispatchers.IO"
            return r0
    }

    @Override // Nj.C
    public final Nj.C v0(int r1, java.lang.String r2) {
            r0 = this;
            r0 = 0
            Xj.j r2 = Xj.j.f26494b
            Nj.C r0 = r2.v0(r1, r0)
            return r0
    }

    @Override // Nj.AbstractC1704i0
    public final java.util.concurrent.Executor z0() {
            r0 = this;
            return r0
    }
}
