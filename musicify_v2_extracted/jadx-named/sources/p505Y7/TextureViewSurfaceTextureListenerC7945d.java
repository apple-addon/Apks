package p505Y7;

import ai.InterfaceC8527d;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import bi.C10076o;
import com.apple.android.music.figarometrics.events.ComponentRenderEvent;
import com.apple.android.music.playback.controller.SimpleMediaPlayerController;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p368Rb.C5061g;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Y7.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC8527d
public final class TextureViewSurfaceTextureListenerC7945d implements TextureView.SurfaceTextureListener, InterfaceC7947f {

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ int f27155x = 0;

    /* JADX INFO: renamed from: a */
    public final String f27156a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7942a f27157b;

    /* JADX INFO: renamed from: c */
    public final ComponentRenderEvent f27158c;

    /* JADX INFO: renamed from: d */
    public final String f27159d;

    /* JADX INFO: renamed from: e */
    public InterfaceC21222a<Unit> f27160e;

    /* JADX INFO: renamed from: f */
    public C5061g f27161f;

    /* JADX INFO: renamed from: g */
    public boolean f27162g;

    /* JADX INFO: renamed from: h */
    public boolean f27163h;

    /* JADX INFO: renamed from: j */
    public final SimpleMediaPlayerController f27164j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f27165k;

    /* JADX INFO: renamed from: l */
    public final C7944c f27166l;

    public /* synthetic */ TextureViewSurfaceTextureListenerC7945d(String str, InterfaceC7942a interfaceC7942a, ComponentRenderEvent componentRenderEvent, String str2, int i10) {
        this(str, interfaceC7942a, (i10 & 4) != 0 ? null : componentRenderEvent, str2, null, null);
    }

    @Override // p505Y7.InterfaceC7947f
    /* JADX INFO: renamed from: a */
    public final void mo7362a() {
        SimpleMediaPlayerController simpleMediaPlayerController = this.f27164j;
        if (simpleMediaPlayerController.isPlaying()) {
            simpleMediaPlayerController.pause();
        }
        this.f27163h = false;
    }

    @Override // p505Y7.InterfaceC7947f
    /* JADX INFO: renamed from: b */
    public final void mo7363b() {
        if (this.f27162g) {
            this.f27164j.play();
        } else {
            this.f27163h = true;
        }
        ComponentRenderEvent componentRenderEvent = this.f27158c;
        if (componentRenderEvent != null) {
            componentRenderEvent.setComponentMotionActivationTime(System.currentTimeMillis());
        }
    }

    @Override // p505Y7.InterfaceC7947f
    /* JADX INFO: renamed from: c */
    public final boolean mo7364c() {
        return this.f27164j.isPlaying() || this.f27163h;
    }

    /* JADX INFO: renamed from: d */
    public final void m10405d(SurfaceTexture surfaceTexture) {
        SimpleMediaPlayerController simpleMediaPlayerController = this.f27164j;
        try {
            String str = this.f27156a;
            if (str != null) {
                simpleMediaPlayerController.setVideoOutputSurface(new Surface(surfaceTexture));
                simpleMediaPlayerController.prepare(str, false);
                ComponentRenderEvent componentRenderEvent = this.f27158c;
                if (componentRenderEvent != null) {
                    componentRenderEvent.setComponentRequestTime(System.currentTimeMillis());
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m10406e() {
        this.f27160e = null;
        this.f27161f = null;
        ArrayList arrayList = this.f27165k;
        for (int iM14389s = C10076o.m14389s(arrayList); -1 < iM14389s; iM14389s--) {
            ((SurfaceTexture) arrayList.remove(iM14389s)).release();
        }
        SimpleMediaPlayerController simpleMediaPlayerController = this.f27164j;
        simpleMediaPlayerController.removeListener(this.f27166l);
        C7946e.f27167a.getClass();
        if (C7946e.f27169c ? C7946e.f27168b.mo30513b(simpleMediaPlayerController) : false) {
            if (this.f27162g) {
                simpleMediaPlayerController.stop();
            } else {
                ComponentRenderEvent componentRenderEvent = this.f27158c;
                if (componentRenderEvent != null) {
                    componentRenderEvent.setComponentInterruptTime(System.currentTimeMillis());
                }
            }
            simpleMediaPlayerController.reset();
            this.f27162g = false;
        } else {
            simpleMediaPlayerController.release();
        }
        this.f27157b.mo10401a(this);
    }

    /* JADX INFO: renamed from: f */
    public final void m10407f(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        this.f27164j.setMaxVideoSize(i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i10, int i11) {
        C19981l.m26525g(surface, "surface");
        m10405d(surface);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        C19981l.m26525g(surface, "surface");
        boolean z10 = this.f27162g;
        SimpleMediaPlayerController simpleMediaPlayerController = this.f27164j;
        if (z10) {
            simpleMediaPlayerController.stop();
        } else {
            ComponentRenderEvent componentRenderEvent = this.f27158c;
            if (componentRenderEvent != null) {
                componentRenderEvent.setComponentInterruptTime(System.currentTimeMillis());
            }
        }
        simpleMediaPlayerController.reset();
        this.f27162g = false;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i10, int i11) {
        C19981l.m26525g(surface, "surface");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
        C19981l.m26525g(surface, "surface");
    }

    public TextureViewSurfaceTextureListenerC7945d(String str, InterfaceC7942a registry, ComponentRenderEvent componentRenderEvent, String str2, InterfaceC21222a interfaceC21222a, C5061g c5061g) {
        C19981l.m26525g(registry, "registry");
        this.f27156a = str;
        this.f27157b = registry;
        this.f27158c = componentRenderEvent;
        this.f27159d = str2;
        this.f27160e = interfaceC21222a;
        this.f27161f = c5061g;
        C7946e.f27167a.getClass();
        SimpleMediaPlayerController simpleMediaPlayerControllerMo30512a = C7946e.f27168b.mo30512a();
        simpleMediaPlayerControllerMo30512a = simpleMediaPlayerControllerMo30512a == null ? new SimpleMediaPlayerController() : simpleMediaPlayerControllerMo30512a;
        this.f27164j = simpleMediaPlayerControllerMo30512a;
        this.f27165k = new ArrayList();
        registry.mo10402b(this);
        simpleMediaPlayerControllerMo30512a.enableAudioTrack(false);
        simpleMediaPlayerControllerMo30512a.enableVideoTrack(true);
        simpleMediaPlayerControllerMo30512a.setRepeatMode(2);
        C7944c c7944c = new C7944c(this);
        this.f27166l = c7944c;
        simpleMediaPlayerControllerMo30512a.addListener(c7944c);
    }
}
