package p218k5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p256m5.b f61876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p218k5.c f61877b;

    public d(p256m5.b r2) {
            r1 = this;
            r1.<init>()
            r1.f61876a = r2
            k5.c r0 = new k5.c
            r0.<init>(r2)
            r1.f61877b = r0
            return
    }

    public final void a(android.os.Bundle r4) {
            r3 = this;
            m5.b r3 = r3.f61876a
            boolean r0 = r3.f65101e
            if (r0 != 0) goto L9
            r3.a()
        L9:
            k5.e r0 = r3.f65097a
            androidx.lifecycle.u r1 = r0.getLifecycle()
            androidx.lifecycle.u$b r1 = r1.b()
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r1 = r1.a(r2)
            if (r1 != 0) goto L3c
            boolean r0 = r3.f65103g
            if (r0 != 0) goto L34
            r0 = 0
            if (r4 == 0) goto L2e
            java.lang.String r1 = "androidx.lifecycle.BundlableSavedStateRegistry.key"
            boolean r2 = r4.containsKey(r1)
            if (r2 == 0) goto L2e
            android.os.Bundle r0 = p218k5.b.b(r1, r4)
        L2e:
            r3.f65102f = r0
            r4 = 1
            r3.f65103g = r4
            return
        L34:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "SavedStateRegistry was already restored."
            r3.<init>(r4)
            throw r3
        L3c:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "performRestore cannot be called when owner is "
            r3.<init>(r4)
            androidx.lifecycle.u r4 = r0.getLifecycle()
            androidx.lifecycle.u$b r4 = r4.b()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public final void b(android.os.Bundle r5) {
            r4 = this;
            m5.b r4 = r4.f61876a
            r0 = 0
            kotlin.Pair[] r1 = new kotlin.Pair[r0]
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            kotlin.Pair[] r0 = (kotlin.Pair[]) r0
            android.os.Bundle r0 = p352r2.c.a(r0)
            android.os.Bundle r1 = r4.f65102f
            if (r1 == 0) goto L16
            r0.putAll(r1)
        L16:
            Re.M r1 = r4.f65099c
            monitor-enter(r1)
            java.util.LinkedHashMap r4 = r4.f65100d     // Catch: java.lang.Throwable -> L43
            java.util.Set r4 = r4.entrySet()     // Catch: java.lang.Throwable -> L43
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L43
        L23:
            boolean r2 = r4.hasNext()     // Catch: java.lang.Throwable -> L43
            if (r2 == 0) goto L45
            java.lang.Object r2 = r4.next()     // Catch: java.lang.Throwable -> L43
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L43
            java.lang.Object r3 = r2.getKey()     // Catch: java.lang.Throwable -> L43
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L43
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L43
            k5.c$b r2 = (k5.c.b) r2     // Catch: java.lang.Throwable -> L43
            android.os.Bundle r2 = r2.a()     // Catch: java.lang.Throwable -> L43
            p218k5.f.b(r0, r3, r2)     // Catch: java.lang.Throwable -> L43
            goto L23
        L43:
            r4 = move-exception
            goto L54
        L45:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L43
            monitor-exit(r1)
            boolean r4 = r0.isEmpty()
            if (r4 != 0) goto L53
            java.lang.String r4 = "androidx.lifecycle.BundlableSavedStateRegistry.key"
            p218k5.f.b(r5, r4, r0)
        L53:
            return
        L54:
            monitor-exit(r1)
            throw r4
    }
}
