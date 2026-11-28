package p212K;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0684d;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p295O1.C4298l;

/* JADX INFO: renamed from: K.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class TextureViewSurfaceTextureListenerC3028m extends AbstractC2941A implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: e */
    public Surface f9854e;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        if (!C4298l.m6491b(0L, 0L)) {
            i10 = (int) 0;
            i11 = (int) 0;
            surfaceTexture.setDefaultBufferSize(i10, i11);
        }
        int i12 = i10;
        int i13 = i11;
        Surface surface = new Surface(surfaceTexture);
        this.f9854e = surface;
        if (this.f9535b != null) {
            this.f9537d = C4101g.m6221c(this.f9534a, null, EnumC4056I.UNDISPATCHED, new C3066z(this, surface, i12, i13, null), 1);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.f9854e;
        C19981l.m26522d(surface);
        C0684d c0684d = this.f9536c;
        if (c0684d != null) {
            c0684d.invoke(surface);
        }
        C4059J0 c4059j0 = this.f9537d;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        this.f9854e = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        if (!C4298l.m6491b(0L, 0L)) {
            surfaceTexture.setDefaultBufferSize((int) 0, (int) 0);
        }
        C19981l.m26522d(this.f9854e);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
