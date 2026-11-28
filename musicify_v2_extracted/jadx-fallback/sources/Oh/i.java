package Oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends java.util.concurrent.atomic.AtomicLong implements java.util.concurrent.ThreadFactory {
    private static final long serialVersionUID = -7789753024099756196L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f15129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15131c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.lang.Thread {
    }

    public i(java.lang.String r3) {
            r2 = this;
            r0 = 5
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public i(java.lang.String r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f15129a = r1
            r0.f15130b = r2
            r0.f15131c = r3
            return
    }

    @Override // java.util.concurrent.ThreadFactory
    public final java.lang.Thread newThread(java.lang.Runnable r4) {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = r3.f15129a
            r0.<init>(r1)
            r1 = 45
            r0.append(r1)
            long r1 = r3.incrementAndGet()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            boolean r1 = r3.f15131c
            if (r1 == 0) goto L21
            Oh.i$a r1 = new Oh.i$a
            r1.<init>(r4, r0)
            goto L26
        L21:
            java.lang.Thread r1 = new java.lang.Thread
            r1.<init>(r4, r0)
        L26:
            int r3 = r3.f15130b
            r1.setPriority(r3)
            r3 = 1
            r1.setDaemon(r3)
            return r1
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RxThreadFactory["
            r0.<init>(r1)
            java.lang.String r2 = r2.f15129a
            java.lang.String r1 = "]"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
