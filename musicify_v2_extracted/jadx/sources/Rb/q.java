package Rb;

import android.view.Surface;
import com.apple.android.music.figarometrics.events.ComponentRenderEvent;
import com.apple.android.music.playback.controller.SimpleMediaPlayerController;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements Y7.f {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f17021x = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SimpleMediaPlayerController f17022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y7.a f17024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ComponentRenderEvent f17025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f17026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p308oi.a<Unit> f17027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17029h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicBoolean f17030j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f17031k;
    public final p l;

    public q() {
        throw null;
    }

    public q(SimpleMediaPlayerController mediaPlayer, String str, Y7.a registry, ComponentRenderEvent componentRenderEvent, String str2, p308oi.a aVar) {
        kotlin.jvm.internal.l.g(mediaPlayer, "mediaPlayer");
        kotlin.jvm.internal.l.g(registry, "registry");
        this.f17022a = mediaPlayer;
        this.f17023b = str;
        this.f17024c = registry;
        this.f17025d = componentRenderEvent;
        this.f17026e = str2;
        this.f17027f = aVar;
        this.f17030j = new AtomicBoolean(false);
        this.f17031k = new ArrayList();
        registry.b(this);
        mediaPlayer.enableAudioTrack(false);
        mediaPlayer.enableVideoTrack(true);
        mediaPlayer.setRepeatMode(2);
        p pVar = new p(this);
        this.l = pVar;
        mediaPlayer.addListener(pVar);
    }

    @Override // Y7.f
    public final void a() {
        SimpleMediaPlayerController simpleMediaPlayerController = this.f17022a;
        if (simpleMediaPlayerController.isPlaying()) {
            simpleMediaPlayerController.pause();
        }
        this.f17029h = false;
    }

    @Override // Y7.f
    public final void b() {
        if (this.f17028g) {
            this.f17022a.play();
        } else {
            this.f17029h = true;
        }
        ComponentRenderEvent componentRenderEvent = this.f17025d;
        if (componentRenderEvent != null) {
            componentRenderEvent.setComponentMotionActivationTime(System.currentTimeMillis());
        }
    }

    @Override // Y7.f
    public final boolean c() {
        return this.f17022a.isPlaying() || this.f17029h;
    }

    public final void d(Surface surface, int i10, int i11) {
        kotlin.jvm.internal.l.g(surface, "surface");
        SimpleMediaPlayerController simpleMediaPlayerController = this.f17022a;
        if (i10 > 0 && i11 > 0) {
            simpleMediaPlayerController.setMaxVideoSize(i10, i11);
        }
        try {
            String str = this.f17023b;
            if (str != null) {
                simpleMediaPlayerController.setVideoOutputSurface(surface);
                simpleMediaPlayerController.prepare(str, false);
                ComponentRenderEvent componentRenderEvent = this.f17025d;
                if (componentRenderEvent != null) {
                    componentRenderEvent.setComponentRequestTime(System.currentTimeMillis());
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void e(Surface surface) {
        kotlin.jvm.internal.l.g(surface, "surface");
        boolean z10 = this.f17028g;
        SimpleMediaPlayerController simpleMediaPlayerController = this.f17022a;
        if (z10) {
            simpleMediaPlayerController.stop();
        } else {
            ComponentRenderEvent componentRenderEvent = this.f17025d;
            if (componentRenderEvent != null) {
                componentRenderEvent.setComponentInterruptTime(System.currentTimeMillis());
            }
        }
        simpleMediaPlayerController.reset();
        this.f17028g = false;
        this.f17031k.add(surface);
    }

    public final void f() {
        if (this.f17030j.compareAndSet(false, true)) {
            this.f17027f = null;
            ArrayList arrayList = this.f17031k;
            for (int iS = p042bi.o.s(arrayList); -1 < iS; iS--) {
                ((Surface) arrayList.remove(iS)).release();
            }
            SimpleMediaPlayerController simpleMediaPlayerController = this.f17022a;
            simpleMediaPlayerController.removeListener(this.l);
            Y7.e.f26802a.getClass();
            if (Y7.e.f26804c ? Y7.e.f26803b.b(simpleMediaPlayerController) : false) {
                if (this.f17028g) {
                    simpleMediaPlayerController.stop();
                } else {
                    ComponentRenderEvent componentRenderEvent = this.f17025d;
                    if (componentRenderEvent != null) {
                        componentRenderEvent.setComponentInterruptTime(System.currentTimeMillis());
                    }
                }
                simpleMediaPlayerController.reset();
                this.f17028g = false;
            } else {
                simpleMediaPlayerController.release();
            }
            this.f17024c.a(this);
        }
    }
}
