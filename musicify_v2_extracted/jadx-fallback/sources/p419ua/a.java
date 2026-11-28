package p419ua;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicInteger f76503d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.playback.renderer.SVAudioRendererV2 f76504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f76505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.playback.renderer.SVAudioRendererObserver f76506c;

    static {
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            java.util.Random r1 = new java.util.Random
            r1.<init>()
            r2 = 800(0x320, float:1.121E-42)
            int r1 = r1.nextInt(r2)
            int r1 = r1 + 100
            r0.<init>(r1)
            p419ua.a.f76503d = r0
            return
    }

    public a(com.apple.android.music.playback.renderer.SVAudioRendererObserver r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f76505b = r0
            java.util.concurrent.atomic.AtomicInteger r0 = p419ua.a.f76503d
            r1 = 1
            int r0 = r0.addAndGet(r1)
            r2.f76505b = r0
            r0 = 0
            r2.f76504a = r0
            r2.f76506c = r3
            return
    }

    public final int a() {
            r0 = this;
            com.apple.android.music.playback.renderer.SVAudioRendererV2 r0 = r0.f76504a
            if (r0 != 0) goto L6
            r0 = -1
            return r0
        L6:
            int r0 = r0.getAudioSessionId()
            return r0
    }
}
