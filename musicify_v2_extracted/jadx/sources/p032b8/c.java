package p032b8;

import J4.C1483x;
import android.os.Looper;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.playback.controller.MediaPlayerControllerFactory;
import com.apple.android.music.playback.controller.SimpleMediaPlayerController;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.MediaPlayerContextFactory;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f35388f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f35389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SimpleMediaPlayerController f35390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p032b8.a f35391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f35392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f35393e;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(float f10);
    }

    public c(ActivityC2871t activityC2871t, a aVar) {
        this.f35389a = aVar;
        MediaPlayerContext mediaPlayerContextCreatePlayerContext = MediaPlayerContextFactory.createPlayerContext();
        mediaPlayerContextCreatePlayerContext.setShouldSuppressDrc(true);
        SimpleMediaPlayerController simpleMediaPlayerControllerCreateSimpleController = MediaPlayerControllerFactory.createSimpleController(mediaPlayerContextCreatePlayerContext);
        l.f(simpleMediaPlayerControllerCreateSimpleController, "let(...)");
        this.f35390b = simpleMediaPlayerControllerCreateSimpleController;
        simpleMediaPlayerControllerCreateSimpleController.enableVideoTrack(false);
        simpleMediaPlayerControllerCreateSimpleController.enableAudioTrack(true);
        p032b8.a aVar2 = new p032b8.a(this);
        this.f35391c = aVar2;
        this.f35392d = new b(this, Looper.getMainLooper());
        simpleMediaPlayerControllerCreateSimpleController.addListener(aVar2);
    }

    public final void a(String str) {
        SimpleMediaPlayerController simpleMediaPlayerController = this.f35390b;
        if (simpleMediaPlayerController.isPlaying()) {
            simpleMediaPlayerController.stop();
        }
        simpleMediaPlayerController.prepare(str, false);
    }

    public final void b() {
        SimpleMediaPlayerController simpleMediaPlayerController = this.f35390b;
        simpleMediaPlayerController.removeListener(this.f35391c);
        this.f35392d.removeMessages(0);
        simpleMediaPlayerController.release();
        c();
    }

    public final void c() {
        C1483x c1483x;
        if (!this.f35393e || (c1483x = p182ia.a.f59746f) == null) {
            return;
        }
        c1483x.play();
        this.f35393e = false;
    }
}
