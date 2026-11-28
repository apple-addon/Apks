package Rh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    public final java.lang.Throwable a() {
            r2 = this;
            Rh.f$a r0 = Rh.f.f18301a
            java.lang.Object r0 = r2.get()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            Rh.f$a r1 = Rh.f.f18301a
            if (r0 == r1) goto L13
            java.lang.Object r2 = r2.getAndSet(r1)
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            return r2
        L13:
            return r0
    }

    public final boolean b(java.lang.Throwable r4) {
            r3 = this;
            Rh.f$a r0 = Rh.f.f18301a
        L2:
            java.lang.Object r0 = r3.get()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            Rh.f$a r1 = Rh.f.f18301a
            if (r0 != r1) goto Le
            r3 = 0
            return r3
        Le:
            if (r0 != 0) goto L12
            r1 = r4
            goto L1b
        L12:
            Bh.a r1 = new Bh.a
            java.lang.Throwable[] r2 = new java.lang.Throwable[]{r0, r4}
            r1.<init>(r2)
        L1b:
            boolean r2 = r3.compareAndSet(r0, r1)
            if (r2 == 0) goto L23
            r3 = 1
            return r3
        L23:
            java.lang.Object r2 = r3.get()
            if (r2 == r0) goto L1b
            goto L2
    }

    public final boolean c(java.lang.Throwable r1) {
            r0 = this;
            boolean r0 = r0.b(r1)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            Vh.a.a(r1)
            r0 = 0
            return r0
    }

    public final void d() {
            r1 = this;
            java.lang.Throwable r1 = r1.a()
            if (r1 == 0) goto Ld
            Rh.f$a r0 = Rh.f.f18301a
            if (r1 == r0) goto Ld
            Vh.a.a(r1)
        Ld:
            return
    }

    public final void e(p522zh.k<?> r2) {
            r1 = this;
            java.lang.Throwable r1 = r1.a()
            if (r1 != 0) goto La
            r2.b()
            return
        La:
            Rh.f$a r0 = Rh.f.f18301a
            if (r1 == r0) goto L11
            r2.onError(r1)
        L11:
            return
    }

    public final void f(zk.b<?> r2) {
            r1 = this;
            java.lang.Throwable r1 = r1.a()
            if (r1 != 0) goto La
            r2.b()
            return
        La:
            Rh.f$a r0 = Rh.f.f18301a
            if (r1 == r0) goto L11
            r2.onError(r1)
        L11:
            return
    }
}
