package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q0 implements java.lang.Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f17562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.O0 f17563b;

    public Q0(Re.O0 r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f17563b = r1
            r0.f17562a = r2
            return
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(java.lang.Thread r2, java.lang.Throwable r3) {
            r1 = this;
            monitor-enter(r1)
            Re.O0 r2 = r1.f17563b     // Catch: java.lang.Throwable -> L10
            Re.m0 r2 = r2.j()     // Catch: java.lang.Throwable -> L10
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L10
            java.lang.String r0 = r1.f17562a     // Catch: java.lang.Throwable -> L10
            r2.a(r3, r0)     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)
            return
        L10:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r2
    }
}
