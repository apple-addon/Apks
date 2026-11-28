package p186ie;

/* JADX INFO: renamed from: ie.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5064b extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static java.lang.ref.SoftReference f59788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static java.lang.ref.SoftReference f59789b;

    public AbstractC5064b() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract int a(android.content.Context r1, p186ie.C5063a r2);

    public void b(android.os.Bundle r1) {
            r0 = this;
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r8, android.content.Intent r9) {
            r7 = this;
            if (r9 != 0) goto L3
            return
        L3:
            boolean r4 = r7.isOrderedBroadcast()
            android.content.BroadcastReceiver$PendingResult r5 = r7.goAsync()
            java.lang.Class<ie.b> r1 = p186ie.AbstractC5064b.class
            monitor-enter(r1)
            java.lang.ref.SoftReference r0 = p186ie.AbstractC5064b.f59788a     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L1c
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L19
            java.util.concurrent.ExecutorService r0 = (java.util.concurrent.ExecutorService) r0     // Catch: java.lang.Throwable -> L19
            goto L1d
        L19:
            r0 = move-exception
            r7 = r0
            goto L43
        L1c:
            r0 = 0
        L1d:
            if (r0 != 0) goto L35
            te.b r0 = new te.b     // Catch: java.lang.Throwable -> L19
            java.lang.String r2 = "firebase-iid-executor"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L19
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newCachedThreadPool(r0)     // Catch: java.lang.Throwable -> L19
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.unconfigurableExecutorService(r0)     // Catch: java.lang.Throwable -> L19
            java.lang.ref.SoftReference r2 = new java.lang.ref.SoftReference     // Catch: java.lang.Throwable -> L19
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L19
            p186ie.AbstractC5064b.f59788a = r2     // Catch: java.lang.Throwable -> L19
        L35:
            r6 = r0
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L19
            ie.o r0 = new ie.o
            r1 = r7
            r3 = r8
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r6.execute(r0)
            return
        L43:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L19
            throw r7
    }
}
