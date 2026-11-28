package p355r5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.HashMap f74821e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f74822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.io.File f74823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.locks.Lock f74824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.nio.channels.FileChannel f74825d;

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            p355r5.a.f74821e = r0
            return
    }

    public a(java.lang.String r2, java.io.File r3, boolean r4) {
            r1 = this;
            r1.<init>()
            r1.f74822a = r4
            if (r3 == 0) goto L13
            java.io.File r4 = new java.io.File
            java.lang.String r0 = ".lck"
            java.lang.String r0 = r2.concat(r0)
            r4.<init>(r3, r0)
            goto L14
        L13:
            r4 = 0
        L14:
            r1.f74823b = r4
            java.util.HashMap r3 = p355r5.a.f74821e
            monitor-enter(r3)
            java.lang.Object r4 = r3.get(r2)     // Catch: java.lang.Throwable -> L28
            if (r4 != 0) goto L2a
            java.util.concurrent.locks.ReentrantLock r4 = new java.util.concurrent.locks.ReentrantLock     // Catch: java.lang.Throwable -> L28
            r4.<init>()     // Catch: java.lang.Throwable -> L28
            r3.put(r2, r4)     // Catch: java.lang.Throwable -> L28
            goto L2a
        L28:
            r1 = move-exception
            goto L30
        L2a:
            java.util.concurrent.locks.Lock r4 = (java.util.concurrent.locks.Lock) r4     // Catch: java.lang.Throwable -> L28
            monitor-exit(r3)
            r1.f74824c = r4
            return
        L30:
            monitor-exit(r3)
            throw r1
    }

    public final void a(boolean r2) {
            r1 = this;
            java.util.concurrent.locks.Lock r0 = r1.f74824c
            r0.lock()
            if (r2 == 0) goto L2e
            java.io.File r2 = r1.f74823b
            if (r2 == 0) goto L23
            java.io.File r0 = r2.getParentFile()     // Catch: java.io.IOException -> L2b
            if (r0 == 0) goto L14
            r0.mkdirs()     // Catch: java.io.IOException -> L2b
        L14:
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L2b
            r0.<init>(r2)     // Catch: java.io.IOException -> L2b
            java.nio.channels.FileChannel r2 = r0.getChannel()     // Catch: java.io.IOException -> L2b
            r2.lock()     // Catch: java.io.IOException -> L2b
            r1.f74825d = r2     // Catch: java.io.IOException -> L2b
            return
        L23:
            java.io.IOException r2 = new java.io.IOException     // Catch: java.io.IOException -> L2b
            java.lang.String r0 = "No lock directory was provided."
            r2.<init>(r0)     // Catch: java.io.IOException -> L2b
            throw r2     // Catch: java.io.IOException -> L2b
        L2b:
            r2 = 0
            r1.f74825d = r2
        L2e:
            return
    }

    public final void b() {
            r1 = this;
            java.nio.channels.FileChannel r0 = r1.f74825d     // Catch: java.io.IOException -> L7
            if (r0 == 0) goto L7
            r0.close()     // Catch: java.io.IOException -> L7
        L7:
            java.util.concurrent.locks.Lock r1 = r1.f74824c
            r1.unlock()
            return
    }
}
