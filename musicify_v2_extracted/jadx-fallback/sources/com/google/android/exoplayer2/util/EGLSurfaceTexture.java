package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.TargetApi(17)
public final class EGLSurfaceTexture implements android.graphics.SurfaceTexture.OnFrameAvailableListener, java.lang.Runnable {
    private static final int[] EGL_CONFIG_ATTRIBUTES = null;
    private static final int EGL_PROTECTED_CONTENT_EXT = 12992;
    private static final int EGL_SURFACE_HEIGHT = 1;
    private static final int EGL_SURFACE_WIDTH = 1;
    public static final int SECURE_MODE_NONE = 0;
    public static final int SECURE_MODE_PROTECTED_PBUFFER = 2;
    public static final int SECURE_MODE_SURFACELESS_CONTEXT = 1;
    private final com.google.android.exoplayer2.util.EGLSurfaceTexture.TextureImageListener callback;
    private android.opengl.EGLContext context;
    private android.opengl.EGLDisplay display;
    private final android.os.Handler handler;
    private android.opengl.EGLSurface surface;
    private android.graphics.SurfaceTexture texture;
    private final int[] textureIdHolder;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.util.EGLSurfaceTexture$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class GlException extends java.lang.RuntimeException {
        private GlException(java.lang.String r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public /* synthetic */ GlException(java.lang.String r1, com.google.android.exoplayer2.util.EGLSurfaceTexture.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface SecureMode {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface TextureImageListener {
        void onFrameAvailable();
    }

    static {
            r0 = 17
            int[] r0 = new int[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344} // fill-array
            com.google.android.exoplayer2.util.EGLSurfaceTexture.EGL_CONFIG_ATTRIBUTES = r0
            return
    }

    public EGLSurfaceTexture(android.os.Handler r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public EGLSurfaceTexture(android.os.Handler r1, com.google.android.exoplayer2.util.EGLSurfaceTexture.TextureImageListener r2) {
            r0 = this;
            r0.<init>()
            r0.handler = r1
            r0.callback = r2
            r1 = 1
            int[] r1 = new int[r1]
            r0.textureIdHolder = r1
            return
    }

    private static android.opengl.EGLConfig chooseEGLConfig(android.opengl.EGLDisplay r9) {
            r0 = 1
            android.opengl.EGLConfig[] r4 = new android.opengl.EGLConfig[r0]
            int[] r7 = new int[r0]
            int[] r2 = com.google.android.exoplayer2.util.EGLSurfaceTexture.EGL_CONFIG_ATTRIBUTES
            r6 = 1
            r8 = 0
            r3 = 0
            r5 = 0
            r1 = r9
            boolean r9 = android.opengl.EGL14.eglChooseConfig(r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = 0
            if (r9 == 0) goto L1c
            r1 = r7[r0]
            if (r1 <= 0) goto L1c
            r1 = r4[r0]
            if (r1 == 0) goto L1c
            return r1
        L1c:
            com.google.android.exoplayer2.util.EGLSurfaceTexture$GlException r1 = new com.google.android.exoplayer2.util.EGLSurfaceTexture$GlException
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            r2 = r7[r0]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0 = r4[r0]
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r2, r0}
            java.lang.String r0 = "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s"
            java.lang.String r9 = com.google.android.exoplayer2.util.Util.formatInvariant(r0, r9)
            r0 = 0
            r1.<init>(r9, r0)
            throw r1
    }

    private static android.opengl.EGLContext createEGLContext(android.opengl.EGLDisplay r6, android.opengl.EGLConfig r7, int r8) {
            r0 = 12344(0x3038, float:1.7298E-41)
            r1 = 12440(0x3098, float:1.7432E-41)
            r2 = 3
            r3 = 1
            r4 = 0
            r5 = 2
            if (r8 != 0) goto L13
            int[] r8 = new int[r2]
            r8[r4] = r1
            r8[r3] = r5
            r8[r5] = r0
            goto L23
        L13:
            r8 = 5
            int[] r8 = new int[r8]
            r8[r4] = r1
            r8[r3] = r5
            r1 = 12992(0x32c0, float:1.8206E-41)
            r8[r5] = r1
            r8[r2] = r3
            r1 = 4
            r8[r1] = r0
        L23:
            android.opengl.EGLContext r0 = android.opengl.EGL14.EGL_NO_CONTEXT
            android.opengl.EGLContext r6 = android.opengl.EGL14.eglCreateContext(r6, r7, r0, r8, r4)
            if (r6 == 0) goto L2c
            return r6
        L2c:
            com.google.android.exoplayer2.util.EGLSurfaceTexture$GlException r6 = new com.google.android.exoplayer2.util.EGLSurfaceTexture$GlException
            java.lang.String r7 = "eglCreateContext failed"
            r8 = 0
            r6.<init>(r7, r8)
            throw r6
    }

    private static android.opengl.EGLSurface createEGLSurface(android.opengl.EGLDisplay r10, android.opengl.EGLConfig r11, android.opengl.EGLContext r12, int r13) {
            r0 = 0
            r1 = 1
            if (r13 != r1) goto L7
            android.opengl.EGLSurface r11 = android.opengl.EGL14.EGL_NO_SURFACE
            goto L3b
        L7:
            r2 = 12344(0x3038, float:1.7298E-41)
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 12374(0x3056, float:1.734E-41)
            r7 = 12375(0x3057, float:1.7341E-41)
            r8 = 0
            r9 = 2
            if (r13 != r9) goto L29
            r13 = 7
            int[] r13 = new int[r13]
            r13[r8] = r7
            r13[r1] = r1
            r13[r9] = r6
            r13[r5] = r1
            r5 = 12992(0x32c0, float:1.8206E-41)
            r13[r4] = r5
            r13[r3] = r1
            r1 = 6
            r13[r1] = r2
            goto L35
        L29:
            int[] r13 = new int[r3]
            r13[r8] = r7
            r13[r1] = r1
            r13[r9] = r6
            r13[r5] = r1
            r13[r4] = r2
        L35:
            android.opengl.EGLSurface r11 = android.opengl.EGL14.eglCreatePbufferSurface(r10, r11, r13, r8)
            if (r11 == 0) goto L4a
        L3b:
            boolean r10 = android.opengl.EGL14.eglMakeCurrent(r10, r11, r11, r12)
            if (r10 == 0) goto L42
            return r11
        L42:
            com.google.android.exoplayer2.util.EGLSurfaceTexture$GlException r10 = new com.google.android.exoplayer2.util.EGLSurfaceTexture$GlException
            java.lang.String r11 = "eglMakeCurrent failed"
            r10.<init>(r11, r0)
            throw r10
        L4a:
            com.google.android.exoplayer2.util.EGLSurfaceTexture$GlException r10 = new com.google.android.exoplayer2.util.EGLSurfaceTexture$GlException
            java.lang.String r11 = "eglCreatePbufferSurface failed"
            r10.<init>(r11, r0)
            throw r10
    }

    private void dispatchOnFrameAvailable() {
            r0 = this;
            com.google.android.exoplayer2.util.EGLSurfaceTexture$TextureImageListener r0 = r0.callback
            if (r0 == 0) goto L7
            r0.onFrameAvailable()
        L7:
            return
    }

    private static void generateTextureIds(int[] r2) {
            r0 = 1
            r1 = 0
            android.opengl.GLES20.glGenTextures(r0, r2, r1)
            com.google.android.exoplayer2.util.GlUtil.checkGlError()
            return
    }

    private static android.opengl.EGLDisplay getDefaultDisplay() {
            r0 = 0
            android.opengl.EGLDisplay r1 = android.opengl.EGL14.eglGetDisplay(r0)
            r2 = 0
            if (r1 == 0) goto L1b
            r3 = 2
            int[] r3 = new int[r3]
            r4 = 1
            boolean r0 = android.opengl.EGL14.eglInitialize(r1, r3, r0, r3, r4)
            if (r0 == 0) goto L13
            return r1
        L13:
            com.google.android.exoplayer2.util.EGLSurfaceTexture$GlException r0 = new com.google.android.exoplayer2.util.EGLSurfaceTexture$GlException
            java.lang.String r1 = "eglInitialize failed"
            r0.<init>(r1, r2)
            throw r0
        L1b:
            com.google.android.exoplayer2.util.EGLSurfaceTexture$GlException r0 = new com.google.android.exoplayer2.util.EGLSurfaceTexture$GlException
            java.lang.String r1 = "eglGetDisplay failed"
            r0.<init>(r1, r2)
            throw r0
    }

    public android.graphics.SurfaceTexture getSurfaceTexture() {
            r0 = this;
            android.graphics.SurfaceTexture r0 = r0.texture
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            android.graphics.SurfaceTexture r0 = (android.graphics.SurfaceTexture) r0
            return r0
    }

    public void init(int r4) {
            r3 = this;
            android.opengl.EGLDisplay r0 = getDefaultDisplay()
            r3.display = r0
            android.opengl.EGLConfig r0 = chooseEGLConfig(r0)
            android.opengl.EGLDisplay r1 = r3.display
            android.opengl.EGLContext r1 = createEGLContext(r1, r0, r4)
            r3.context = r1
            android.opengl.EGLDisplay r2 = r3.display
            android.opengl.EGLSurface r4 = createEGLSurface(r2, r0, r1, r4)
            r3.surface = r4
            int[] r4 = r3.textureIdHolder
            generateTextureIds(r4)
            android.graphics.SurfaceTexture r4 = new android.graphics.SurfaceTexture
            int[] r0 = r3.textureIdHolder
            r1 = 0
            r0 = r0[r1]
            r4.<init>(r0)
            r3.texture = r4
            r4.setOnFrameAvailableListener(r3)
            return
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(android.graphics.SurfaceTexture r1) {
            r0 = this;
            android.os.Handler r1 = r0.handler
            r1.post(r0)
            return
    }

    public void release() {
            r6 = this;
            android.os.Handler r0 = r6.handler
            r0.removeCallbacks(r6)
            r0 = 19
            r1 = 0
            android.graphics.SurfaceTexture r2 = r6.texture     // Catch: java.lang.Throwable -> L17
            if (r2 == 0) goto L19
            r2.release()     // Catch: java.lang.Throwable -> L17
            int[] r2 = r6.textureIdHolder     // Catch: java.lang.Throwable -> L17
            r3 = 0
            r4 = 1
            android.opengl.GLES20.glDeleteTextures(r4, r2, r3)     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r2 = move-exception
            goto L6b
        L19:
            android.opengl.EGLDisplay r2 = r6.display
            if (r2 == 0) goto L2e
            android.opengl.EGLDisplay r3 = android.opengl.EGL14.EGL_NO_DISPLAY
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L2e
            android.opengl.EGLDisplay r2 = r6.display
            android.opengl.EGLSurface r3 = android.opengl.EGL14.EGL_NO_SURFACE
            android.opengl.EGLContext r4 = android.opengl.EGL14.EGL_NO_CONTEXT
            android.opengl.EGL14.eglMakeCurrent(r2, r3, r3, r4)
        L2e:
            android.opengl.EGLSurface r2 = r6.surface
            if (r2 == 0) goto L41
            android.opengl.EGLSurface r3 = android.opengl.EGL14.EGL_NO_SURFACE
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L41
            android.opengl.EGLDisplay r2 = r6.display
            android.opengl.EGLSurface r3 = r6.surface
            android.opengl.EGL14.eglDestroySurface(r2, r3)
        L41:
            android.opengl.EGLContext r2 = r6.context
            if (r2 == 0) goto L4a
            android.opengl.EGLDisplay r3 = r6.display
            android.opengl.EGL14.eglDestroyContext(r3, r2)
        L4a:
            int r2 = com.google.android.exoplayer2.util.Util.SDK_INT
            if (r2 < r0) goto L51
            android.opengl.EGL14.eglReleaseThread()
        L51:
            android.opengl.EGLDisplay r0 = r6.display
            if (r0 == 0) goto L62
            android.opengl.EGLDisplay r2 = android.opengl.EGL14.EGL_NO_DISPLAY
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L62
            android.opengl.EGLDisplay r0 = r6.display
            android.opengl.EGL14.eglTerminate(r0)
        L62:
            r6.display = r1
            r6.context = r1
            r6.surface = r1
            r6.texture = r1
            return
        L6b:
            android.opengl.EGLDisplay r3 = r6.display
            if (r3 == 0) goto L80
            android.opengl.EGLDisplay r4 = android.opengl.EGL14.EGL_NO_DISPLAY
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L80
            android.opengl.EGLDisplay r3 = r6.display
            android.opengl.EGLSurface r4 = android.opengl.EGL14.EGL_NO_SURFACE
            android.opengl.EGLContext r5 = android.opengl.EGL14.EGL_NO_CONTEXT
            android.opengl.EGL14.eglMakeCurrent(r3, r4, r4, r5)
        L80:
            android.opengl.EGLSurface r3 = r6.surface
            if (r3 == 0) goto L93
            android.opengl.EGLSurface r4 = android.opengl.EGL14.EGL_NO_SURFACE
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L93
            android.opengl.EGLDisplay r3 = r6.display
            android.opengl.EGLSurface r4 = r6.surface
            android.opengl.EGL14.eglDestroySurface(r3, r4)
        L93:
            android.opengl.EGLContext r3 = r6.context
            if (r3 == 0) goto L9c
            android.opengl.EGLDisplay r4 = r6.display
            android.opengl.EGL14.eglDestroyContext(r4, r3)
        L9c:
            int r3 = com.google.android.exoplayer2.util.Util.SDK_INT
            if (r3 < r0) goto La3
            android.opengl.EGL14.eglReleaseThread()
        La3:
            android.opengl.EGLDisplay r0 = r6.display
            if (r0 == 0) goto Lb4
            android.opengl.EGLDisplay r3 = android.opengl.EGL14.EGL_NO_DISPLAY
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto Lb4
            android.opengl.EGLDisplay r0 = r6.display
            android.opengl.EGL14.eglTerminate(r0)
        Lb4:
            r6.display = r1
            r6.context = r1
            r6.surface = r1
            r6.texture = r1
            throw r2
    }

    @Override // java.lang.Runnable
    public void run() {
            r0 = this;
            r0.dispatchOnFrameAvailable()
            android.graphics.SurfaceTexture r0 = r0.texture
            if (r0 == 0) goto La
            r0.updateTexImage()     // Catch: java.lang.RuntimeException -> La
        La:
            return
    }
}
