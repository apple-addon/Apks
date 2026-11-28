package p368Rb;

import android.view.Surface;
import bi.C10076o;
import com.apple.android.music.figarometrics.events.ComponentRenderEvent;
import com.apple.android.music.playback.controller.SimpleMediaPlayerController;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p505Y7.C7946e;
import p505Y7.InterfaceC7942a;
import p505Y7.InterfaceC7947f;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Rb.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5071q implements InterfaceC7947f {

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ int f17238x = 0;

    /* JADX INFO: renamed from: a */
    public final SimpleMediaPlayerController f17239a;

    /* JADX INFO: renamed from: b */
    public final String f17240b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7942a f17241c;

    /* JADX INFO: renamed from: d */
    public final ComponentRenderEvent f17242d;

    /* JADX INFO: renamed from: e */
    public final String f17243e;

    /* JADX INFO: renamed from: f */
    public InterfaceC21222a<Unit> f17244f;

    /* JADX INFO: renamed from: g */
    public boolean f17245g;

    /* JADX INFO: renamed from: h */
    public boolean f17246h;

    /* JADX INFO: renamed from: j */
    public final AtomicBoolean f17247j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f17248k;

    /* JADX INFO: renamed from: l */
    public final C5070p f17249l;

    public C5071q() {
        throw null;
    }

    public C5071q(SimpleMediaPlayerController mediaPlayer, String str, InterfaceC7942a registry, ComponentRenderEvent componentRenderEvent, String str2, InterfaceC21222a interfaceC21222a) {
        C19981l.m26525g(mediaPlayer, "mediaPlayer");
        C19981l.m26525g(registry, "registry");
        this.f17239a = mediaPlayer;
        this.f17240b = str;
        this.f17241c = registry;
        this.f17242d = componentRenderEvent;
        this.f17243e = str2;
        this.f17244f = interfaceC21222a;
        this.f17247j = new AtomicBoolean(false);
        this.f17248k = new ArrayList();
        registry.mo10402b(this);
        mediaPlayer.enableAudioTrack(false);
        mediaPlayer.enableVideoTrack(true);
        mediaPlayer.setRepeatMode(2);
        C5070p c5070p = new C5070p(this);
        this.f17249l = c5070p;
        mediaPlayer.addListener(c5070p);
    }

    @Override // p505Y7.InterfaceC7947f
    /* JADX INFO: renamed from: a */
    public final void mo7362a() {
        SimpleMediaPlayerController simpleMediaPlayerController = this.f17239a;
        if (simpleMediaPlayerController.isPlaying()) {
            simpleMediaPlayerController.pause();
        }
        this.f17246h = false;
    }

    @Override // p505Y7.InterfaceC7947f
    /* JADX INFO: renamed from: b */
    public final void mo7363b() {
        if (this.f17245g) {
            this.f17239a.play();
        } else {
            this.f17246h = true;
        }
        ComponentRenderEvent componentRenderEvent = this.f17242d;
        if (componentRenderEvent != null) {
            componentRenderEvent.setComponentMotionActivationTime(System.currentTimeMillis());
        }
    }

    @Override // p505Y7.InterfaceC7947f
    /* JADX INFO: renamed from: c */
    public final boolean mo7364c() {
        return this.f17239a.isPlaying() || this.f17246h;
    }

    /* JADX INFO: renamed from: d */
    public final void m7365d(Surface surface, int i10, int i11) {
        C19981l.m26525g(surface, "surface");
        SimpleMediaPlayerController simpleMediaPlayerController = this.f17239a;
        if (i10 > 0 && i11 > 0) {
            simpleMediaPlayerController.setMaxVideoSize(i10, i11);
        }
        try {
            String str = this.f17240b;
            if (str != null) {
                simpleMediaPlayerController.setVideoOutputSurface(surface);
                simpleMediaPlayerController.prepare(str, false);
                ComponentRenderEvent componentRenderEvent = this.f17242d;
                if (componentRenderEvent != null) {
                    componentRenderEvent.setComponentRequestTime(System.currentTimeMillis());
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7366e(Surface surface) {
        C19981l.m26525g(surface, "surface");
        boolean z10 = this.f17245g;
        SimpleMediaPlayerController simpleMediaPlayerController = this.f17239a;
        if (z10) {
            simpleMediaPlayerController.stop();
        } else {
            ComponentRenderEvent componentRenderEvent = this.f17242d;
            if (componentRenderEvent != null) {
                componentRenderEvent.setComponentInterruptTime(System.currentTimeMillis());
            }
        }
        simpleMediaPlayerController.reset();
        this.f17245g = false;
        this.f17248k.add(surface);
    }

    /* JADX INFO: renamed from: f */
    public final void m7367f() {
        if (this.f17247j.compareAndSet(false, true)) {
            this.f17244f = null;
            ArrayList arrayList = this.f17248k;
            for (int iM14389s = C10076o.m14389s(arrayList); -1 < iM14389s; iM14389s--) {
                ((Surface) arrayList.remove(iM14389s)).release();
            }
            SimpleMediaPlayerController simpleMediaPlayerController = this.f17239a;
            simpleMediaPlayerController.removeListener(this.f17249l);
            C7946e.f27167a.getClass();
            if (C7946e.f27169c ? C7946e.f27168b.mo30513b(simpleMediaPlayerController) : false) {
                if (this.f17245g) {
                    simpleMediaPlayerController.stop();
                } else {
                    ComponentRenderEvent componentRenderEvent = this.f17242d;
                    if (componentRenderEvent != null) {
                        componentRenderEvent.setComponentInterruptTime(System.currentTimeMillis());
                    }
                }
                simpleMediaPlayerController.reset();
                this.f17245g = false;
            } else {
                simpleMediaPlayerController.release();
            }
            this.f17241c.mo10401a(this);
        }
    }
}
