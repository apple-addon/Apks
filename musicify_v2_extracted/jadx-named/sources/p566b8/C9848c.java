package p566b8;

import android.os.Looper;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.playback.controller.MediaPlayerControllerFactory;
import com.apple.android.music.playback.controller.SimpleMediaPlayerController;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.MediaPlayerContextFactory;
import kotlin.jvm.internal.C19981l;
import p196J4.C2806x;
import p692ia.C19132a;

/* JADX INFO: renamed from: b8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C9848c {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f35935f = 0;

    /* JADX INFO: renamed from: a */
    public final a f35936a;

    /* JADX INFO: renamed from: b */
    public final SimpleMediaPlayerController f35937b;

    /* JADX INFO: renamed from: c */
    public final C9846a f35938c;

    /* JADX INFO: renamed from: d */
    public final HandlerC9847b f35939d;

    /* JADX INFO: renamed from: e */
    public boolean f35940e;

    /* JADX INFO: renamed from: b8.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo14168a(float f10);
    }

    public C9848c(ActivityC9033t activityC9033t, a aVar) {
        this.f35936a = aVar;
        MediaPlayerContext mediaPlayerContextCreatePlayerContext = MediaPlayerContextFactory.createPlayerContext();
        mediaPlayerContextCreatePlayerContext.setShouldSuppressDrc(true);
        SimpleMediaPlayerController simpleMediaPlayerControllerCreateSimpleController = MediaPlayerControllerFactory.createSimpleController(mediaPlayerContextCreatePlayerContext);
        C19981l.m26524f(simpleMediaPlayerControllerCreateSimpleController, "let(...)");
        this.f35937b = simpleMediaPlayerControllerCreateSimpleController;
        simpleMediaPlayerControllerCreateSimpleController.enableVideoTrack(false);
        simpleMediaPlayerControllerCreateSimpleController.enableAudioTrack(true);
        C9846a c9846a = new C9846a(this);
        this.f35938c = c9846a;
        this.f35939d = new HandlerC9847b(this, Looper.getMainLooper());
        simpleMediaPlayerControllerCreateSimpleController.addListener(c9846a);
    }

    /* JADX INFO: renamed from: a */
    public final void m14165a(String str) {
        SimpleMediaPlayerController simpleMediaPlayerController = this.f35937b;
        if (simpleMediaPlayerController.isPlaying()) {
            simpleMediaPlayerController.stop();
        }
        simpleMediaPlayerController.prepare(str, false);
    }

    /* JADX INFO: renamed from: b */
    public final void m14166b() {
        SimpleMediaPlayerController simpleMediaPlayerController = this.f35937b;
        simpleMediaPlayerController.removeListener(this.f35938c);
        this.f35939d.removeMessages(0);
        simpleMediaPlayerController.release();
        m14167c();
    }

    /* JADX INFO: renamed from: c */
    public final void m14167c() {
        C2806x c2806x;
        if (!this.f35940e || (c2806x = C19132a.f61314f) == null) {
            return;
        }
        c2806x.play();
        this.f35940e = false;
    }
}
