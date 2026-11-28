package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<K.Q0.a> f9520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zj.c f9521b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K.O0 f9522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Nj.InterfaceC1721r0 f9523b;

        public a(K.O0 r1, Nj.InterfaceC1721r0 r2) {
                r0 = this;
                r0.<init>()
                r0.f9522a = r1
                r0.f9523b = r2
                return
        }
    }

    public Q0() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r1 = 0
            r0.<init>(r1)
            r2.f9520a = r0
            Zj.c r0 = Zj.d.a()
            r2.f9521b = r0
            return
    }

    public static final void a(K.Q0 r4, K.Q0.a r5) {
        L0:
            java.util.concurrent.atomic.AtomicReference<K.Q0$a> r0 = r4.f9520a
            java.lang.Object r1 = r0.get()
            K.Q0$a r1 = (K.Q0.a) r1
            if (r1 == 0) goto L1d
            K.O0 r2 = r5.f9522a
            K.O0 r3 = r1.f9522a
            int r2 = r2.compareTo(r3)
            if (r2 < 0) goto L15
            goto L1d
        L15:
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Current mutation had a higher priority"
            r4.<init>(r5)
            throw r4
        L1d:
            boolean r2 = r0.compareAndSet(r1, r5)
            if (r2 == 0) goto L33
            if (r1 == 0) goto L32
            K.P0 r4 = new K.P0
            java.lang.String r5 = "Mutation interrupted"
            r0 = 1
            r4.<init>(r5, r0)
            Nj.r0 r5 = r1.f9523b
            r5.a(r4)
        L32:
            return
        L33:
            java.lang.Object r2 = r0.get()
            if (r2 == r1) goto L1d
            goto L0
    }
}
