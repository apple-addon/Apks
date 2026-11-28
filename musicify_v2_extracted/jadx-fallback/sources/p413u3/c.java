package p413u3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O2.j f76409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashMap f76410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.LinkedHashSet f76411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f76412d;

    public c() {
            r1 = this;
            r1.<init>()
            O2.j r0 = new O2.j
            r0.<init>()
            r1.f76409a = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f76410b = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.f76411c = r0
            return
    }

    public c(Nj.G r2) {
            r1 = this;
            r1.<init>()
            O2.j r0 = new O2.j
            r0.<init>()
            r1.f76409a = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f76410b = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.f76411c = r0
            u3.a r0 = new u3.a
            ei.e r2 = r2.getCoroutineContext()
            r0.<init>(r2)
            java.lang.String r2 = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"
            r1.b(r2, r0)
            return
    }

    public c(Nj.G r3, java.lang.AutoCloseable... r4) {
            r2 = this;
            java.lang.String r0 = "closeables"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.<init>()
            O2.j r0 = new O2.j
            r0.<init>()
            r2.f76409a = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r2.f76410b = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r2.f76411c = r0
            u3.a r1 = new u3.a
            ei.e r3 = r3.getCoroutineContext()
            r1.<init>(r3)
            java.lang.String r3 = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"
            r2.b(r3, r1)
            p042bi.s.E(r0, r4)
            return
    }

    public c(java.lang.AutoCloseable... r2) {
            r1 = this;
            java.lang.String r0 = "closeables"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            O2.j r0 = new O2.j
            r0.<init>()
            r1.f76409a = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f76410b = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.f76411c = r0
            p042bi.s.E(r0, r2)
            return
    }

    public static void c(java.lang.AutoCloseable r1) {
            if (r1 == 0) goto Ld
            r1.close()     // Catch: java.lang.Exception -> L6
            return
        L6:
            r1 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r1)
            throw r0
        Ld:
            return
    }

    public final void a(java.lang.AutoCloseable r2) {
            r1 = this;
            java.lang.String r0 = "closeable"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.f76412d
            if (r0 == 0) goto Ld
            c(r2)
            return
        Ld:
            O2.j r0 = r1.f76409a
            monitor-enter(r0)
            java.util.LinkedHashSet r1 = r1.f76411c     // Catch: java.lang.Throwable -> L19
            r1.add(r2)     // Catch: java.lang.Throwable -> L19
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)
            return
        L19:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final void b(java.lang.String r2, java.lang.AutoCloseable r3) {
            r1 = this;
            boolean r0 = r1.f76412d
            if (r0 == 0) goto L8
            c(r3)
            return
        L8:
            O2.j r0 = r1.f76409a
            monitor-enter(r0)
            java.util.LinkedHashMap r1 = r1.f76410b     // Catch: java.lang.Throwable -> L18
            java.lang.Object r1 = r1.put(r2, r3)     // Catch: java.lang.Throwable -> L18
            java.lang.AutoCloseable r1 = (java.lang.AutoCloseable) r1     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)
            c(r1)
            return
        L18:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }
}
