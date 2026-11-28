package O7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Dh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O7.g f14787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.atomic.AtomicInteger f14788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.List f14789c;

    public /* synthetic */ f(O7.g r1, java.util.concurrent.atomic.AtomicInteger r2, java.util.List r3) {
            r0 = this;
            r0.<init>()
            r0.f14787a = r1
            r0.f14788b = r2
            r0.f14789c = r3
            return
    }

    @Override // Dh.a
    public final void run() {
            r4 = this;
            O7.g r0 = r4.f14787a
            r0.getClass()
            java.util.concurrent.atomic.AtomicInteger r1 = r4.f14788b
            int r1 = r1.decrementAndGet()
            if (r1 > 0) goto L3b
            O7.a r1 = new O7.a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "REPAIRED "
            r2.<init>(r3)
            java.util.List r4 = r4.f14789c
            int r4 = r4.size()
            r2.append(r4)
            java.lang.String r4 = " artwork instances"
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            r1.<init>(r4)
            p080dc.c.c(r1)
            r4 = 4
            r0.f14794d = r4
            Xh.b r0 = r0.f14795e
            O7.d r1 = new O7.d
            r1.<init>(r4)
            r0.c(r1)
        L3b:
            return
    }
}
