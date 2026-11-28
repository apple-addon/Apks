package androidx.media3.exoplayer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.exoplayer.i.b f32055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.media3.exoplayer.i.a f32056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Object f32058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.os.Looper f32059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32060f;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void handleMessage(int r1, java.lang.Object r2) throws I3.C1290k;
    }

    public i(androidx.media3.exoplayer.i.a r1, androidx.media3.exoplayer.i.b r2, p509z3.M r3, int r4, C3.Q r5, android.os.Looper r6) {
            r0 = this;
            r0.<init>()
            r0.f32056b = r1
            r0.f32055a = r2
            r0.f32059e = r6
            return
    }

    public final synchronized void a(boolean r1) {
            r0 = this;
            monitor-enter(r0)
            r0.notifyAll()     // Catch: java.lang.Throwable -> L6
            monitor-exit(r0)
            return
        L6:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6
            throw r1
    }

    public final void b() {
            r2 = this;
            boolean r0 = r2.f32060f
            r1 = 1
            r0 = r0 ^ r1
            F3.m.y(r0)
            r2.f32060f = r1
            androidx.media3.exoplayer.i$a r0 = r2.f32056b
            androidx.media3.exoplayer.d r0 = (androidx.media3.exoplayer.d) r0
            boolean r1 = r0.f31806m0
            if (r1 != 0) goto L2a
            android.os.Looper r1 = r0.f31803k
            java.lang.Thread r1 = r1.getThread()
            boolean r1 = r1.isAlive()
            if (r1 != 0) goto L1e
            goto L2a
        L1e:
            C3.t r0 = r0.f31798h
            r1 = 14
            C3.S$a r2 = r0.obtainMessage(r1, r2)
            r2.b()
            return
        L2a:
            java.lang.String r0 = "Ignoring messages sent after release."
            C3.C1005x.g(r0)
            r0 = 0
            r2.a(r0)
            return
    }
}
