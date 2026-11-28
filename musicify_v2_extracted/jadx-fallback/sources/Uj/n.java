package Uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class n<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f22946a = null;
    private volatile /* synthetic */ java.lang.Object _cur$volatile;

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "_cur$volatile"
            java.lang.Class<Uj.n> r2 = Uj.n.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            Uj.n.f22946a = r0
            return
    }

    public n() {
            r3 = this;
            r3.<init>()
            Uj.o r0 = new Uj.o
            r1 = 8
            r2 = 0
            r0.<init>(r1, r2)
            r3._cur$volatile = r0
            return
    }

    public final boolean a(java.lang.Runnable r5) {
            r4 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Uj.n.f22946a
            java.lang.Object r1 = r0.get(r4)
            Uj.o r1 = (Uj.o) r1
            int r2 = r1.a(r5)
            r3 = 1
            if (r2 == 0) goto L29
            if (r2 == r3) goto L17
            r0 = 2
            if (r2 == r0) goto L15
            goto L0
        L15:
            r4 = 0
            return r4
        L17:
            Uj.o r2 = r1.c()
        L1b:
            boolean r3 = r0.compareAndSet(r4, r1, r2)
            if (r3 == 0) goto L22
            goto L0
        L22:
            java.lang.Object r3 = r0.get(r4)
            if (r3 == r1) goto L1b
            goto L0
        L29:
            return r3
    }

    public final void b() {
            r4 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Uj.n.f22946a
            java.lang.Object r1 = r0.get(r4)
            Uj.o r1 = (Uj.o) r1
            boolean r2 = r1.b()
            if (r2 == 0) goto Lf
            return
        Lf:
            Uj.o r2 = r1.c()
        L13:
            boolean r3 = r0.compareAndSet(r4, r1, r2)
            if (r3 == 0) goto L1a
            goto L0
        L1a:
            java.lang.Object r3 = r0.get(r4)
            if (r3 == r1) goto L13
            goto L0
    }

    public final int c() {
            r4 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Uj.n.f22946a
            java.lang.Object r4 = r0.get(r4)
            Uj.o r4 = (Uj.o) r4
            r4.getClass()
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Uj.o.f22948f
            long r0 = r0.get(r4)
            r2 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r2 = r2 & r0
            int r4 = (int) r2
            r2 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r0 = r0 & r2
            r2 = 30
            long r0 = r0 >> r2
            int r0 = (int) r0
            int r0 = r0 - r4
            r4 = 1073741823(0x3fffffff, float:1.9999999)
            r4 = r4 & r0
            return r4
    }

    public final E d() {
            r4 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Uj.n.f22946a
            java.lang.Object r1 = r0.get(r4)
            Uj.o r1 = (Uj.o) r1
            java.lang.Object r2 = r1.d()
            Uj.y r3 = Uj.o.f22949g
            if (r2 == r3) goto L11
            return r2
        L11:
            Uj.o r2 = r1.c()
        L15:
            boolean r3 = r0.compareAndSet(r4, r1, r2)
            if (r3 == 0) goto L1c
            goto L0
        L1c:
            java.lang.Object r3 = r0.get(r4)
            if (r3 == r1) goto L15
            goto L0
    }
}
