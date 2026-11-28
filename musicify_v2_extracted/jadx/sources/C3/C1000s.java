package C3;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.opengl.GLU;

/* JADX INFO: renamed from: C3.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1000s {

    /* JADX INFO: renamed from: C3.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Exception {
        public a(String str, Uf.E e10) {
            super(str);
            Uf.E.y(e10);
        }
    }

    public static void a() throws a {
        StringBuilder sb2 = new StringBuilder();
        Uf.E.a aVar = new Uf.E.a();
        boolean z10 = false;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z10) {
                sb2.append('\n');
            }
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            if (strGluErrorString == null) {
                strGluErrorString = "error code: 0x" + Integer.toHexString(iGlGetError);
            }
            sb2.append("glError: ");
            sb2.append(strGluErrorString);
            aVar.c(Integer.valueOf(iGlGetError));
            z10 = true;
        }
        if (z10) {
            throw new a(sb2.toString(), aVar.g());
        }
    }

    public static void b(String str, boolean z10) throws a {
        if (z10) {
            return;
        }
        Uf.E.b bVar = Uf.E.f22670b;
        throw new a(str, Uf.l0.f22820e);
    }

    public static boolean c(String str) throws a {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        b("No EGL display.", !eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY));
        b("Error in eglInitialize.", EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0));
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            String strEglQueryString = EGL14.eglQueryString(eGLDisplayEglGetDisplay, 12373);
            return strEglQueryString != null && strEglQueryString.contains(str);
        }
        throw new a("Error in getDefaultEglDisplay, error code: 0x" + Integer.toHexString(iEglGetError), Uf.E.E(Integer.valueOf(iEglGetError)));
    }
}
