package p032b8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f35388f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b8.c.a f35389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.playback.controller.SimpleMediaPlayerController f35390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p032b8.a f35391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p032b8.b f35392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f35393e;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(float r1);
    }

    public c(androidx.fragment.app.ActivityC2871t r3, b8.c.a r4) {
            r2 = this;
            r2.<init>()
            r2.f35389a = r4
            com.apple.android.music.playback.player.MediaPlayerContext r3 = com.apple.android.music.playback.player.MediaPlayerContextFactory.createPlayerContext()
            r4 = 1
            r3.setShouldSuppressDrc(r4)
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r3 = com.apple.android.music.playback.controller.MediaPlayerControllerFactory.createSimpleController(r3)
            java.lang.String r0 = "let(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            r2.f35390b = r3
            r0 = 0
            r3.enableVideoTrack(r0)
            r3.enableAudioTrack(r4)
            b8.a r4 = new b8.a
            r4.<init>(r2)
            r2.f35391c = r4
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            b8.b r1 = new b8.b
            r1.<init>(r2, r0)
            r2.f35392d = r1
            r3.addListener(r4)
            return
    }

    public final void a(java.lang.String r2) {
            r1 = this;
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r1 = r1.f35390b
            boolean r0 = r1.isPlaying()
            if (r0 == 0) goto Lb
            r1.stop()
        Lb:
            r0 = 0
            r1.prepare(r2, r0)
            return
    }

    public final void b() {
            r3 = this;
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = r3.f35390b
            b8.a r1 = r3.f35391c
            r0.removeListener(r1)
            b8.b r1 = r3.f35392d
            r2 = 0
            r1.removeMessages(r2)
            r0.release()
            r3.c()
            return
    }

    public final void c() {
            r1 = this;
            boolean r0 = r1.f35393e
            if (r0 == 0) goto Le
            J4.x r0 = p182ia.a.f59746f
            if (r0 == 0) goto Le
            r0.play()
            r0 = 0
            r1.f35393e = r0
        Le:
            return
    }
}
