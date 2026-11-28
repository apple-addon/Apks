package Qh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum g extends java.lang.Enum<Qh.g> implements zk.c {
    private static final /* synthetic */ Qh.g[] $VALUES = null;
    public static final Qh.g CANCELLED = null;

    static {
            Qh.g r0 = new Qh.g
            java.lang.String r1 = "CANCELLED"
            r2 = 0
            r0.<init>(r1, r2)
            Qh.g.CANCELLED = r0
            Qh.g[] r0 = new Qh.g[]{r0}
            Qh.g.$VALUES = r0
            return
    }

    public g() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static void a(java.util.concurrent.atomic.AtomicReference r2) {
            java.lang.Object r0 = r2.get()
            zk.c r0 = (zk.c) r0
            Qh.g r1 = Qh.g.CANCELLED
            if (r0 == r1) goto L17
            java.lang.Object r2 = r2.getAndSet(r1)
            zk.c r2 = (zk.c) r2
            if (r2 == r1) goto L17
            if (r2 == 0) goto L17
            r2.cancel()
        L17:
            return
    }

    public static boolean e(java.util.concurrent.atomic.AtomicReference<zk.c> r1, zk.c r2) {
            java.lang.String r0 = "s is null"
            java.util.Objects.requireNonNull(r2, r0)
        L5:
            r0 = 0
            boolean r0 = r1.compareAndSet(r0, r2)
            if (r0 == 0) goto Le
            r1 = 1
            return r1
        Le:
            java.lang.Object r0 = r1.get()
            if (r0 == 0) goto L5
            r2.cancel()
            java.lang.Object r1 = r1.get()
            Qh.g r2 = Qh.g.CANCELLED
            if (r1 == r2) goto L29
            Bh.e r1 = new Bh.e
            java.lang.String r2 = "Subscription already set!"
            r1.<init>(r2)
            Vh.a.a(r1)
        L29:
            r1 = 0
            return r1
    }

    public static boolean g(long r2) {
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 > 0) goto L16
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "n > 0 required but it was "
            java.lang.String r2 = C3.J.b(r2, r1)
            r0.<init>(r2)
            Vh.a.a(r0)
            r2 = 0
            return r2
        L16:
            r2 = 1
            return r2
    }

    public static boolean n(zk.c r1, zk.c r2) {
            r0 = 0
            if (r2 != 0) goto Le
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "next is null"
            r1.<init>(r2)
            Vh.a.a(r1)
            return r0
        Le:
            if (r1 == 0) goto L1e
            r2.cancel()
            Bh.e r1 = new Bh.e
            java.lang.String r2 = "Subscription already set!"
            r1.<init>(r2)
            Vh.a.a(r1)
            return r0
        L1e:
            r1 = 1
            return r1
    }

    public static Qh.g valueOf(java.lang.String r1) {
            java.lang.Class<Qh.g> r0 = Qh.g.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Qh.g r1 = (Qh.g) r1
            return r1
    }

    public static Qh.g[] values() {
            Qh.g[] r0 = Qh.g.$VALUES
            java.lang.Object r0 = r0.clone()
            Qh.g[] r0 = (Qh.g[]) r0
            return r0
    }

    @Override // zk.c
    public final void cancel() {
            r0 = this;
            return
    }

    @Override // zk.c
    public final void s(long r1) {
            r0 = this;
            return
    }
}
