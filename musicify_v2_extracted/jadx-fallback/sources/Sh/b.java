package Sh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b implements p522zh.o, Ah.b, p522zh.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference f20648b;

    public b(int r1) {
            r0 = this;
            r0.f20647a = r1
            switch(r1) {
                case 1: goto L10;
                default: goto L5;
            }
        L5:
            r0.<init>()
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r1.<init>()
            r0.f20648b = r1
            return
        L10:
            r0.<init>()
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r1.<init>()
            r0.f20648b = r1
            return
    }

    @Override // p522zh.o
    public void a(Ah.b r2) {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r1.f20648b
            java.lang.Class r1 = r1.getClass()
            p229kg.b.d(r0, r2, r1)
            return
    }

    @Override // zk.b
    public void d(zk.c r3) {
            r2 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r2.f20648b
            java.lang.Class r2 = r2.getClass()
            java.lang.String r1 = "next is null"
            java.util.Objects.requireNonNull(r3, r1)
        Lb:
            r1 = 0
            boolean r1 = r0.compareAndSet(r1, r3)
            if (r1 == 0) goto L21
            java.lang.Object r2 = r0.get()
            zk.c r2 = (zk.c) r2
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r2.s(r0)
            return
        L21:
            java.lang.Object r1 = r0.get()
            if (r1 == 0) goto Lb
            r3.cancel()
            java.lang.Object r3 = r0.get()
            Qh.g r0 = Qh.g.CANCELLED
            if (r3 == r0) goto L35
            p229kg.b.c(r2)
        L35:
            return
    }

    @Override // Ah.b
    public final void dispose() {
            r1 = this;
            int r0 = r1.f20647a
            switch(r0) {
                case 0: goto Lb;
                default: goto L5;
            }
        L5:
            java.util.concurrent.atomic.AtomicReference r1 = r1.f20648b
            Qh.g.a(r1)
            return
        Lb:
            java.util.concurrent.atomic.AtomicReference r1 = r1.f20648b
            Eh.b.a(r1)
            return
    }

    @Override // Ah.b
    public final boolean e() {
            r1 = this;
            int r0 = r1.f20647a
            switch(r0) {
                case 0: goto L13;
                default: goto L5;
            }
        L5:
            java.util.concurrent.atomic.AtomicReference r1 = r1.f20648b
            java.lang.Object r1 = r1.get()
            Qh.g r0 = Qh.g.CANCELLED
            if (r1 != r0) goto L11
            r1 = 1
            goto L12
        L11:
            r1 = 0
        L12:
            return r1
        L13:
            java.util.concurrent.atomic.AtomicReference r1 = r1.f20648b
            java.lang.Object r1 = r1.get()
            Eh.b r0 = Eh.b.DISPOSED
            if (r1 != r0) goto L1f
            r1 = 1
            goto L20
        L1f:
            r1 = 0
        L20:
            return r1
    }
}
