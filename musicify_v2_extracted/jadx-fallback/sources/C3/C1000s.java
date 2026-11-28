package C3;

/* JADX INFO: renamed from: C3.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1000s {

    /* JADX INFO: renamed from: C3.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.lang.Exception {
        public a(java.lang.String r1, Uf.E r2) {
                r0 = this;
                r0.<init>(r1)
                Uf.E.y(r2)
                return
        }
    }

    public static void a() throws C3.C1000s.a {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            Uf.E$a r1 = new Uf.E$a
            r1.<init>()
            r2 = 0
        Lb:
            int r3 = android.opengl.GLES20.glGetError()
            if (r3 == 0) goto L41
            if (r2 == 0) goto L18
            r2 = 10
            r0.append(r2)
        L18:
            java.lang.String r2 = android.opengl.GLU.gluErrorString(r3)
            if (r2 != 0) goto L30
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "error code: 0x"
            r2.<init>(r4)
            java.lang.String r4 = java.lang.Integer.toHexString(r3)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
        L30:
            java.lang.String r4 = "glError: "
            r0.append(r4)
            r0.append(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r1.c(r2)
            r2 = 1
            goto Lb
        L41:
            if (r2 != 0) goto L44
            return
        L44:
            C3.s$a r2 = new C3.s$a
            java.lang.String r0 = r0.toString()
            Uf.l0 r1 = r1.g()
            r2.<init>(r0, r1)
            throw r2
    }

    public static void b(java.lang.String r1, boolean r2) throws C3.C1000s.a {
            if (r2 == 0) goto L3
            return
        L3:
            C3.s$a r2 = new C3.s$a
            Uf.E$b r0 = Uf.E.f22670b
            Uf.l0 r0 = Uf.l0.f22820e
            r2.<init>(r1, r0)
            throw r2
    }

    public static boolean c(java.lang.String r5) throws C3.C1000s.a {
            r0 = 0
            android.opengl.EGLDisplay r1 = android.opengl.EGL14.eglGetDisplay(r0)
            android.opengl.EGLDisplay r2 = android.opengl.EGL14.EGL_NO_DISPLAY
            boolean r2 = r1.equals(r2)
            r3 = 1
            r2 = r2 ^ r3
            java.lang.String r4 = "No EGL display."
            b(r4, r2)
            int[] r2 = new int[r3]
            int[] r4 = new int[r3]
            boolean r2 = android.opengl.EGL14.eglInitialize(r1, r2, r0, r4, r0)
            java.lang.String r4 = "Error in eglInitialize."
            b(r4, r2)
            int r2 = android.opengl.EGL14.eglGetError()
            r4 = 12288(0x3000, float:1.7219E-41)
            if (r2 != r4) goto L37
            r2 = 12373(0x3055, float:1.7338E-41)
            java.lang.String r1 = android.opengl.EGL14.eglQueryString(r1, r2)
            if (r1 == 0) goto L36
            boolean r5 = r1.contains(r5)
            if (r5 == 0) goto L36
            return r3
        L36:
            return r0
        L37:
            C3.s$a r5 = new C3.s$a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Error in getDefaultEglDisplay, error code: 0x"
            r0.<init>(r1)
            java.lang.String r1 = java.lang.Integer.toHexString(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            Uf.l0 r1 = Uf.E.E(r1)
            r5.<init>(r0, r1)
            throw r5
    }
}
