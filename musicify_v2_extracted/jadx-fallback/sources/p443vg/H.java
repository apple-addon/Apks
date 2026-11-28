package p443vg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H extends p443vg.AbstractRunnableC6349d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.ExecutorService f77767a;

    public H(java.util.concurrent.ExecutorService r2) {
            r1 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r1.<init>()
            r1.f77767a = r2
            return
    }

    @Override // p443vg.AbstractRunnableC6349d
    public final void a() {
            r5 = this;
            java.lang.String r0 = "FirebaseCrashlytics"
            java.util.concurrent.ExecutorService r5 = r5.f77767a
            r1 = 3
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.InterruptedException -> L1c
            r5.shutdown()     // Catch: java.lang.InterruptedException -> L1c
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.InterruptedException -> L1c
            r3 = 2
            boolean r2 = r5.awaitTermination(r3, r2)     // Catch: java.lang.InterruptedException -> L1c
            if (r2 != 0) goto L24
            android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.InterruptedException -> L1c
            r5.shutdownNow()     // Catch: java.lang.InterruptedException -> L1c
            return
        L1c:
            java.util.Locale r2 = java.util.Locale.US
            android.util.Log.isLoggable(r0, r1)
            r5.shutdownNow()
        L24:
            return
    }
}
