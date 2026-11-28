package p047C3;

import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;

/* JADX INFO: renamed from: C3.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0543q implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* JADX INFO: renamed from: g */
    public static final int[] f1796g = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* JADX INFO: renamed from: a */
    public final Handler f1797a;

    /* JADX INFO: renamed from: b */
    public final int[] f1798b = new int[1];

    /* JADX INFO: renamed from: c */
    public EGLDisplay f1799c;

    /* JADX INFO: renamed from: d */
    public EGLContext f1800d;

    /* JADX INFO: renamed from: e */
    public EGLSurface f1801e;

    /* JADX INFO: renamed from: f */
    public SurfaceTexture f1802f;

    public RunnableC0543q(Handler handler) {
        this.f1797a = handler;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f1797a.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTexture surfaceTexture = this.f1802f;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
