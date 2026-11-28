package K;

import Ck.C1019d;
import Nj.C1699g;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;

/* JADX INFO: renamed from: K.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class TextureViewSurfaceTextureListenerC1546m extends A implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f9742e;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        if (!O1.l.b(0L, 0L)) {
            i10 = (int) 0;
            i11 = (int) 0;
            surfaceTexture.setDefaultBufferSize(i10, i11);
        }
        int i12 = i10;
        int i13 = i11;
        Surface surface = new Surface(surfaceTexture);
        this.f9742e = surface;
        if (this.f9423b != null) {
            this.f9425d = C1699g.c(this.f9422a, null, Nj.I.UNDISPATCHED, new C1571z(this, surface, i12, i13, null), 1);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.f9742e;
        kotlin.jvm.internal.l.d(surface);
        C1019d c1019d = this.f9424c;
        if (c1019d != null) {
            c1019d.invoke(surface);
        }
        Nj.J0 j10 = this.f9425d;
        if (j10 != null) {
            j10.a(null);
        }
        this.f9742e = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        if (!O1.l.b(0L, 0L)) {
            surfaceTexture.setDefaultBufferSize((int) 0, (int) 0);
        }
        kotlin.jvm.internal.l.d(this.f9742e);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
