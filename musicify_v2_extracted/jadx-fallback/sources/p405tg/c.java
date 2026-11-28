package p405tg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements p405tg.b, p405tg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B5.c f76279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f76280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.concurrent.CountDownLatch f76281c;

    public c(B5.c r2) {
            r1 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f76280b = r0
            r1.f76279a = r2
            return
    }

    @Override // p405tg.a
    public final void a(android.os.Bundle r6) {
            r5 = this;
            java.lang.Object r0 = r5.f76280b
            monitor-enter(r0)
            java.util.Objects.toString(r6)     // Catch: java.lang.Throwable -> L31
            java.lang.String r1 = "FirebaseCrashlytics"
            r2 = 2
            android.util.Log.isLoggable(r1, r2)     // Catch: java.lang.Throwable -> L31
            java.util.concurrent.CountDownLatch r1 = new java.util.concurrent.CountDownLatch     // Catch: java.lang.Throwable -> L31
            r3 = 1
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L31
            r5.f76281c = r1     // Catch: java.lang.Throwable -> L31
            B5.c r1 = r5.f76279a     // Catch: java.lang.Throwable -> L31
            r1.a(r6)     // Catch: java.lang.Throwable -> L31
            java.lang.String r6 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r6, r2)     // Catch: java.lang.Throwable -> L31
            java.util.concurrent.CountDownLatch r6 = r5.f76281c     // Catch: java.lang.Throwable -> L31 java.lang.InterruptedException -> L33
            r1 = 500(0x1f4, float:7.0E-43)
            long r3 = (long) r1     // Catch: java.lang.Throwable -> L31 java.lang.InterruptedException -> L33
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L31 java.lang.InterruptedException -> L33
            boolean r6 = r6.await(r3, r1)     // Catch: java.lang.Throwable -> L31 java.lang.InterruptedException -> L33
            if (r6 == 0) goto L33
            java.lang.String r6 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r6, r2)     // Catch: java.lang.Throwable -> L31 java.lang.InterruptedException -> L33
            goto L33
        L31:
            r5 = move-exception
            goto L38
        L33:
            r6 = 0
            r5.f76281c = r6     // Catch: java.lang.Throwable -> L31
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L31
            return
        L38:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L31
            throw r5
    }

    @Override // p405tg.b
    public final void b(java.lang.String r1, android.os.Bundle r2) {
            r0 = this;
            java.util.concurrent.CountDownLatch r0 = r0.f76281c
            if (r0 != 0) goto L5
            goto L10
        L5:
            java.lang.String r2 = "_ae"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L10
            r0.countDown()
        L10:
            return
    }
}
