package p326pg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p<T> implements Pg.b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.Object f68594c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile java.lang.Object f68595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Pg.b<T> f68596b;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p326pg.p.f68594c = r0
            return
    }

    public p(Pg.b<T> r2) {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = p326pg.p.f68594c
            r1.f68595a = r0
            r1.f68596b = r2
            return
    }

    @Override // Pg.b
    public final T get() {
            r2 = this;
            java.lang.Object r0 = r2.f68595a
            java.lang.Object r1 = p326pg.p.f68594c
            if (r0 != r1) goto L1d
            monitor-enter(r2)
            java.lang.Object r0 = r2.f68595a     // Catch: java.lang.Throwable -> L17
            if (r0 != r1) goto L19
            Pg.b<T> r0 = r2.f68596b     // Catch: java.lang.Throwable -> L17
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L17
            r2.f68595a = r0     // Catch: java.lang.Throwable -> L17
            r1 = 0
            r2.f68596b = r1     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r0 = move-exception
            goto L1b
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            return r0
        L1b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r0
        L1d:
            return r0
    }
}
