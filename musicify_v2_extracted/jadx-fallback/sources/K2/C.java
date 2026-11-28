package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C extends kotlin.jvm.internal.n implements p308oi.a<K2.l0<java.lang.Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K2.C1585m<java.lang.Object> f9899a;

    public C(K2.C1585m<java.lang.Object> r1) {
            r0 = this;
            r0.f9899a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final K2.l0<java.lang.Object> invoke() {
            r6 = this;
            K2.m<java.lang.Object> r6 = r6.f9899a
            K2.P r6 = r6.f10047a
            java.lang.String r0 = "There are multiple DataStores active for the same file: "
            oi.a<java.io.File> r1 = r6.f9944c
            java.lang.Object r1 = r1.invoke()
            java.io.File r1 = (java.io.File) r1
            java.io.File r1 = r1.getCanonicalFile()
            java.lang.Object r2 = K2.P.f9941e
            monitor-enter(r2)
            java.lang.String r3 = r1.getAbsolutePath()     // Catch: java.lang.Throwable -> L40
            java.util.LinkedHashSet r4 = K2.P.f9940d     // Catch: java.lang.Throwable -> L40
            boolean r5 = r4.contains(r3)     // Catch: java.lang.Throwable -> L40
            if (r5 != 0) goto L42
            java.lang.String r0 = "path"
            kotlin.jvm.internal.l.f(r3, r0)     // Catch: java.lang.Throwable -> L40
            r4.add(r3)     // Catch: java.lang.Throwable -> L40
            monitor-exit(r2)
            K2.T r0 = new K2.T
            K2.d0<T> r2 = r6.f9942a
            oi.l<java.io.File, K2.Y> r6 = r6.f9943b
            java.lang.Object r6 = r6.invoke(r1)
            K2.Y r6 = (K2.Y) r6
            K2.O r3 = new K2.O
            r4 = 0
            r3.<init>(r1, r4)
            r0.<init>(r1, r2, r6, r3)
            return r0
        L40:
            r6 = move-exception
            goto L5d
        L42:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L40
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L40
            r6.append(r3)     // Catch: java.lang.Throwable -> L40
            java.lang.String r0 = ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled)."
            r6.append(r0)     // Catch: java.lang.Throwable -> L40
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L40
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L40
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L40
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L40
            throw r0     // Catch: java.lang.Throwable -> L40
        L5d:
            monitor-exit(r2)
            throw r6
    }
}
