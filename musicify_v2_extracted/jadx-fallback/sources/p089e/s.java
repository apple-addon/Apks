package p089e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f57036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f57037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f57038c;

    public s(e.i.d r1, p089e.l r2) {
            r0 = this;
            java.lang.String r2 = "executor"
            kotlin.jvm.internal.l.g(r1, r2)
            r0.<init>()
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f57036a = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f57038c = r1
            return
    }

    public final void a() {
            r3 = this;
            java.lang.Object r0 = r3.f57036a
            monitor-enter(r0)
            r1 = 1
            r3.f57037b = r1     // Catch: java.lang.Throwable -> L1c
            java.util.ArrayList r1 = r3.f57038c     // Catch: java.lang.Throwable -> L1c
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1c
        Lc:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L1c
            if (r2 == 0) goto L1e
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L1c
            oi.a r2 = (p308oi.a) r2     // Catch: java.lang.Throwable -> L1c
            r2.invoke()     // Catch: java.lang.Throwable -> L1c
            goto Lc
        L1c:
            r3 = move-exception
            goto L27
        L1e:
            java.util.ArrayList r3 = r3.f57038c     // Catch: java.lang.Throwable -> L1c
            r3.clear()     // Catch: java.lang.Throwable -> L1c
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r0)
            return
        L27:
            monitor-exit(r0)
            throw r3
    }
}
