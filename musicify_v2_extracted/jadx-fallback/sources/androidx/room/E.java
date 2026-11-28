package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E implements java.util.concurrent.Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.Executor f33618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayDeque<java.lang.Runnable> f33619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Runnable f33620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f33621d;

    public E(java.util.concurrent.Executor r2) {
            r1 = this;
            java.lang.String r0 = "executor"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f33618a = r2
            java.util.ArrayDeque r2 = new java.util.ArrayDeque
            r2.<init>()
            r1.f33619b = r2
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            r1.f33621d = r2
            return
    }

    public final void a() {
            r3 = this;
            java.lang.Object r0 = r3.f33621d
            monitor-enter(r0)
            java.util.ArrayDeque<java.lang.Runnable> r1 = r3.f33619b     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = r1.poll()     // Catch: java.lang.Throwable -> L16
            r2 = r1
            java.lang.Runnable r2 = (java.lang.Runnable) r2     // Catch: java.lang.Throwable -> L16
            r3.f33620c = r2     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L18
            java.util.concurrent.Executor r3 = r3.f33618a     // Catch: java.lang.Throwable -> L16
            r3.execute(r2)     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r3 = move-exception
            goto L1c
        L18:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return
        L1c:
            monitor-exit(r0)
            throw r3
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r5) {
            r4 = this;
            java.lang.String r0 = "command"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r0 = r4.f33621d
            monitor-enter(r0)
            java.util.ArrayDeque<java.lang.Runnable> r1 = r4.f33619b     // Catch: java.lang.Throwable -> L1b
            C3.X r2 = new C3.X     // Catch: java.lang.Throwable -> L1b
            r3 = 3
            r2.<init>(r5, r3, r4)     // Catch: java.lang.Throwable -> L1b
            r1.offer(r2)     // Catch: java.lang.Throwable -> L1b
            java.lang.Runnable r5 = r4.f33620c     // Catch: java.lang.Throwable -> L1b
            if (r5 != 0) goto L1d
            r4.a()     // Catch: java.lang.Throwable -> L1b
            goto L1d
        L1b:
            r4 = move-exception
            goto L21
        L1d:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r0)
            return
        L21:
            monitor-exit(r0)
            throw r4
    }
}
