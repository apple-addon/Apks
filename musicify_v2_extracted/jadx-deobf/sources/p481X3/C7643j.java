package p481X3;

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
import p047C3.C0519d0;
import p047C3.C0545s;
import p047C3.C0550x;
import p047C3.RunnableC0543q;

/* JADX INFO: renamed from: X3.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7643j extends Surface {

    /* JADX INFO: renamed from: d */
    public static int f26013d;

    /* JADX INFO: renamed from: e */
    public static boolean f26014e;

    /* JADX INFO: renamed from: a */
    public final boolean f26015a;

    /* JADX INFO: renamed from: b */
    public final a f26016b;

    /* JADX INFO: renamed from: c */
    public boolean f26017c;

    /* JADX INFO: renamed from: X3.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: a */
        public RunnableC0543q f26018a;

        /* JADX INFO: renamed from: b */
        public Handler f26019b;

        /* JADX INFO: renamed from: c */
        public Error f26020c;

        /* JADX INFO: renamed from: d */
        public RuntimeException f26021d;

        /* JADX INFO: renamed from: e */
        public C7643j f26022e;

        /* JADX INFO: renamed from: a */
        public final void m10164a(int i10) throws C0545s.a {
            EGLSurface eGLSurfaceEglCreatePbufferSurface;
            this.f26018a.getClass();
            RunnableC0543q runnableC0543q = this.f26018a;
            runnableC0543q.getClass();
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            C0545s.m1048b("eglGetDisplay failed", eGLDisplayEglGetDisplay != null);
            int[] iArr = new int[2];
            C0545s.m1048b("eglInitialize failed", EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1));
            runnableC0543q.f1799c = eGLDisplayEglGetDisplay;
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            int[] iArr2 = new int[1];
            boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, RunnableC0543q.f1796g, 0, eGLConfigArr, 0, 1, iArr2, 0);
            boolean z10 = zEglChooseConfig && iArr2[0] > 0 && eGLConfigArr[0] != null;
            Object[] objArr = {Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr2[0]), eGLConfigArr[0]};
            int i11 = C0519d0.f1713a;
            C0545s.m1048b(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr), z10);
            EGLConfig eGLConfig = eGLConfigArr[0];
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(runnableC0543q.f1799c, eGLConfig, EGL14.EGL_NO_CONTEXT, i10 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
            C0545s.m1048b("eglCreateContext failed", eGLContextEglCreateContext != null);
            runnableC0543q.f1800d = eGLContextEglCreateContext;
            EGLDisplay eGLDisplay = runnableC0543q.f1799c;
            if (i10 == 1) {
                eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
            } else {
                eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i10 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
                C0545s.m1048b("eglCreatePbufferSurface failed", eGLSurfaceEglCreatePbufferSurface != null);
            }
            C0545s.m1048b("eglMakeCurrent failed", EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext));
            runnableC0543q.f1801e = eGLSurfaceEglCreatePbufferSurface;
            int[] iArr3 = runnableC0543q.f1798b;
            GLES20.glGenTextures(1, iArr3, 0);
            C0545s.m1047a();
            SurfaceTexture surfaceTexture = new SurfaceTexture(iArr3[0]);
            runnableC0543q.f1802f = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(runnableC0543q);
            SurfaceTexture surfaceTexture2 = this.f26018a.f1802f;
            surfaceTexture2.getClass();
            this.f26022e = new C7643j(this, surfaceTexture2, i10 != 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public final void m10165b() {
            this.f26018a.getClass();
            RunnableC0543q runnableC0543q = this.f26018a;
            runnableC0543q.f1797a.removeCallbacks(runnableC0543q);
            try {
                SurfaceTexture surfaceTexture = runnableC0543q.f1802f;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    GLES20.glDeleteTextures(1, runnableC0543q.f1798b, 0);
                }
            } finally {
                EGLDisplay eGLDisplay = runnableC0543q.f1799c;
                if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                    EGLDisplay eGLDisplay2 = runnableC0543q.f1799c;
                    EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                    EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                }
                EGLSurface eGLSurface2 = runnableC0543q.f1801e;
                if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                    EGL14.eglDestroySurface(runnableC0543q.f1799c, runnableC0543q.f1801e);
                }
                EGLContext eGLContext = runnableC0543q.f1800d;
                if (eGLContext != null) {
                    EGL14.eglDestroyContext(runnableC0543q.f1799c, eGLContext);
                }
                EGL14.eglReleaseThread();
                EGLDisplay eGLDisplay3 = runnableC0543q.f1799c;
                if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                    EGL14.eglTerminate(runnableC0543q.f1799c);
                }
                runnableC0543q.f1799c = null;
                runnableC0543q.f1800d = null;
                runnableC0543q.f1801e = null;
                runnableC0543q.f1802f = null;
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i10 = message.what;
            try {
                if (i10 == 1) {
                    try {
                        m10164a(message.arg1);
                        synchronized (this) {
                            notify();
                        }
                        return true;
                    } catch (C0545s.a e10) {
                        C0550x.m1060e("Failed to initialize placeholder surface", e10);
                        this.f26021d = new IllegalStateException(e10);
                        synchronized (this) {
                            notify();
                        }
                    } catch (Error e11) {
                        C0550x.m1060e("Failed to initialize placeholder surface", e11);
                        this.f26020c = e11;
                        synchronized (this) {
                            notify();
                        }
                    } catch (RuntimeException e12) {
                        C0550x.m1060e("Failed to initialize placeholder surface", e12);
                        this.f26021d = e12;
                        synchronized (this) {
                            notify();
                        }
                    }
                } else if (i10 == 2) {
                    try {
                        m10165b();
                        quit();
                        return true;
                    } catch (Throwable th2) {
                        try {
                            C0550x.m1060e("Failed to release placeholder surface", th2);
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

    public C7643j(a aVar, SurfaceTexture surfaceTexture, boolean z10) {
        super(surfaceTexture);
        this.f26016b = aVar;
        this.f26015a = z10;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized boolean m10163a() {
        int i10;
        try {
            if (!f26014e) {
                try {
                    if (C0545s.m1049c("EGL_EXT_protected_content")) {
                        i10 = C0545s.m1049c("EGL_KHR_surfaceless_context") ? 1 : 2;
                    } else {
                        i10 = 0;
                    }
                } catch (C0545s.a e10) {
                    C0550x.m1059d("Failed to determine secure mode due to GL error: " + e10.getMessage());
                }
                f26013d = i10;
                f26014e = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f26013d != 0;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f26016b) {
            try {
                if (!this.f26017c) {
                    a aVar = this.f26016b;
                    aVar.f26019b.getClass();
                    aVar.f26019b.sendEmptyMessage(2);
                    this.f26017c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
