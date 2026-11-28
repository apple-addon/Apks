package p518zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O extends p518zd.T<java.util.concurrent.atomic.AtomicInteger> {
    public O() {
            r1 = this;
            java.lang.Class<java.util.concurrent.atomic.AtomicInteger> r0 = java.util.concurrent.atomic.AtomicInteger.class
            r1.<init>(r0)
            return
    }

    @Override // p303od.l
    public final void f(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.util.concurrent.atomic.AtomicInteger r1 = (java.util.concurrent.atomic.AtomicInteger) r1
            int r0 = r1.get()
            r2.u(r0)
            return
    }
}
