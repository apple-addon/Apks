package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.Handler f10958b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.os.Handler.Callback {
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(android.os.Message r2) {
                r1 = this;
                int r1 = r2.what
                r0 = 1
                if (r1 != r0) goto Ld
                java.lang.Object r1 = r2.obj
                Kc.v r1 = (Kc.v) r1
                r1.b()
                return r0
            Ld:
                r1 = 0
                return r1
        }
    }

    public y() {
            r3 = this;
            r3.<init>()
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            Kc.y$a r2 = new Kc.y$a
            r2.<init>()
            r0.<init>(r1, r2)
            r3.f10958b = r0
            return
    }

    public final synchronized void a(Kc.v<?> r3, boolean r4) {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f10957a     // Catch: java.lang.Throwable -> L12
            r1 = 1
            if (r0 != 0) goto L14
            if (r4 == 0) goto L9
            goto L14
        L9:
            r2.f10957a = r1     // Catch: java.lang.Throwable -> L12
            r3.b()     // Catch: java.lang.Throwable -> L12
            r3 = 0
            r2.f10957a = r3     // Catch: java.lang.Throwable -> L12
            goto L1d
        L12:
            r3 = move-exception
            goto L1f
        L14:
            android.os.Handler r4 = r2.f10958b     // Catch: java.lang.Throwable -> L12
            android.os.Message r3 = r4.obtainMessage(r1, r3)     // Catch: java.lang.Throwable -> L12
            r3.sendToTarget()     // Catch: java.lang.Throwable -> L12
        L1d:
            monitor-exit(r2)
            return
        L1f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
    }
}
