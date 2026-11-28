package F;

/* JADX INFO: renamed from: F.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1114w<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G.c<K, V> f3680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G.b f3681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3684f;

    public C1114w(int r1) {
            r0 = this;
            r0.<init>()
            r0.f3679a = r1
            if (r1 <= 0) goto L16
            G.c r1 = new G.c
            r1.<init>()
            r0.f3680b = r1
            G.b r1 = new G.b
            r1.<init>()
            r0.f3681c = r1
            return
        L16:
            java.lang.String r0 = "maxSize <= 0"
            E.a.l(r0)
            r0 = 0
            throw r0
    }

    public V a(K r1) {
            r0 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            return r0
    }

    public void b(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "oldValue"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    public final V c(K r6) {
            r5 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r6, r0)
            G.b r0 = r5.f3681c
            monitor-enter(r0)
            G.c<K, V> r1 = r5.f3680b     // Catch: java.lang.Throwable -> L1d
            r1.getClass()     // Catch: java.lang.Throwable -> L1d
            java.util.LinkedHashMap<K, V> r1 = r1.f4529a     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r1 = r1.get(r6)     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto L1f
            int r6 = r5.f3683e     // Catch: java.lang.Throwable -> L1d
            int r6 = r6 + 1
            r5.f3683e = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r0)
            return r1
        L1d:
            r5 = move-exception
            goto L65
        L1f:
            int r1 = r5.f3684f     // Catch: java.lang.Throwable -> L1d
            int r1 = r1 + 1
            r5.f3684f = r1     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r0)
            java.lang.Object r0 = r5.a(r6)
            if (r0 != 0) goto L2e
            r5 = 0
            return r5
        L2e:
            G.b r1 = r5.f3681c
            monitor-enter(r1)
            G.c<K, V> r2 = r5.f3680b     // Catch: java.lang.Throwable -> L49
            r2.getClass()     // Catch: java.lang.Throwable -> L49
            java.util.LinkedHashMap<K, V> r2 = r2.f4529a     // Catch: java.lang.Throwable -> L49
            java.lang.Object r2 = r2.put(r6, r0)     // Catch: java.lang.Throwable -> L49
            if (r2 == 0) goto L4b
            G.c<K, V> r3 = r5.f3680b     // Catch: java.lang.Throwable -> L49
            r3.getClass()     // Catch: java.lang.Throwable -> L49
            java.util.LinkedHashMap<K, V> r3 = r3.f4529a     // Catch: java.lang.Throwable -> L49
            r3.put(r6, r2)     // Catch: java.lang.Throwable -> L49
            goto L56
        L49:
            r5 = move-exception
            goto L63
        L4b:
            int r3 = r5.f3682d     // Catch: java.lang.Throwable -> L49
            int r4 = r5.f(r6, r0)     // Catch: java.lang.Throwable -> L49
            int r3 = r3 + r4
            r5.f3682d = r3     // Catch: java.lang.Throwable -> L49
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L49
        L56:
            monitor-exit(r1)
            if (r2 == 0) goto L5d
            r5.b(r6, r0, r2)
            return r2
        L5d:
            int r6 = r5.f3679a
            r5.i(r6)
            return r0
        L63:
            monitor-exit(r1)
            throw r5
        L65:
            monitor-exit(r0)
            throw r5
    }

    public final V d(K r5, V r6) {
            r4 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r5, r0)
            G.b r0 = r4.f3681c
            monitor-enter(r0)
            int r1 = r4.f3682d     // Catch: java.lang.Throwable -> L28
            int r2 = r4.f(r5, r6)     // Catch: java.lang.Throwable -> L28
            int r1 = r1 + r2
            r4.f3682d = r1     // Catch: java.lang.Throwable -> L28
            G.c<K, V> r1 = r4.f3680b     // Catch: java.lang.Throwable -> L28
            r1.getClass()     // Catch: java.lang.Throwable -> L28
            java.util.LinkedHashMap<K, V> r1 = r1.f4529a     // Catch: java.lang.Throwable -> L28
            java.lang.Object r1 = r1.put(r5, r6)     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto L2a
            int r2 = r4.f3682d     // Catch: java.lang.Throwable -> L28
            int r3 = r4.f(r5, r1)     // Catch: java.lang.Throwable -> L28
            int r2 = r2 - r3
            r4.f3682d = r2     // Catch: java.lang.Throwable -> L28
            goto L2a
        L28:
            r4 = move-exception
            goto L38
        L2a:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L28
            monitor-exit(r0)
            if (r1 == 0) goto L32
            r4.b(r5, r1, r6)
        L32:
            int r5 = r4.f3679a
            r4.i(r5)
            return r1
        L38:
            monitor-exit(r0)
            throw r4
    }

    public final V e(K r5) {
            r4 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r5, r0)
            G.b r0 = r4.f3681c
            monitor-enter(r0)
            G.c<K, V> r1 = r4.f3680b     // Catch: java.lang.Throwable -> L1f
            r1.getClass()     // Catch: java.lang.Throwable -> L1f
            java.util.LinkedHashMap<K, V> r1 = r1.f4529a     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r1 = r1.remove(r5)     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L21
            int r2 = r4.f3682d     // Catch: java.lang.Throwable -> L1f
            int r3 = r4.f(r5, r1)     // Catch: java.lang.Throwable -> L1f
            int r2 = r2 - r3
            r4.f3682d = r2     // Catch: java.lang.Throwable -> L1f
            goto L21
        L1f:
            r4 = move-exception
            goto L2b
        L21:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r0)
            if (r1 == 0) goto L2a
            r0 = 0
            r4.b(r5, r1, r0)
        L2a:
            return r1
        L2b:
            monitor-exit(r0)
            throw r4
    }

    public final int f(K r2, V r3) {
            r1 = this;
            int r1 = r1.g(r2, r3)
            if (r1 < 0) goto L7
            return r1
        L7:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "Negative size: "
            r1.<init>(r0)
            r1.append(r2)
            r2 = 61
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "message"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>(r1)
            throw r2
    }

    public int g(K r1, V r2) {
            r0 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 1
            return r0
    }

    public final java.util.LinkedHashMap h() {
            r4 = this;
            G.b r0 = r4.f3681c
            monitor-enter(r0)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L44
            G.c<K, V> r2 = r4.f3680b     // Catch: java.lang.Throwable -> L44
            java.util.LinkedHashMap<K, V> r2 = r2.f4529a     // Catch: java.lang.Throwable -> L44
            java.util.Set r2 = r2.entrySet()     // Catch: java.lang.Throwable -> L44
            java.lang.String r3 = "<get-entries>(...)"
            kotlin.jvm.internal.l.f(r2, r3)     // Catch: java.lang.Throwable -> L44
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L44
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L44
            G.c<K, V> r4 = r4.f3680b     // Catch: java.lang.Throwable -> L44
            java.util.LinkedHashMap<K, V> r4 = r4.f4529a     // Catch: java.lang.Throwable -> L44
            java.util.Set r4 = r4.entrySet()     // Catch: java.lang.Throwable -> L44
            java.lang.String r2 = "<get-entries>(...)"
            kotlin.jvm.internal.l.f(r4, r2)     // Catch: java.lang.Throwable -> L44
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch: java.lang.Throwable -> L44
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L44
        L2c:
            boolean r2 = r4.hasNext()     // Catch: java.lang.Throwable -> L44
            if (r2 == 0) goto L46
            java.lang.Object r2 = r4.next()     // Catch: java.lang.Throwable -> L44
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L44
            java.lang.Object r3 = r2.getKey()     // Catch: java.lang.Throwable -> L44
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L44
            r1.put(r3, r2)     // Catch: java.lang.Throwable -> L44
            goto L2c
        L44:
            r4 = move-exception
            goto L48
        L46:
            monitor-exit(r0)
            return r1
        L48:
            monitor-exit(r0)
            throw r4
    }

    public final void i(int r6) {
            r5 = this;
        L0:
            G.b r0 = r5.f3681c
            monitor-enter(r0)
            int r1 = r5.f3682d     // Catch: java.lang.Throwable -> L16
            if (r1 < 0) goto L1a
            G.c<K, V> r1 = r5.f3680b     // Catch: java.lang.Throwable -> L16
            java.util.LinkedHashMap<K, V> r1 = r1.f4529a     // Catch: java.lang.Throwable -> L16
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L18
            int r1 = r5.f3682d     // Catch: java.lang.Throwable -> L16
            if (r1 != 0) goto L1a
            goto L18
        L16:
            r5 = move-exception
            goto L75
        L18:
            r1 = 1
            goto L1b
        L1a:
            r1 = 0
        L1b:
            if (r1 == 0) goto L6d
            int r1 = r5.f3682d     // Catch: java.lang.Throwable -> L16
            if (r1 <= r6) goto L6b
            G.c<K, V> r1 = r5.f3680b     // Catch: java.lang.Throwable -> L16
            java.util.LinkedHashMap<K, V> r1 = r1.f4529a     // Catch: java.lang.Throwable -> L16
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L2c
            goto L6b
        L2c:
            G.c<K, V> r1 = r5.f3680b     // Catch: java.lang.Throwable -> L16
            java.util.LinkedHashMap<K, V> r1 = r1.f4529a     // Catch: java.lang.Throwable -> L16
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L16
            java.lang.String r2 = "<get-entries>(...)"
            kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.lang.Throwable -> L16
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = p042bi.v.c0(r1)     // Catch: java.lang.Throwable -> L16
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L16
            if (r1 != 0) goto L45
            monitor-exit(r0)
            return
        L45:
            java.lang.Object r2 = r1.getKey()     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L16
            G.c<K, V> r3 = r5.f3680b     // Catch: java.lang.Throwable -> L16
            r3.getClass()     // Catch: java.lang.Throwable -> L16
            java.lang.String r4 = "key"
            kotlin.jvm.internal.l.g(r2, r4)     // Catch: java.lang.Throwable -> L16
            java.util.LinkedHashMap<K, V> r3 = r3.f4529a     // Catch: java.lang.Throwable -> L16
            r3.remove(r2)     // Catch: java.lang.Throwable -> L16
            int r3 = r5.f3682d     // Catch: java.lang.Throwable -> L16
            int r4 = r5.f(r2, r1)     // Catch: java.lang.Throwable -> L16
            int r3 = r3 - r4
            r5.f3682d = r3     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            r0 = 0
            r5.b(r2, r1, r0)
            goto L0
        L6b:
            monitor-exit(r0)
            return
        L6d:
            java.lang.String r5 = "LruCache.sizeOf() is reporting inconsistent results!"
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L16
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L16
            throw r6     // Catch: java.lang.Throwable -> L16
        L75:
            monitor-exit(r0)
            throw r5
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = "LruCache[maxSize="
            G.b r1 = r4.f3681c
            monitor-enter(r1)
            int r2 = r4.f3683e     // Catch: java.lang.Throwable -> L10
            int r3 = r4.f3684f     // Catch: java.lang.Throwable -> L10
            int r3 = r3 + r2
            if (r3 == 0) goto L12
            int r2 = r2 * 100
            int r2 = r2 / r3
            goto L13
        L10:
            r4 = move-exception
            goto L44
        L12:
            r2 = 0
        L13:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L10
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L10
            int r0 = r4.f3679a     // Catch: java.lang.Throwable -> L10
            r3.append(r0)     // Catch: java.lang.Throwable -> L10
            java.lang.String r0 = ",hits="
            r3.append(r0)     // Catch: java.lang.Throwable -> L10
            int r0 = r4.f3683e     // Catch: java.lang.Throwable -> L10
            r3.append(r0)     // Catch: java.lang.Throwable -> L10
            java.lang.String r0 = ",misses="
            r3.append(r0)     // Catch: java.lang.Throwable -> L10
            int r4 = r4.f3684f     // Catch: java.lang.Throwable -> L10
            r3.append(r4)     // Catch: java.lang.Throwable -> L10
            java.lang.String r4 = ",hitRate="
            r3.append(r4)     // Catch: java.lang.Throwable -> L10
            r3.append(r2)     // Catch: java.lang.Throwable -> L10
            java.lang.String r4 = "%]"
            r3.append(r4)     // Catch: java.lang.Throwable -> L10
            java.lang.String r4 = r3.toString()     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)
            return r4
        L44:
            monitor-exit(r1)
            throw r4
    }
}
