package Bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j<K, V> implements java.io.Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient int f1256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient java.util.concurrent.ConcurrentHashMap<K, V> f1257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int f1258c;

    public j(int r4, int r5) {
            r3 = this;
            r3.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r1 = 1061997773(0x3f4ccccd, float:0.8)
            r2 = 4
            r0.<init>(r4, r1, r2)
            r3.f1257b = r0
            r3.f1256a = r5
            return
    }

    private void readObject(java.io.ObjectInputStream r1) throws java.io.IOException {
            r0 = this;
            int r1 = r1.readInt()
            r0.f1258c = r1
            return
    }

    private void writeObject(java.io.ObjectOutputStream r1) throws java.io.IOException {
            r0 = this;
            int r0 = r0.f1258c
            r1.writeInt(r0)
            return
    }

    public final void a(java.io.Serializable r3, java.lang.Object r4) {
            r2 = this;
            java.util.concurrent.ConcurrentHashMap<K, V> r0 = r2.f1257b
            int r0 = r0.size()
            int r1 = r2.f1256a
            if (r0 < r1) goto L1f
            monitor-enter(r2)
            java.util.concurrent.ConcurrentHashMap<K, V> r0 = r2.f1257b     // Catch: java.lang.Throwable -> L1c
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L1c
            int r1 = r2.f1256a     // Catch: java.lang.Throwable -> L1c
            if (r0 < r1) goto L1a
            java.util.concurrent.ConcurrentHashMap<K, V> r0 = r2.f1257b     // Catch: java.lang.Throwable -> L1c
            r0.clear()     // Catch: java.lang.Throwable -> L1c
        L1a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
            goto L1f
        L1c:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
            throw r3
        L1f:
            java.util.concurrent.ConcurrentHashMap<K, V> r2 = r2.f1257b
            r2.put(r3, r4)
            return
    }

    public final void b(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            java.util.concurrent.ConcurrentHashMap<K, V> r0 = r2.f1257b
            int r0 = r0.size()
            int r1 = r2.f1256a
            if (r0 < r1) goto L1f
            monitor-enter(r2)
            java.util.concurrent.ConcurrentHashMap<K, V> r0 = r2.f1257b     // Catch: java.lang.Throwable -> L1c
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L1c
            int r1 = r2.f1256a     // Catch: java.lang.Throwable -> L1c
            if (r0 < r1) goto L1a
            java.util.concurrent.ConcurrentHashMap<K, V> r0 = r2.f1257b     // Catch: java.lang.Throwable -> L1c
            r0.clear()     // Catch: java.lang.Throwable -> L1c
        L1a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
            goto L1f
        L1c:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
            throw r3
        L1f:
            java.util.concurrent.ConcurrentHashMap<K, V> r2 = r2.f1257b
            r2.putIfAbsent(r3, r4)
            return
    }

    public java.lang.Object readResolve() {
            r1 = this;
            Bd.j r0 = new Bd.j
            int r1 = r1.f1258c
            r0.<init>(r1, r1)
            return r0
    }
}
