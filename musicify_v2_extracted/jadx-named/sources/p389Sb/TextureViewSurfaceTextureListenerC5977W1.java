package p389Sb;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.apple.android.music.figarometrics.events.ComponentRenderEvent;
import com.apple.android.music.metrics.C13335f;
import com.apple.android.music.metrics.EnumC13331b;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p368Rb.C5071q;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Sb.W1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class TextureViewSurfaceTextureListenerC5977W1 implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a */
    public Surface f20168a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5071q f20169b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l<C5071q, Unit> f20170c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ComponentRenderEvent f20171d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<EnumC5929P1, Unit> f20172e;

    /* JADX WARN: Multi-variable type inference failed */
    public TextureViewSurfaceTextureListenerC5977W1(C5071q c5071q, InterfaceC21233l<? super C5071q, Unit> interfaceC21233l, ComponentRenderEvent componentRenderEvent, InterfaceC21233l<? super EnumC5929P1, Unit> interfaceC21233l2) {
        this.f20169b = c5071q;
        this.f20170c = interfaceC21233l;
        this.f20171d = componentRenderEvent;
        this.f20172e = interfaceC21233l2;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        C19981l.m26525g(surfaceTexture, "surfaceTexture");
        Surface surface = new Surface(surfaceTexture);
        this.f20168a = surface;
        C5071q c5071q = this.f20169b;
        c5071q.m7365d(surface, i10, i11);
        this.f20170c.invoke(c5071q);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C19981l.m26525g(surfaceTexture, "surfaceTexture");
        this.f20170c.invoke(null);
        Surface surface = this.f20168a;
        C5071q c5071q = this.f20169b;
        if (surface != null) {
            c5071q.m7366e(surface);
        }
        c5071q.m7367f();
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        ComponentRenderEvent componentRenderEvent = this.f20171d;
        componentRenderEvent.collectData();
        C13335f.m16940f().m6046d(componentRenderEvent);
        InterfaceC21233l<EnumC5929P1, Unit> interfaceC21233l = this.f20172e;
        if (interfaceC21233l != null) {
            interfaceC21233l.invoke(EnumC5929P1.Pause);
        }
        Surface surface2 = this.f20168a;
        if (surface2 != null) {
            surface2.release();
        }
        this.f20168a = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        C19981l.m26525g(surfaceTexture, "surfaceTexture");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        C19981l.m26525g(surfaceTexture, "surfaceTexture");
    }
}
