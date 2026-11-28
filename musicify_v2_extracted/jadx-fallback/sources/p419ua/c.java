package p419ua;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p419ua.c f76507d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.playback.renderer.SVAudioRendererObserver f76508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.ArrayList<p419ua.a> f76509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f76510c;

    static {
            ua.c r0 = new ua.c
            r0.<init>()
            r1 = 0
            r0.f76509b = r1
            r0.f76508a = r1
            r1 = 0
            r0.f76510c = r1
            p419ua.c.f76507d = r0
            return
    }

    public final synchronized p419ua.a a() {
            r2 = this;
            monitor-enter(r2)
            r2.b()     // Catch: java.lang.Throwable -> L14
            java.util.ArrayList<ua.a> r0 = r2.f76509b     // Catch: java.lang.Throwable -> L14
            r0.size()     // Catch: java.lang.Throwable -> L14
            java.util.ArrayList<ua.a> r0 = r2.f76509b     // Catch: java.lang.Throwable -> L14
            r1 = 0
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L14
            ua.a r0 = (p419ua.a) r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)
            return r0
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }

    public final synchronized void b() {
            r4 = this;
            monitor-enter(r4)
            java.util.ArrayList<ua.a> r0 = r4.f76509b     // Catch: java.lang.Throwable -> L2f
            if (r0 != 0) goto L33
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2f
            r0.<init>()     // Catch: java.lang.Throwable -> L2f
            r4.f76509b = r0     // Catch: java.lang.Throwable -> L2f
            r0 = 0
        Ld:
            r1 = 2
            if (r0 >= r1) goto L33
            java.util.ArrayList<ua.a> r1 = r4.f76509b     // Catch: java.lang.Throwable -> L2f
            ua.a r2 = new ua.a     // Catch: java.lang.Throwable -> L2f
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L2f
            com.apple.android.music.playback.renderer.SVAudioRendererObserver r3 = r4.f76508a     // Catch: java.lang.Throwable -> L21
            if (r3 != 0) goto L23
            com.apple.android.music.playback.renderer.SVAudioRendererObserver r3 = new com.apple.android.music.playback.renderer.SVAudioRendererObserver     // Catch: java.lang.Throwable -> L21
            r3.<init>()     // Catch: java.lang.Throwable -> L21
            r4.f76508a = r3     // Catch: java.lang.Throwable -> L21
            goto L23
        L21:
            r0 = move-exception
            goto L31
        L23:
            com.apple.android.music.playback.renderer.SVAudioRendererObserver r3 = r4.f76508a     // Catch: java.lang.Throwable -> L21
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2f
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L2f
            r1.add(r0, r2)     // Catch: java.lang.Throwable -> L2f
            int r0 = r0 + 1
            goto Ld
        L2f:
            r0 = move-exception
            goto L40
        L31:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L21
            throw r0     // Catch: java.lang.Throwable -> L2f
        L33:
            int r0 = r4.f76510c     // Catch: java.lang.Throwable -> L2f
            int r0 = r0 + 1
            r4.f76510c = r0     // Catch: java.lang.Throwable -> L2f
            java.util.ArrayList<ua.a> r0 = r4.f76509b     // Catch: java.lang.Throwable -> L2f
            r0.size()     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r4)
            return
        L40:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2f
            throw r0
    }
}
