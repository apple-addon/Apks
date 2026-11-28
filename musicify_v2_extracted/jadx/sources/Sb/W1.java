package Sb;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.apple.android.music.figarometrics.events.ComponentRenderEvent;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class W1 implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Surface f19913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Rb.q f19914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Rb.q, Unit> f19915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ComponentRenderEvent f19916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<P1, Unit> f19917e;

    /* JADX WARN: Multi-variable type inference failed */
    public W1(Rb.q qVar, p308oi.l<? super Rb.q, Unit> lVar, ComponentRenderEvent componentRenderEvent, p308oi.l<? super P1, Unit> lVar2) {
        this.f19914b = qVar;
        this.f19915c = lVar;
        this.f19916d = componentRenderEvent;
        this.f19917e = lVar2;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        kotlin.jvm.internal.l.g(surfaceTexture, "surfaceTexture");
        Surface surface = new Surface(surfaceTexture);
        this.f19913a = surface;
        Rb.q qVar = this.f19914b;
        qVar.d(surface, i10, i11);
        this.f19915c.invoke(qVar);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        kotlin.jvm.internal.l.g(surfaceTexture, "surfaceTexture");
        this.f19915c.invoke(null);
        Surface surface = this.f19913a;
        Rb.q qVar = this.f19914b;
        if (surface != null) {
            qVar.e(surface);
        }
        qVar.f();
        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
        ComponentRenderEvent componentRenderEvent = this.f19916d;
        componentRenderEvent.collectData();
        com.apple.android.music.metrics.f.f().d(componentRenderEvent);
        p308oi.l<P1, Unit> lVar = this.f19917e;
        if (lVar != null) {
            lVar.invoke(P1.Pause);
        }
        Surface surface2 = this.f19913a;
        if (surface2 != null) {
            surface2.release();
        }
        this.f19913a = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        kotlin.jvm.internal.l.g(surfaceTexture, "surfaceTexture");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        kotlin.jvm.internal.l.g(surfaceTexture, "surfaceTexture");
    }
}
