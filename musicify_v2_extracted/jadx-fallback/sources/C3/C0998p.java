package C3;

/* JADX INFO: renamed from: C3.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0998p<E> implements java.lang.Iterable<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f1798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f1799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.Set<E> f1800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.List<E> f1801d;

    public C0998p() {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f1798a = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f1799b = r0
            java.util.Set r0 = java.util.Collections.EMPTY_SET
            r1.f1800c = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.f1801d = r0
            return
    }

    public final int d(androidx.media3.exoplayer.drm.j.a r3) {
            r2 = this;
            java.lang.Object r0 = r2.f1798a
            monitor-enter(r0)
            java.util.HashMap r1 = r2.f1799b     // Catch: java.lang.Throwable -> L18
            boolean r1 = r1.containsKey(r3)     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L1a
            java.util.HashMap r2 = r2.f1799b     // Catch: java.lang.Throwable -> L18
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Throwable -> L18
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Throwable -> L18
            int r2 = r2.intValue()     // Catch: java.lang.Throwable -> L18
            goto L1b
        L18:
            r2 = move-exception
            goto L1d
        L1a:
            r2 = 0
        L1b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            return r2
        L1d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            throw r2
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<E> iterator() {
            r1 = this;
            java.lang.Object r0 = r1.f1798a
            monitor-enter(r0)
            java.util.List<E> r1 = r1.f1801d     // Catch: java.lang.Throwable -> Lb
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            return r1
        Lb:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r1
    }
}
