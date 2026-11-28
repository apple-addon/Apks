package com.google.android.exoplayer2.video;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.TargetApi(17)
public final class DummySurface extends android.view.Surface {
    private static final java.lang.String TAG = "DummySurface";
    private static int secureMode;
    private static boolean secureModeInitialized;
    public final boolean secure;
    private final com.google.android.exoplayer2.video.DummySurface.DummySurfaceThread thread;
    private boolean threadReleased;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.video.DummySurface$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class DummySurfaceThread extends android.os.HandlerThread implements android.os.Handler.Callback {
        private static final int MSG_INIT = 1;
        private static final int MSG_RELEASE = 2;
        private com.google.android.exoplayer2.util.EGLSurfaceTexture eglSurfaceTexture;
        private android.os.Handler handler;
        private java.lang.Error initError;
        private java.lang.RuntimeException initException;
        private com.google.android.exoplayer2.video.DummySurface surface;

        public DummySurfaceThread() {
                r1 = this;
                java.lang.String r0 = "dummySurface"
                r1.<init>(r0)
                return
        }

        private void initInternal(int r4) {
                r3 = this;
                com.google.android.exoplayer2.util.EGLSurfaceTexture r0 = r3.eglSurfaceTexture
                com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
                com.google.android.exoplayer2.util.EGLSurfaceTexture r0 = r3.eglSurfaceTexture
                r0.init(r4)
                com.google.android.exoplayer2.video.DummySurface r0 = new com.google.android.exoplayer2.video.DummySurface
                com.google.android.exoplayer2.util.EGLSurfaceTexture r1 = r3.eglSurfaceTexture
                android.graphics.SurfaceTexture r1 = r1.getSurfaceTexture()
                if (r4 == 0) goto L16
                r4 = 1
                goto L17
            L16:
                r4 = 0
            L17:
                r2 = 0
                r0.<init>(r3, r1, r4, r2)
                r3.surface = r0
                return
        }

        private void releaseInternal() {
                r1 = this;
                com.google.android.exoplayer2.util.EGLSurfaceTexture r0 = r1.eglSurfaceTexture
                com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
                com.google.android.exoplayer2.util.EGLSurfaceTexture r1 = r1.eglSurfaceTexture
                r1.release()
                return
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(android.os.Message r4) {
                r3 = this;
                int r0 = r4.what
                r1 = 1
                if (r0 == r1) goto L1f
                r4 = 2
                if (r0 == r4) goto L9
                return r1
            L9:
                r3.releaseInternal()     // Catch: java.lang.Throwable -> L10
            Lc:
                r3.quit()
                goto L19
            L10:
                r4 = move-exception
                java.lang.String r0 = "DummySurface"
                java.lang.String r2 = "Failed to release dummy surface"
                com.google.android.exoplayer2.util.Log.e(r0, r2, r4)     // Catch: java.lang.Throwable -> L1a
                goto Lc
            L19:
                return r1
            L1a:
                r4 = move-exception
                r3.quit()
                throw r4
            L1f:
                int r4 = r4.arg1     // Catch: java.lang.Throwable -> L2d java.lang.Error -> L2f java.lang.RuntimeException -> L31
                r3.initInternal(r4)     // Catch: java.lang.Throwable -> L2d java.lang.Error -> L2f java.lang.RuntimeException -> L31
                monitor-enter(r3)
                r3.notify()     // Catch: java.lang.Throwable -> L2a
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L2a
                goto L53
            L2a:
                r4 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L2a
                throw r4
            L2d:
                r4 = move-exception
                goto L57
            L2f:
                r4 = move-exception
                goto L33
            L31:
                r4 = move-exception
                goto L45
            L33:
                java.lang.String r0 = "DummySurface"
                java.lang.String r2 = "Failed to initialize dummy surface"
                com.google.android.exoplayer2.util.Log.e(r0, r2, r4)     // Catch: java.lang.Throwable -> L2d
                r3.initError = r4     // Catch: java.lang.Throwable -> L2d
                monitor-enter(r3)
                r3.notify()     // Catch: java.lang.Throwable -> L42
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L42
                goto L53
            L42:
                r4 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L42
                throw r4
            L45:
                java.lang.String r0 = "DummySurface"
                java.lang.String r2 = "Failed to initialize dummy surface"
                com.google.android.exoplayer2.util.Log.e(r0, r2, r4)     // Catch: java.lang.Throwable -> L2d
                r3.initException = r4     // Catch: java.lang.Throwable -> L2d
                monitor-enter(r3)
                r3.notify()     // Catch: java.lang.Throwable -> L54
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L54
            L53:
                return r1
            L54:
                r4 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L54
                throw r4
            L57:
                monitor-enter(r3)
                r3.notify()     // Catch: java.lang.Throwable -> L5d
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L5d
                throw r4
            L5d:
                r4 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L5d
                throw r4
        }

        public com.google.android.exoplayer2.video.DummySurface init(int r4) {
                r3 = this;
                r3.start()
                android.os.Handler r0 = new android.os.Handler
                android.os.Looper r1 = r3.getLooper()
                r0.<init>(r1, r3)
                r3.handler = r0
                com.google.android.exoplayer2.util.EGLSurfaceTexture r1 = new com.google.android.exoplayer2.util.EGLSurfaceTexture
                r1.<init>(r0)
                r3.eglSurfaceTexture = r1
                monitor-enter(r3)
                android.os.Handler r0 = r3.handler     // Catch: java.lang.Throwable -> L31
                r1 = 1
                r2 = 0
                android.os.Message r4 = r0.obtainMessage(r1, r4, r2)     // Catch: java.lang.Throwable -> L31
                r4.sendToTarget()     // Catch: java.lang.Throwable -> L31
            L21:
                com.google.android.exoplayer2.video.DummySurface r4 = r3.surface     // Catch: java.lang.Throwable -> L31
                if (r4 != 0) goto L35
                java.lang.RuntimeException r4 = r3.initException     // Catch: java.lang.Throwable -> L31
                if (r4 != 0) goto L35
                java.lang.Error r4 = r3.initError     // Catch: java.lang.Throwable -> L31
                if (r4 != 0) goto L35
                r3.wait()     // Catch: java.lang.Throwable -> L31 java.lang.InterruptedException -> L33
                goto L21
            L31:
                r4 = move-exception
                goto L52
            L33:
                r2 = r1
                goto L21
            L35:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L31
                if (r2 == 0) goto L3f
                java.lang.Thread r4 = java.lang.Thread.currentThread()
                r4.interrupt()
            L3f:
                java.lang.RuntimeException r4 = r3.initException
                if (r4 != 0) goto L51
                java.lang.Error r4 = r3.initError
                if (r4 != 0) goto L50
                com.google.android.exoplayer2.video.DummySurface r3 = r3.surface
                java.lang.Object r3 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
                com.google.android.exoplayer2.video.DummySurface r3 = (com.google.android.exoplayer2.video.DummySurface) r3
                return r3
            L50:
                throw r4
            L51:
                throw r4
            L52:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L31
                throw r4
        }

        public void release() {
                r1 = this;
                android.os.Handler r0 = r1.handler
                com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
                android.os.Handler r1 = r1.handler
                r0 = 2
                r1.sendEmptyMessage(r0)
                return
        }
    }

    private DummySurface(com.google.android.exoplayer2.video.DummySurface.DummySurfaceThread r1, android.graphics.SurfaceTexture r2, boolean r3) {
            r0 = this;
            r0.<init>(r2)
            r0.thread = r1
            r0.secure = r3
            return
    }

    public /* synthetic */ DummySurface(com.google.android.exoplayer2.video.DummySurface.DummySurfaceThread r1, android.graphics.SurfaceTexture r2, boolean r3, com.google.android.exoplayer2.video.DummySurface.AnonymousClass1 r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    private static void assertApiLevel17OrHigher() {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 17
            if (r0 < r1) goto L7
            return
        L7:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Unsupported prior to API level 17"
            r0.<init>(r1)
            throw r0
    }

    private static int getSecureMode(android.content.Context r0) {
            boolean r0 = com.google.android.exoplayer2.util.GlUtil.isProtectedContentExtensionSupported(r0)
            if (r0 == 0) goto L10
            boolean r0 = com.google.android.exoplayer2.util.GlUtil.isSurfacelessContextExtensionSupported()
            if (r0 == 0) goto Le
            r0 = 1
            return r0
        Le:
            r0 = 2
            return r0
        L10:
            r0 = 0
            return r0
    }

    public static synchronized boolean isSecureSupported(android.content.Context r3) {
            java.lang.Class<com.google.android.exoplayer2.video.DummySurface> r0 = com.google.android.exoplayer2.video.DummySurface.class
            monitor-enter(r0)
            boolean r1 = com.google.android.exoplayer2.video.DummySurface.secureModeInitialized     // Catch: java.lang.Throwable -> L11
            r2 = 1
            if (r1 != 0) goto L13
            int r3 = getSecureMode(r3)     // Catch: java.lang.Throwable -> L11
            com.google.android.exoplayer2.video.DummySurface.secureMode = r3     // Catch: java.lang.Throwable -> L11
            com.google.android.exoplayer2.video.DummySurface.secureModeInitialized = r2     // Catch: java.lang.Throwable -> L11
            goto L13
        L11:
            r3 = move-exception
            goto L1b
        L13:
            int r3 = com.google.android.exoplayer2.video.DummySurface.secureMode     // Catch: java.lang.Throwable -> L11
            if (r3 == 0) goto L18
            goto L19
        L18:
            r2 = 0
        L19:
            monitor-exit(r0)
            return r2
        L1b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r3
    }

    public static com.google.android.exoplayer2.video.DummySurface newInstanceV17(android.content.Context r1, boolean r2) {
            assertApiLevel17OrHigher()
            r0 = 0
            if (r2 == 0) goto Lf
            boolean r1 = isSecureSupported(r1)
            if (r1 == 0) goto Ld
            goto Lf
        Ld:
            r1 = r0
            goto L10
        Lf:
            r1 = 1
        L10:
            com.google.android.exoplayer2.util.Assertions.checkState(r1)
            com.google.android.exoplayer2.video.DummySurface$DummySurfaceThread r1 = new com.google.android.exoplayer2.video.DummySurface$DummySurfaceThread
            r1.<init>()
            if (r2 == 0) goto L1c
            int r0 = com.google.android.exoplayer2.video.DummySurface.secureMode
        L1c:
            com.google.android.exoplayer2.video.DummySurface r1 = r1.init(r0)
            return r1
    }

    @Override // android.view.Surface
    public void release() {
            r2 = this;
            super.release()
            com.google.android.exoplayer2.video.DummySurface$DummySurfaceThread r0 = r2.thread
            monitor-enter(r0)
            boolean r1 = r2.threadReleased     // Catch: java.lang.Throwable -> L13
            if (r1 != 0) goto L15
            com.google.android.exoplayer2.video.DummySurface$DummySurfaceThread r1 = r2.thread     // Catch: java.lang.Throwable -> L13
            r1.release()     // Catch: java.lang.Throwable -> L13
            r1 = 1
            r2.threadReleased = r1     // Catch: java.lang.Throwable -> L13
            goto L15
        L13:
            r2 = move-exception
            goto L17
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            return
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r2
    }
}
