package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m implements wk.G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wk.G f82435a;

    public m(wk.G r2) {
            r1 = this;
            java.lang.String r0 = "delegate"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f82435a = r2
            return
    }

    @Override // wk.G
    public void a0(wk.C6716f r2, long r3) throws java.io.IOException {
            r1 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r2, r0)
            wk.G r1 = r1.f82435a
            r1.a0(r2, r3)
            return
    }

    @Override // wk.G, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
            r0 = this;
            wk.G r0 = r0.f82435a
            r0.close()
            return
    }

    @Override // wk.G, java.io.Flushable
    public void flush() throws java.io.IOException {
            r0 = this;
            wk.G r0 = r0.f82435a
            r0.flush()
            return
    }

    @Override // wk.G
    public final wk.J q() {
            r0 = this;
            wk.G r0 = r0.f82435a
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
            wk.G r2 = r2.f82435a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
