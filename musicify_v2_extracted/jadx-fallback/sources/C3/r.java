package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.r.a[] f1810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.r.b[] f1811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap f1812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.HashMap f1813e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    public r() throws C3.C1000s.a {
            r15 = this;
            r15.<init>()
            int r0 = android.opengl.GLES20.glCreateProgram()
            r15.f1809a = r0
            C3.C1000s.a()
            r1 = 35633(0x8b31, float:4.9932E-41)
            java.lang.String r2 = "uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n"
            a(r0, r1, r2)
            r1 = 35632(0x8b30, float:4.9931E-41)
            java.lang.String r2 = "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n"
            a(r0, r1, r2)
            android.opengl.GLES20.glLinkProgram(r0)
            r1 = 0
            int[] r2 = new int[]{r1}
            r3 = 35714(0x8b82, float:5.0046E-41)
            android.opengl.GLES20.glGetProgramiv(r0, r3, r2, r1)
            r2 = r2[r1]
            r3 = 1
            if (r2 != r3) goto L31
            r2 = r3
            goto L32
        L31:
            r2 = r1
        L32:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Unable to link shader program: \n"
            r4.<init>(r5)
            java.lang.String r5 = android.opengl.GLES20.glGetProgramInfoLog(r0)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            C3.C1000s.b(r4, r2)
            android.opengl.GLES20.glUseProgram(r0)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r15.f1812d = r2
            int[] r2 = new int[r3]
            r4 = 35721(0x8b89, float:5.0056E-41)
            android.opengl.GLES20.glGetProgramiv(r0, r4, r2, r1)
            r0 = r2[r1]
            C3.r$a[] r0 = new C3.r.a[r0]
            r15.f1810b = r0
            r5 = r1
        L60:
            r0 = r2[r1]
            if (r5 >= r0) goto La4
            int r4 = r15.f1809a
            int[] r0 = new int[r3]
            r6 = 35722(0x8b8a, float:5.0057E-41)
            android.opengl.GLES20.glGetProgramiv(r4, r6, r0, r1)
            r6 = r0[r1]
            byte[] r13 = new byte[r6]
            int[] r7 = new int[r3]
            int[] r9 = new int[r3]
            int[] r11 = new int[r3]
            r12 = 0
            r14 = 0
            r8 = 0
            r10 = 0
            android.opengl.GLES20.glGetActiveAttrib(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.String r0 = new java.lang.String
            r7 = r1
        L82:
            if (r7 >= r6) goto L8d
            r8 = r13[r7]
            if (r8 != 0) goto L8a
            r6 = r7
            goto L8d
        L8a:
            int r7 = r7 + 1
            goto L82
        L8d:
            r0.<init>(r13, r1, r6)
            android.opengl.GLES20.glGetAttribLocation(r4, r0)
            C3.r$a r4 = new C3.r$a
            r4.<init>()
            C3.r$a[] r6 = r15.f1810b
            r6[r5] = r4
            java.util.HashMap r6 = r15.f1812d
            r6.put(r0, r4)
            int r5 = r5 + 1
            goto L60
        La4:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r15.f1813e = r0
            int[] r0 = new int[r3]
            int r2 = r15.f1809a
            r4 = 35718(0x8b86, float:5.0052E-41)
            android.opengl.GLES20.glGetProgramiv(r2, r4, r0, r1)
            r2 = r0[r1]
            C3.r$b[] r2 = new C3.r.b[r2]
            r15.f1811c = r2
            r5 = r1
        Lbc:
            r2 = r0[r1]
            if (r5 >= r2) goto L100
            int r4 = r15.f1809a
            int[] r2 = new int[r3]
            r6 = 35719(0x8b87, float:5.0053E-41)
            android.opengl.GLES20.glGetProgramiv(r4, r6, r2, r1)
            int[] r11 = new int[r3]
            r6 = r2[r1]
            byte[] r13 = new byte[r6]
            int[] r7 = new int[r3]
            int[] r9 = new int[r3]
            r12 = 0
            r14 = 0
            r8 = 0
            r10 = 0
            android.opengl.GLES20.glGetActiveUniform(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.String r2 = new java.lang.String
            r7 = r1
        Lde:
            if (r7 >= r6) goto Le9
            r8 = r13[r7]
            if (r8 != 0) goto Le6
            r6 = r7
            goto Le9
        Le6:
            int r7 = r7 + 1
            goto Lde
        Le9:
            r2.<init>(r13, r1, r6)
            android.opengl.GLES20.glGetUniformLocation(r4, r2)
            C3.r$b r4 = new C3.r$b
            r4.<init>()
            C3.r$b[] r6 = r15.f1811c
            r6[r5] = r4
            java.util.HashMap r6 = r15.f1813e
            r6.put(r2, r4)
            int r5 = r5 + 1
            goto Lbc
        L100:
            C3.C1000s.a()
            return
    }

    public static void a(int r3, int r4, java.lang.String r5) throws C3.C1000s.a {
            int r4 = android.opengl.GLES20.glCreateShader(r4)
            android.opengl.GLES20.glShaderSource(r4, r5)
            android.opengl.GLES20.glCompileShader(r4)
            r0 = 0
            int[] r1 = new int[]{r0}
            r2 = 35713(0x8b81, float:5.0045E-41)
            android.opengl.GLES20.glGetShaderiv(r4, r2, r1, r0)
            r1 = r1[r0]
            r2 = 1
            if (r1 != r2) goto L1b
            r0 = r2
        L1b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = android.opengl.GLES20.glGetShaderInfoLog(r4)
            r1.append(r2)
            java.lang.String r2 = ", source: \n"
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            C3.C1000s.b(r5, r0)
            android.opengl.GLES20.glAttachShader(r3, r4)
            android.opengl.GLES20.glDeleteShader(r4)
            C3.C1000s.a()
            return
    }
}
