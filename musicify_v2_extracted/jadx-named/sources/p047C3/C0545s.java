package p047C3;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.opengl.GLU;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: C3.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0545s {

    /* JADX INFO: renamed from: C3.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Exception {
        public a(String str, AbstractC6765E abstractC6765E) {
            super(str);
            AbstractC6765E.m9125y(abstractC6765E);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m1047a() throws a {
        StringBuilder sb2 = new StringBuilder();
        AbstractC6765E.a aVar = new AbstractC6765E.a();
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
            aVar.m9111c(Integer.valueOf(iGlGetError));
            z10 = true;
        }
        if (z10) {
            throw new a(sb2.toString(), aVar.m9128g());
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m1048b(String str, boolean z10) throws a {
        if (z10) {
            return;
        }
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        throw new a(str, C6809l0.f23112e);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m1049c(String str) throws a {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        m1048b("No EGL display.", !eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY));
        m1048b("Error in eglInitialize.", EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0));
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            String strEglQueryString = EGL14.eglQueryString(eGLDisplayEglGetDisplay, 12373);
            return strEglQueryString != null && strEglQueryString.contains(str);
        }
        throw new a("Error in getDefaultEglDisplay, error code: 0x" + Integer.toHexString(iEglGetError), AbstractC6765E.m9119E(Integer.valueOf(iEglGetError)));
    }
}
