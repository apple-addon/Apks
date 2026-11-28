package Qh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum d extends java.lang.Enum<Qh.d> implements Th.d<java.lang.Object> {
    private static final /* synthetic */ Qh.d[] $VALUES = null;
    public static final Qh.d INSTANCE = null;

    static {
            Qh.d r0 = new Qh.d
            java.lang.String r1 = "INSTANCE"
            r2 = 0
            r0.<init>(r1, r2)
            Qh.d.INSTANCE = r0
            Qh.d[] r0 = new Qh.d[]{r0}
            Qh.d.$VALUES = r0
            return
    }

    public d() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static void a(java.lang.Throwable r1, zk.b<?> r2) {
            Qh.d r0 = Qh.d.INSTANCE
            r2.d(r0)
            r2.onError(r1)
            return
    }

    public static Qh.d valueOf(java.lang.String r1) {
            java.lang.Class<Qh.d> r0 = Qh.d.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Qh.d r1 = (Qh.d) r1
            return r1
    }

    public static Qh.d[] values() {
            Qh.d[] r0 = Qh.d.$VALUES
            java.lang.Object r0 = r0.clone()
            Qh.d[] r0 = (Qh.d[]) r0
            return r0
    }

    @Override // zk.c
    public final void cancel() {
            r0 = this;
            return
    }

    @Override // Th.g
    public final void clear() {
            r0 = this;
            return
    }

    @Override // Th.c
    public final int g(int r1) {
            r0 = this;
            r0 = 2
            return r0
    }

    @Override // Th.g
    public final boolean isEmpty() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Th.g
    public final boolean offer(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Should not be called!"
            r0.<init>(r1)
            throw r0
    }

    @Override // Th.g
    public final java.lang.Object poll() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // zk.c
    public final void s(long r1) {
            r0 = this;
            Qh.g.g(r1)
            return
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "EmptySubscription"
            return r0
    }
}
