package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O2.j f31536a = null;

    static {
            O2.j r0 = new O2.j
            r0.<init>()
            androidx.lifecycle.c0.f31536a = r0
            return
    }

    public static final p413u3.a a(androidx.lifecycle.b0 r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            O2.j r0 = androidx.lifecycle.c0.f31536a
            monitor-enter(r0)
            java.lang.String r1 = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"
            java.lang.AutoCloseable r1 = r4.getCloseable(r1)     // Catch: java.lang.Throwable -> L30
            u3.a r1 = (p413u3.a) r1     // Catch: java.lang.Throwable -> L30
            if (r1 != 0) goto L32
            ei.f r1 = p108ei.f.f57341a     // Catch: java.lang.Throwable -> L30
            Xj.c r2 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L1c java.lang.Throwable -> L30
            Oj.e r2 = Uj.q.f22955a     // Catch: java.lang.Throwable -> L1c java.lang.Throwable -> L30
            Oj.e r1 = r2.z0()     // Catch: java.lang.Throwable -> L1c java.lang.Throwable -> L30
        L1c:
            u3.a r2 = new u3.a     // Catch: java.lang.Throwable -> L30
            Nj.L0 r3 = Gj.p.c()     // Catch: java.lang.Throwable -> L30
            ei.e r1 = r1.plus(r3)     // Catch: java.lang.Throwable -> L30
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L30
            java.lang.String r1 = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"
            r4.addCloseable(r1, r2)     // Catch: java.lang.Throwable -> L30
            r1 = r2
            goto L32
        L30:
            r4 = move-exception
            goto L34
        L32:
            monitor-exit(r0)
            return r1
        L34:
            monitor-exit(r0)
            throw r4
    }
}
