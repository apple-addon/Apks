package Xj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends Xj.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Xj.c f26482c = null;

    static {
            Xj.c r0 = new Xj.c
            int r2 = Xj.i.f26490c
            int r6 = Xj.i.f26491d
            long r3 = Xj.i.f26492e
            java.lang.String r5 = Xj.i.f26488a
            r0.<init>()
            Xj.a r1 = new Xj.a
            r1.<init>(r2, r3, r5, r6)
            r0.f26484b = r1
            Xj.c.f26482c = r0
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Dispatchers.Default cannot be closed"
            r1.<init>(r0)
            throw r1
    }

    @Override // Nj.C
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "Dispatchers.Default"
            return r0
    }

    @Override // Nj.C
    public final Nj.C v0(int r1, java.lang.String r2) {
            r0 = this;
            G.b.f(r1)
            int r2 = Xj.i.f26490c
            if (r1 < r2) goto L8
            return r0
        L8:
            r2 = 0
            Nj.C r0 = super.v0(r1, r2)
            return r0
    }
}
