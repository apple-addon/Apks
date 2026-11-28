package X3;

/* JADX INFO: renamed from: X3.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2716j extends android.view.Surface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f25668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f25669e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f25670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X3.C2716j.a f25671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25672c;

    /* JADX INFO: renamed from: X3.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends android.os.HandlerThread implements android.os.Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public C3.RunnableC0999q f25673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.os.Handler f25674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.Error f25675c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.RuntimeException f25676d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public X3.C2716j f25677e;

        public final void a(int r18) throws C3.C1000s.a {
                r17 = this;
                r0 = r17
                r1 = r18
                C3.q r2 = r0.f25673a
                r2.getClass()
                C3.q r2 = r0.f25673a
                r2.getClass()
                r3 = 0
                android.opengl.EGLDisplay r4 = android.opengl.EGL14.eglGetDisplay(r3)
                r12 = 1
                if (r4 == 0) goto L18
                r5 = r12
                goto L19
            L18:
                r5 = r3
            L19:
                java.lang.String r6 = "eglGetDisplay failed"
                C3.C1000s.b(r6, r5)
                r13 = 2
                int[] r5 = new int[r13]
                boolean r5 = android.opengl.EGL14.eglInitialize(r4, r5, r3, r5, r12)
                java.lang.String r6 = "eglInitialize failed"
                C3.C1000s.b(r6, r5)
                r2.f1805c = r4
                android.opengl.EGLConfig[] r7 = new android.opengl.EGLConfig[r12]
                int[] r10 = new int[r12]
                int[] r5 = C3.RunnableC0999q.f1802g
                r6 = 0
                r8 = 0
                r9 = 1
                r11 = 0
                boolean r4 = android.opengl.EGL14.eglChooseConfig(r4, r5, r6, r7, r8, r9, r10, r11)
                if (r4 == 0) goto L46
                r5 = r10[r3]
                if (r5 <= 0) goto L46
                r5 = r7[r3]
                if (r5 == 0) goto L46
                r5 = r12
                goto L47
            L46:
                r5 = r3
            L47:
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
                r6 = r10[r3]
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                r8 = r7[r3]
                java.lang.Object[] r4 = new java.lang.Object[]{r4, r6, r8}
                int r6 = C3.d0.f1720a
                java.util.Locale r6 = java.util.Locale.US
                java.lang.String r8 = "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s"
                java.lang.String r4 = java.lang.String.format(r6, r8, r4)
                C3.C1000s.b(r4, r5)
                r4 = r7[r3]
                android.opengl.EGLDisplay r5 = r2.f1805c
                r6 = 4
                r7 = 12992(0x32c0, float:1.8206E-41)
                r8 = 5
                r9 = 3
                r10 = 12344(0x3038, float:1.7298E-41)
                r11 = 12440(0x3098, float:1.7432E-41)
                if (r1 != 0) goto L7c
                int[] r14 = new int[r9]
                r14[r3] = r11
                r14[r12] = r13
                r14[r13] = r10
                goto L88
            L7c:
                int[] r14 = new int[r8]
                r14[r3] = r11
                r14[r12] = r13
                r14[r13] = r7
                r14[r9] = r12
                r14[r6] = r10
            L88:
                android.opengl.EGLContext r11 = android.opengl.EGL14.EGL_NO_CONTEXT
                android.opengl.EGLContext r5 = android.opengl.EGL14.eglCreateContext(r5, r4, r11, r14, r3)
                if (r5 == 0) goto L92
                r11 = r12
                goto L93
            L92:
                r11 = r3
            L93:
                java.lang.String r14 = "eglCreateContext failed"
                C3.C1000s.b(r14, r11)
                r2.f1806d = r5
                android.opengl.EGLDisplay r11 = r2.f1805c
                if (r1 != r12) goto La1
                android.opengl.EGLSurface r4 = android.opengl.EGL14.EGL_NO_SURFACE
                goto Ld8
            La1:
                r14 = 12374(0x3056, float:1.734E-41)
                r15 = 12375(0x3057, float:1.7341E-41)
                if (r1 != r13) goto Lbc
                r16 = r6
                r6 = 7
                int[] r6 = new int[r6]
                r6[r3] = r15
                r6[r12] = r12
                r6[r13] = r14
                r6[r9] = r12
                r6[r16] = r7
                r6[r8] = r12
                r7 = 6
                r6[r7] = r10
                goto Lca
            Lbc:
                r16 = r6
                int[] r6 = new int[r8]
                r6[r3] = r15
                r6[r12] = r12
                r6[r13] = r14
                r6[r9] = r12
                r6[r16] = r10
            Lca:
                android.opengl.EGLSurface r4 = android.opengl.EGL14.eglCreatePbufferSurface(r11, r4, r6, r3)
                if (r4 == 0) goto Ld2
                r6 = r12
                goto Ld3
            Ld2:
                r6 = r3
            Ld3:
                java.lang.String r7 = "eglCreatePbufferSurface failed"
                C3.C1000s.b(r7, r6)
            Ld8:
                boolean r5 = android.opengl.EGL14.eglMakeCurrent(r11, r4, r4, r5)
                java.lang.String r6 = "eglMakeCurrent failed"
                C3.C1000s.b(r6, r5)
                r2.f1807e = r4
                int[] r4 = r2.f1804b
                android.opengl.GLES20.glGenTextures(r12, r4, r3)
                C3.C1000s.a()
                android.graphics.SurfaceTexture r5 = new android.graphics.SurfaceTexture
                r4 = r4[r3]
                r5.<init>(r4)
                r2.f1808f = r5
                r5.setOnFrameAvailableListener(r2)
                X3.j r2 = new X3.j
                C3.q r4 = r0.f25673a
                android.graphics.SurfaceTexture r4 = r4.f1808f
                r4.getClass()
                if (r1 == 0) goto L103
                r3 = r12
            L103:
                r2.<init>(r0, r4, r3)
                r0.f25677e = r2
                return
        }

        public final void b() {
                r5 = this;
                C3.q r0 = r5.f25673a
                r0.getClass()
                C3.q r5 = r5.f25673a
                android.os.Handler r0 = r5.f1803a
                r0.removeCallbacks(r5)
                r0 = 0
                android.graphics.SurfaceTexture r1 = r5.f1808f     // Catch: java.lang.Throwable -> L1c
                if (r1 == 0) goto L1e
                r1.release()     // Catch: java.lang.Throwable -> L1c
                int[] r1 = r5.f1804b     // Catch: java.lang.Throwable -> L1c
                r2 = 0
                r3 = 1
                android.opengl.GLES20.glDeleteTextures(r3, r1, r2)     // Catch: java.lang.Throwable -> L1c
                goto L1e
            L1c:
                r1 = move-exception
                goto L6c
            L1e:
                android.opengl.EGLDisplay r1 = r5.f1805c
                if (r1 == 0) goto L33
                android.opengl.EGLDisplay r2 = android.opengl.EGL14.EGL_NO_DISPLAY
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L33
                android.opengl.EGLDisplay r1 = r5.f1805c
                android.opengl.EGLSurface r2 = android.opengl.EGL14.EGL_NO_SURFACE
                android.opengl.EGLContext r3 = android.opengl.EGL14.EGL_NO_CONTEXT
                android.opengl.EGL14.eglMakeCurrent(r1, r2, r2, r3)
            L33:
                android.opengl.EGLSurface r1 = r5.f1807e
                if (r1 == 0) goto L46
                android.opengl.EGLSurface r2 = android.opengl.EGL14.EGL_NO_SURFACE
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L46
                android.opengl.EGLDisplay r1 = r5.f1805c
                android.opengl.EGLSurface r2 = r5.f1807e
                android.opengl.EGL14.eglDestroySurface(r1, r2)
            L46:
                android.opengl.EGLContext r1 = r5.f1806d
                if (r1 == 0) goto L4f
                android.opengl.EGLDisplay r2 = r5.f1805c
                android.opengl.EGL14.eglDestroyContext(r2, r1)
            L4f:
                android.opengl.EGL14.eglReleaseThread()
                android.opengl.EGLDisplay r1 = r5.f1805c
                if (r1 == 0) goto L63
                android.opengl.EGLDisplay r2 = android.opengl.EGL14.EGL_NO_DISPLAY
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L63
                android.opengl.EGLDisplay r1 = r5.f1805c
                android.opengl.EGL14.eglTerminate(r1)
            L63:
                r5.f1805c = r0
                r5.f1806d = r0
                r5.f1807e = r0
                r5.f1808f = r0
                return
            L6c:
                android.opengl.EGLDisplay r2 = r5.f1805c
                if (r2 == 0) goto L81
                android.opengl.EGLDisplay r3 = android.opengl.EGL14.EGL_NO_DISPLAY
                boolean r2 = r2.equals(r3)
                if (r2 != 0) goto L81
                android.opengl.EGLDisplay r2 = r5.f1805c
                android.opengl.EGLSurface r3 = android.opengl.EGL14.EGL_NO_SURFACE
                android.opengl.EGLContext r4 = android.opengl.EGL14.EGL_NO_CONTEXT
                android.opengl.EGL14.eglMakeCurrent(r2, r3, r3, r4)
            L81:
                android.opengl.EGLSurface r2 = r5.f1807e
                if (r2 == 0) goto L94
                android.opengl.EGLSurface r3 = android.opengl.EGL14.EGL_NO_SURFACE
                boolean r2 = r2.equals(r3)
                if (r2 != 0) goto L94
                android.opengl.EGLDisplay r2 = r5.f1805c
                android.opengl.EGLSurface r3 = r5.f1807e
                android.opengl.EGL14.eglDestroySurface(r2, r3)
            L94:
                android.opengl.EGLContext r2 = r5.f1806d
                if (r2 == 0) goto L9d
                android.opengl.EGLDisplay r3 = r5.f1805c
                android.opengl.EGL14.eglDestroyContext(r3, r2)
            L9d:
                android.opengl.EGL14.eglReleaseThread()
                android.opengl.EGLDisplay r2 = r5.f1805c
                if (r2 == 0) goto Lb1
                android.opengl.EGLDisplay r3 = android.opengl.EGL14.EGL_NO_DISPLAY
                boolean r2 = r2.equals(r3)
                if (r2 != 0) goto Lb1
                android.opengl.EGLDisplay r2 = r5.f1805c
                android.opengl.EGL14.eglTerminate(r2)
            Lb1:
                r5.f1805c = r0
                r5.f1806d = r0
                r5.f1807e = r0
                r5.f1808f = r0
                throw r1
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(android.os.Message r3) {
                r2 = this;
                int r0 = r3.what
                r1 = 1
                if (r0 == r1) goto L1f
                r3 = 2
                if (r0 == r3) goto L9
                goto L66
            L9:
                r2.b()     // Catch: java.lang.Throwable -> L10
                r2.quit()
                return r1
            L10:
                r3 = move-exception
                java.lang.String r0 = "Failed to release placeholder surface"
                C3.C1005x.e(r0, r3)     // Catch: java.lang.Throwable -> L1a
                r2.quit()
                goto L66
            L1a:
                r3 = move-exception
                r2.quit()
                throw r3
            L1f:
                int r3 = r3.arg1     // Catch: java.lang.Throwable -> L2d java.lang.Error -> L2f C3.C1000s.a -> L31 java.lang.RuntimeException -> L33
                r2.a(r3)     // Catch: java.lang.Throwable -> L2d java.lang.Error -> L2f C3.C1000s.a -> L31 java.lang.RuntimeException -> L33
                monitor-enter(r2)
                r2.notify()     // Catch: java.lang.Throwable -> L2a
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
                return r1
            L2a:
                r3 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
                throw r3
            L2d:
                r3 = move-exception
                goto L6a
            L2f:
                r3 = move-exception
                goto L35
            L31:
                r3 = move-exception
                goto L45
            L33:
                r3 = move-exception
                goto L5a
            L35:
                java.lang.String r0 = "Failed to initialize placeholder surface"
                C3.C1005x.e(r0, r3)     // Catch: java.lang.Throwable -> L2d
                r2.f25675c = r3     // Catch: java.lang.Throwable -> L2d
                monitor-enter(r2)
                r2.notify()     // Catch: java.lang.Throwable -> L42
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L42
                goto L66
            L42:
                r3 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L42
                throw r3
            L45:
                java.lang.String r0 = "Failed to initialize placeholder surface"
                C3.C1005x.e(r0, r3)     // Catch: java.lang.Throwable -> L2d
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2d
                r0.<init>(r3)     // Catch: java.lang.Throwable -> L2d
                r2.f25676d = r0     // Catch: java.lang.Throwable -> L2d
                monitor-enter(r2)
                r2.notify()     // Catch: java.lang.Throwable -> L57
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L57
                goto L66
            L57:
                r3 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L57
                throw r3
            L5a:
                java.lang.String r0 = "Failed to initialize placeholder surface"
                C3.C1005x.e(r0, r3)     // Catch: java.lang.Throwable -> L2d
                r2.f25676d = r3     // Catch: java.lang.Throwable -> L2d
                monitor-enter(r2)
                r2.notify()     // Catch: java.lang.Throwable -> L67
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L67
            L66:
                return r1
            L67:
                r3 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L67
                throw r3
            L6a:
                monitor-enter(r2)
                r2.notify()     // Catch: java.lang.Throwable -> L70
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L70
                throw r3
            L70:
                r3 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L70
                throw r3
        }
    }

    public C2716j(X3.C2716j.a r1, android.graphics.SurfaceTexture r2, boolean r3) {
            r0 = this;
            r0.<init>(r2)
            r0.f25671b = r1
            r0.f25670a = r3
            return
    }

    public static synchronized boolean a() {
            java.lang.Class<X3.j> r0 = X3.C2716j.class
            monitor-enter(r0)
            boolean r1 = X3.C2716j.f25669e     // Catch: java.lang.Throwable -> L3c
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L3e
            java.lang.String r1 = "EGL_EXT_protected_content"
            boolean r1 = C3.C1000s.c(r1)     // Catch: C3.C1000s.a -> L1d java.lang.Throwable -> L3c
            if (r1 == 0) goto L1f
            java.lang.String r1 = "EGL_KHR_surfaceless_context"
            boolean r1 = C3.C1000s.c(r1)     // Catch: C3.C1000s.a -> L1d java.lang.Throwable -> L3c
            if (r1 == 0) goto L1b
            r1 = r3
            goto L37
        L1b:
            r1 = 2
            goto L37
        L1d:
            r1 = move-exception
            goto L21
        L1f:
            r1 = r2
            goto L37
        L21:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3c
            java.lang.String r5 = "Failed to determine secure mode due to GL error: "
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L3c
            r4.append(r1)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L3c
            C3.C1005x.d(r1)     // Catch: java.lang.Throwable -> L3c
            goto L1f
        L37:
            X3.C2716j.f25668d = r1     // Catch: java.lang.Throwable -> L3c
            X3.C2716j.f25669e = r3     // Catch: java.lang.Throwable -> L3c
            goto L3e
        L3c:
            r1 = move-exception
            goto L45
        L3e:
            int r1 = X3.C2716j.f25668d     // Catch: java.lang.Throwable -> L3c
            if (r1 == 0) goto L43
            r2 = r3
        L43:
            monitor-exit(r0)
            return r2
        L45:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            throw r1
    }

    @Override // android.view.Surface
    public final void release() {
            r3 = this;
            super.release()
            X3.j$a r0 = r3.f25671b
            monitor-enter(r0)
            boolean r1 = r3.f25672c     // Catch: java.lang.Throwable -> L1b
            if (r1 != 0) goto L1d
            X3.j$a r1 = r3.f25671b     // Catch: java.lang.Throwable -> L1b
            android.os.Handler r2 = r1.f25674b     // Catch: java.lang.Throwable -> L1b
            r2.getClass()     // Catch: java.lang.Throwable -> L1b
            android.os.Handler r1 = r1.f25674b     // Catch: java.lang.Throwable -> L1b
            r2 = 2
            r1.sendEmptyMessage(r2)     // Catch: java.lang.Throwable -> L1b
            r1 = 1
            r3.f25672c = r1     // Catch: java.lang.Throwable -> L1b
            goto L1d
        L1b:
            r3 = move-exception
            goto L1f
        L1d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            return
        L1f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            throw r3
    }
}
