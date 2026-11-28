package Y7;

import Rb.C1878g;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.apple.android.music.figarometrics.events.ComponentRenderEvent;
import com.apple.android.music.playback.controller.SimpleMediaPlayerController;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p042bi.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC2824d
public final class d implements TextureView.SurfaceTextureListener, f {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f26791x = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f26793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ComponentRenderEvent f26794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p308oi.a<Unit> f26796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C1878g f26797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26798g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26799h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SimpleMediaPlayerController f26800j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f26801k;
    public final c l;

    public /* synthetic */ d(String str, a aVar, ComponentRenderEvent componentRenderEvent, String str2, int i10) {
        this(str, aVar, (i10 & 4) != 0 ? null : componentRenderEvent, str2, null, null);
    }

    @Override // Y7.f
    public final void a() {
        SimpleMediaPlayerController simpleMediaPlayerController = this.f26800j;
        if (simpleMediaPlayerController.isPlaying()) {
            simpleMediaPlayerController.pause();
        }
        this.f26799h = false;
    }

    @Override // Y7.f
    public final void b() {
        if (this.f26798g) {
            this.f26800j.play();
        } else {
            this.f26799h = true;
        }
        ComponentRenderEvent componentRenderEvent = this.f26794c;
        if (componentRenderEvent != null) {
            componentRenderEvent.setComponentMotionActivationTime(System.currentTimeMillis());
        }
    }

    @Override // Y7.f
    public final boolean c() {
        return this.f26800j.isPlaying() || this.f26799h;
    }

    public final void d(SurfaceTexture surfaceTexture) {
        SimpleMediaPlayerController simpleMediaPlayerController = this.f26800j;
        try {
            String str = this.f26792a;
            if (str != null) {
                simpleMediaPlayerController.setVideoOutputSurface(new Surface(surfaceTexture));
                simpleMediaPlayerController.prepare(str, false);
                ComponentRenderEvent componentRenderEvent = this.f26794c;
                if (componentRenderEvent != null) {
                    componentRenderEvent.setComponentRequestTime(System.currentTimeMillis());
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void e() {
        this.f26796e = null;
        this.f26797f = null;
        ArrayList arrayList = this.f26801k;
        for (int iS = o.s(arrayList); -1 < iS; iS--) {
            ((SurfaceTexture) arrayList.remove(iS)).release();
        }
        SimpleMediaPlayerController simpleMediaPlayerController = this.f26800j;
        simpleMediaPlayerController.removeListener(this.l);
        e.f26802a.getClass();
        if (e.f26804c ? e.f26803b.b(simpleMediaPlayerController) : false) {
            if (this.f26798g) {
                simpleMediaPlayerController.stop();
            } else {
                ComponentRenderEvent componentRenderEvent = this.f26794c;
                if (componentRenderEvent != null) {
                    componentRenderEvent.setComponentInterruptTime(System.currentTimeMillis());
                }
            }
            simpleMediaPlayerController.reset();
            this.f26798g = false;
        } else {
            simpleMediaPlayerController.release();
        }
        this.f26793b.a(this);
    }

    public final void f(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        this.f26800j.setMaxVideoSize(i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i10, int i11) {
        l.g(surface, "surface");
        d(surface);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        l.g(surface, "surface");
        boolean z10 = this.f26798g;
        SimpleMediaPlayerController simpleMediaPlayerController = this.f26800j;
        if (z10) {
            simpleMediaPlayerController.stop();
        } else {
            ComponentRenderEvent componentRenderEvent = this.f26794c;
            if (componentRenderEvent != null) {
                componentRenderEvent.setComponentInterruptTime(System.currentTimeMillis());
            }
        }
        simpleMediaPlayerController.reset();
        this.f26798g = false;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i10, int i11) {
        l.g(surface, "surface");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
        l.g(surface, "surface");
    }

    public d(String str, a registry, ComponentRenderEvent componentRenderEvent, String str2, p308oi.a aVar, C1878g c1878g) {
        l.g(registry, "registry");
        this.f26792a = str;
        this.f26793b = registry;
        this.f26794c = componentRenderEvent;
        this.f26795d = str2;
        this.f26796e = aVar;
        this.f26797f = c1878g;
        e.f26802a.getClass();
        SimpleMediaPlayerController simpleMediaPlayerControllerA = e.f26803b.a();
        simpleMediaPlayerControllerA = simpleMediaPlayerControllerA == null ? new SimpleMediaPlayerController() : simpleMediaPlayerControllerA;
        this.f26800j = simpleMediaPlayerControllerA;
        this.f26801k = new ArrayList();
        registry.b(this);
        simpleMediaPlayerControllerA.enableAudioTrack(false);
        simpleMediaPlayerControllerA.enableVideoTrack(true);
        simpleMediaPlayerControllerA.setRepeatMode(2);
        c cVar = new c(this);
        this.l = cVar;
        simpleMediaPlayerControllerA.addListener(cVar);
    }
}
