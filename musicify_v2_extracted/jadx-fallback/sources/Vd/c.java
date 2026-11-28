package Vd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@com.google.android.gms.common.util.VisibleForTesting
public final class c extends java.lang.Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.ref.WeakReference<Vd.a> f24168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.CountDownLatch f24170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f24171d;

    public c(Vd.a r2, long r3) {
            r1 = this;
            r1.<init>()
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.f24168a = r0
            r1.f24169b = r3
            java.util.concurrent.CountDownLatch r2 = new java.util.concurrent.CountDownLatch
            r3 = 1
            r2.<init>(r3)
            r1.f24170c = r2
            r2 = 0
            r1.f24171d = r2
            r1.start()
            return
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
            r6 = this;
            java.lang.ref.WeakReference<Vd.a> r0 = r6.f24168a
            r1 = 1
            java.util.concurrent.CountDownLatch r2 = r6.f24170c     // Catch: java.lang.InterruptedException -> L1d
            long r3 = r6.f24169b     // Catch: java.lang.InterruptedException -> L1d
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.InterruptedException -> L1d
            boolean r2 = r2.await(r3, r5)     // Catch: java.lang.InterruptedException -> L1d
            if (r2 != 0) goto L2a
            java.lang.Object r2 = r0.get()     // Catch: java.lang.InterruptedException -> L1d
            Vd.a r2 = (Vd.a) r2     // Catch: java.lang.InterruptedException -> L1d
            if (r2 == 0) goto L2a
            r2.b()     // Catch: java.lang.InterruptedException -> L1d
            r6.f24171d = r1     // Catch: java.lang.InterruptedException -> L1d
            return
        L1d:
            java.lang.Object r0 = r0.get()
            Vd.a r0 = (Vd.a) r0
            if (r0 == 0) goto L2a
            r0.b()
            r6.f24171d = r1
        L2a:
            return
    }
}
