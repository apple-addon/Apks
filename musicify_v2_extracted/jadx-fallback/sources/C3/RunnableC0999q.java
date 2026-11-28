package C3;

/* JADX INFO: renamed from: C3.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0999q implements android.graphics.SurfaceTexture.OnFrameAvailableListener, java.lang.Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f1802g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Handler f1803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f1804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.opengl.EGLDisplay f1805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.opengl.EGLContext f1806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.opengl.EGLSurface f1807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.graphics.SurfaceTexture f1808f;

    static {
            r0 = 17
            int[] r0 = new int[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344} // fill-array
            C3.RunnableC0999q.f1802g = r0
            return
    }

    public RunnableC0999q(android.os.Handler r1) {
            r0 = this;
            r0.<init>()
            r0.f1803a = r1
            r1 = 1
            int[] r1 = new int[r1]
            r0.f1804b = r1
            return
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(android.graphics.SurfaceTexture r1) {
            r0 = this;
            android.os.Handler r1 = r0.f1803a
            r1.post(r0)
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r0 = this;
            android.graphics.SurfaceTexture r0 = r0.f1808f
            if (r0 == 0) goto L7
            r0.updateTexImage()     // Catch: java.lang.RuntimeException -> L7
        L7:
            return
    }
}
