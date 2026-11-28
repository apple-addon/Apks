package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class n implements wk.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wk.I f82436a;

    public n(wk.I r2) {
            r1 = this;
            java.lang.String r0 = "delegate"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f82436a = r2
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
            r0 = this;
            wk.I r0 = r0.f82436a
            r0.close()
            return
    }

    @Override // wk.I
    public long m0(wk.C6716f r2, long r3) throws java.io.IOException {
            r1 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.l.g(r2, r0)
            wk.I r1 = r1.f82436a
            long r1 = r1.m0(r2, r3)
            return r1
    }

    @Override // wk.I
    public final wk.J q() {
            r0 = this;
            wk.I r0 = r0.f82436a
            wk.J r0 = r0.q()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r2.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            r1 = 40
            r0.append(r1)
            wk.I r2 = r2.f82436a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
