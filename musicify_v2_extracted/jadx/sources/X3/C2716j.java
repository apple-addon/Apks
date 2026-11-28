package X3;

import C3.C1000s;
import C3.C1005x;
import C3.RunnableC0999q;
import C3.d0;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import java.util.Locale;

/* JADX INFO: renamed from: X3.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2716j extends Surface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f25668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f25669e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f25670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f25671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25672c;

    /* JADX INFO: renamed from: X3.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RunnableC0999q f25673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Handler f25674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Error f25675c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RuntimeException f25676d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public C2716j f25677e;

        public final void a(int i10) throws C1000s.a {
            EGLSurface eGLSurfaceEglCreatePbufferSurface;
            this.f25673a.getClass();
            RunnableC0999q runnableC0999q = this.f25673a;
            runnableC0999q.getClass();
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            C1000s.b("eglGetDisplay failed", eGLDisplayEglGetDisplay != null);
            int[] iArr = new int[2];
            C1000s.b("eglInitialize failed", EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1));
            runnableC0999q.f1805c = eGLDisplayEglGetDisplay;
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            int[] iArr2 = new int[1];
            boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, RunnableC0999q.f1802g, 0, eGLConfigArr, 0, 1, iArr2, 0);
            boolean z10 = zEglChooseConfig && iArr2[0] > 0 && eGLConfigArr[0] != null;
            Object[] objArr = {Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr2[0]), eGLConfigArr[0]};
            int i11 = d0.f1720a;
            C1000s.b(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr), z10);
            EGLConfig eGLConfig = eGLConfigArr[0];
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(runnableC0999q.f1805c, eGLConfig, EGL14.EGL_NO_CONTEXT, i10 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
            C1000s.b("eglCreateContext failed", eGLContextEglCreateContext != null);
            runnableC0999q.f1806d = eGLContextEglCreateContext;
            EGLDisplay eGLDisplay = runnableC0999q.f1805c;
            if (i10 == 1) {
                eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
            } else {
                eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i10 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
                C1000s.b("eglCreatePbufferSurface failed", eGLSurfaceEglCreatePbufferSurface != null);
            }
            C1000s.b("eglMakeCurrent failed", EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext));
            runnableC0999q.f1807e = eGLSurfaceEglCreatePbufferSurface;
            int[] iArr3 = runnableC0999q.f1804b;
            GLES20.glGenTextures(1, iArr3, 0);
            C1000s.a();
            SurfaceTexture surfaceTexture = new SurfaceTexture(iArr3[0]);
            runnableC0999q.f1808f = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(runnableC0999q);
            SurfaceTexture surfaceTexture2 = this.f25673a.f1808f;
            surfaceTexture2.getClass();
            this.f25677e = new C2716j(this, surfaceTexture2, i10 != 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void b() {
            this.f25673a.getClass();
            RunnableC0999q runnableC0999q = this.f25673a;
            runnableC0999q.f1803a.removeCallbacks(runnableC0999q);
            try {
                SurfaceTexture surfaceTexture = runnableC0999q.f1808f;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    GLES20.glDeleteTextures(1, runnableC0999q.f1804b, 0);
                }
            } finally {
                EGLDisplay eGLDisplay = runnableC0999q.f1805c;
                if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                    EGLDisplay eGLDisplay2 = runnableC0999q.f1805c;
                    EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                    EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                }
                EGLSurface eGLSurface2 = runnableC0999q.f1807e;
                if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                    EGL14.eglDestroySurface(runnableC0999q.f1805c, runnableC0999q.f1807e);
                }
                EGLContext eGLContext = runnableC0999q.f1806d;
                if (eGLContext != null) {
                    EGL14.eglDestroyContext(runnableC0999q.f1805c, eGLContext);
                }
                EGL14.eglReleaseThread();
                EGLDisplay eGLDisplay3 = runnableC0999q.f1805c;
                if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                    EGL14.eglTerminate(runnableC0999q.f1805c);
                }
                runnableC0999q.f1805c = null;
                runnableC0999q.f1806d = null;
                runnableC0999q.f1807e = null;
                runnableC0999q.f1808f = null;
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i10 = message.what;
            try {
                if (i10 == 1) {
                    try {
                        a(message.arg1);
                        synchronized (this) {
                            notify();
                        }
                        return true;
                    } catch (C1000s.a e10) {
                        C1005x.e("Failed to initialize placeholder surface", e10);
                        this.f25676d = new IllegalStateException(e10);
                        synchronized (this) {
                            notify();
                        }
                    } catch (Error e11) {
                        C1005x.e("Failed to initialize placeholder surface", e11);
                        this.f25675c = e11;
                        synchronized (this) {
                            notify();
                        }
                    } catch (RuntimeException e12) {
                        C1005x.e("Failed to initialize placeholder surface", e12);
                        this.f25676d = e12;
                        synchronized (this) {
                            notify();
                        }
                    }
                } else if (i10 == 2) {
                    try {
                        b();
                        quit();
                        return true;
                    } catch (Throwable th2) {
                        try {
                            C1005x.e("Failed to release placeholder surface", th2);
                        } finally {
                            quit();
                        }
                    }
                }
                return true;
            } catch (Throwable th3) {
                synchronized (this) {
                    notify();
                    throw th3;
                }
            }
        }
    }

    public C2716j(a aVar, SurfaceTexture surfaceTexture, boolean z10) {
        super(surfaceTexture);
        this.f25671b = aVar;
        this.f25670a = z10;
    }

    public static synchronized boolean a() {
        int i10;
        try {
            if (!f25669e) {
                try {
                    if (C1000s.c("EGL_EXT_protected_content")) {
                        i10 = C1000s.c("EGL_KHR_surfaceless_context") ? 1 : 2;
                    } else {
                        i10 = 0;
                    }
                } catch (C1000s.a e10) {
                    C1005x.d("Failed to determine secure mode due to GL error: " + e10.getMessage());
                }
                f25668d = i10;
                f25669e = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f25668d != 0;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f25671b) {
            try {
                if (!this.f25672c) {
                    a aVar = this.f25671b;
                    aVar.f25674b.getClass();
                    aVar.f25674b.sendEmptyMessage(2);
                    this.f25672c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
