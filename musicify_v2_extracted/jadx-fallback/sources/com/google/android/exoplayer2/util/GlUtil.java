package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class GlUtil {
    private static final java.lang.String EXTENSION_PROTECTED_CONTENT = "EGL_EXT_protected_content";
    private static final java.lang.String EXTENSION_SURFACELESS_CONTEXT = "EGL_KHR_surfaceless_context";
    private static final java.lang.String TAG = "GlUtil";

    /* JADX INFO: compiled from: MusicApp */
    public static final class Attribute {
        private java.nio.Buffer buffer;
        private final int index;
        private final int location;
        public final java.lang.String name;
        private int size;

        public Attribute(int r13, int r14) {
                r12 = this;
                r12.<init>()
                r1 = 1
                int[] r2 = new int[r1]
                r3 = 35722(0x8b8a, float:5.0057E-41)
                r11 = 0
                android.opengl.GLES20.glGetProgramiv(r13, r3, r2, r11)
                int[] r7 = new int[r1]
                int[] r5 = new int[r1]
                r2 = r2[r11]
                byte[] r9 = new byte[r2]
                int[] r3 = new int[r1]
                r8 = 0
                r10 = 0
                r4 = 0
                r6 = 0
                r0 = r13
                r1 = r14
                android.opengl.GLES20.glGetActiveAttrib(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                java.lang.String r1 = new java.lang.String
                int r2 = com.google.android.exoplayer2.util.GlUtil.access$000(r9)
                r1.<init>(r9, r11, r2)
                r12.name = r1
                int r0 = android.opengl.GLES20.glGetAttribLocation(r13, r1)
                r12.location = r0
                r12.index = r14
                return
        }

        public void bind() {
                r7 = this;
                java.nio.Buffer r0 = r7.buffer
                java.lang.String r1 = "call setBuffer before bind"
                java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0, r1)
                r6 = r0
                java.nio.Buffer r6 = (java.nio.Buffer) r6
                r0 = 34962(0x8892, float:4.8992E-41)
                r1 = 0
                android.opengl.GLES20.glBindBuffer(r0, r1)
                int r1 = r7.location
                int r2 = r7.size
                r4 = 0
                r5 = 0
                r3 = 5126(0x1406, float:7.183E-42)
                android.opengl.GLES20.glVertexAttribPointer(r1, r2, r3, r4, r5, r6)
                int r7 = r7.index
                android.opengl.GLES20.glEnableVertexAttribArray(r7)
                com.google.android.exoplayer2.util.GlUtil.checkGlError()
                return
        }

        public void setBuffer(float[] r1, int r2) {
                r0 = this;
                java.nio.FloatBuffer r1 = com.google.android.exoplayer2.util.GlUtil.createBuffer(r1)
                r0.buffer = r1
                r0.size = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Uniform {
        private final int location;
        public final java.lang.String name;
        private int texId;
        private final int type;
        private int unit;
        private final float[] value;

        public Uniform(int r14, int r15) {
                r13 = this;
                r13.<init>()
                r11 = 1
                int[] r1 = new int[r11]
                r2 = 35719(0x8b87, float:5.0053E-41)
                r12 = 0
                android.opengl.GLES20.glGetProgramiv(r14, r2, r1, r12)
                int[] r7 = new int[r11]
                int[] r5 = new int[r11]
                r2 = r1[r12]
                byte[] r9 = new byte[r2]
                int[] r3 = new int[r11]
                r8 = 0
                r10 = 0
                r4 = 0
                r6 = 0
                r0 = r14
                r1 = r15
                android.opengl.GLES20.glGetActiveUniform(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                java.lang.String r1 = new java.lang.String
                int r2 = com.google.android.exoplayer2.util.GlUtil.access$000(r9)
                r1.<init>(r9, r12, r2)
                r13.name = r1
                int r0 = android.opengl.GLES20.glGetUniformLocation(r14, r1)
                r13.location = r0
                r0 = r7[r12]
                r13.type = r0
                float[] r0 = new float[r11]
                r13.value = r0
                return
        }

        public void bind() {
                r3 = this;
                int r0 = r3.type
                r1 = 5126(0x1406, float:7.183E-42)
                if (r0 != r1) goto L13
                int r0 = r3.location
                float[] r3 = r3.value
                r1 = 0
                r2 = 1
                android.opengl.GLES20.glUniform1fv(r0, r2, r3, r1)
                com.google.android.exoplayer2.util.GlUtil.checkGlError()
                return
            L13:
                int r0 = r3.texId
                if (r0 == 0) goto L76
                r0 = 33984(0x84c0, float:4.7622E-41)
                int r1 = r3.unit
                int r1 = r1 + r0
                android.opengl.GLES20.glActiveTexture(r1)
                int r0 = r3.type
                r1 = 36198(0x8d66, float:5.0724E-41)
                r2 = 3553(0xde1, float:4.979E-42)
                if (r0 != r1) goto L32
                r0 = 36197(0x8d65, float:5.0723E-41)
                int r1 = r3.texId
                android.opengl.GLES20.glBindTexture(r0, r1)
                goto L3c
            L32:
                r1 = 35678(0x8b5e, float:4.9996E-41)
                if (r0 != r1) goto L60
                int r0 = r3.texId
                android.opengl.GLES20.glBindTexture(r2, r0)
            L3c:
                int r0 = r3.location
                int r3 = r3.unit
                android.opengl.GLES20.glUniform1i(r0, r3)
                r3 = 10240(0x2800, float:1.4349E-41)
                r0 = 9729(0x2601, float:1.3633E-41)
                android.opengl.GLES20.glTexParameteri(r2, r3, r0)
                r3 = 10241(0x2801, float:1.435E-41)
                android.opengl.GLES20.glTexParameteri(r2, r3, r0)
                r3 = 10242(0x2802, float:1.4352E-41)
                r0 = 33071(0x812f, float:4.6342E-41)
                android.opengl.GLES20.glTexParameteri(r2, r3, r0)
                r3 = 10243(0x2803, float:1.4354E-41)
                android.opengl.GLES20.glTexParameteri(r2, r3, r0)
                com.google.android.exoplayer2.util.GlUtil.checkGlError()
                return
            L60:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "unexpected uniform type: "
                r1.<init>(r2)
                int r3 = r3.type
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                r0.<init>(r3)
                throw r0
            L76:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r0 = "call setSamplerTexId before bind"
                r3.<init>(r0)
                throw r3
        }

        public void setFloat(float r2) {
                r1 = this;
                float[] r1 = r1.value
                r0 = 0
                r1[r0] = r2
                return
        }

        public void setSamplerTexId(int r1, int r2) {
                r0 = this;
                r0.texId = r1
                r0.unit = r2
                return
        }
    }

    private GlUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ int access$000(byte[] r0) {
            int r0 = strlen(r0)
            return r0
    }

    private static void addShader(int r3, java.lang.String r4, int r5) {
            int r3 = android.opengl.GLES20.glCreateShader(r3)
            android.opengl.GLES20.glShaderSource(r3, r4)
            android.opengl.GLES20.glCompileShader(r3)
            r0 = 0
            int[] r1 = new int[]{r0}
            r2 = 35713(0x8b81, float:5.0045E-41)
            android.opengl.GLES20.glGetShaderiv(r3, r2, r1, r0)
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L35
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = android.opengl.GLES20.glGetShaderInfoLog(r3)
            r0.append(r1)
            java.lang.String r1 = ", source: "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            throwGlError(r4)
        L35:
            android.opengl.GLES20.glAttachShader(r5, r3)
            android.opengl.GLES20.glDeleteShader(r3)
            checkGlError()
            return
    }

    public static void checkGlError() {
        L0:
            int r0 = android.opengl.GLES20.glGetError()
            if (r0 == 0) goto L1e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "glError "
            r1.<init>(r2)
            java.lang.String r0 = android.opengl.GLU.gluErrorString(r0)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "GlUtil"
            com.google.android.exoplayer2.util.Log.e(r1, r0)
            goto L0
        L1e:
            return
    }

    public static int compileProgram(java.lang.String r2, java.lang.String r3) {
            int r0 = android.opengl.GLES20.glCreateProgram()
            checkGlError()
            r1 = 35633(0x8b31, float:4.9932E-41)
            addShader(r1, r2, r0)
            r2 = 35632(0x8b30, float:4.9931E-41)
            addShader(r2, r3, r0)
            android.opengl.GLES20.glLinkProgram(r0)
            r2 = 0
            int[] r3 = new int[]{r2}
            r1 = 35714(0x8b82, float:5.0046E-41)
            android.opengl.GLES20.glGetProgramiv(r0, r1, r3, r2)
            r2 = r3[r2]
            r3 = 1
            if (r2 == r3) goto L3b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unable to link shader program: \n"
            r2.<init>(r3)
            java.lang.String r3 = android.opengl.GLES20.glGetProgramInfoLog(r0)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            throwGlError(r2)
        L3b:
            checkGlError()
            return r0
    }

    public static int compileProgram(java.lang.String[] r1, java.lang.String[] r2) {
            java.lang.String r0 = "\n"
            java.lang.String r1 = android.text.TextUtils.join(r0, r1)
            java.lang.String r2 = android.text.TextUtils.join(r0, r2)
            int r1 = compileProgram(r1, r2)
            return r1
    }

    public static java.nio.FloatBuffer createBuffer(int r1) {
            int r1 = r1 * 4
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocateDirect(r1)
            java.nio.ByteOrder r0 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r1 = r1.order(r0)
            java.nio.FloatBuffer r1 = r1.asFloatBuffer()
            return r1
    }

    public static java.nio.FloatBuffer createBuffer(float[] r1) {
            int r0 = r1.length
            java.nio.FloatBuffer r0 = createBuffer(r0)
            java.nio.FloatBuffer r1 = r0.put(r1)
            java.nio.Buffer r1 = r1.flip()
            java.nio.FloatBuffer r1 = (java.nio.FloatBuffer) r1
            return r1
    }

    public static int createExternalTexture() {
            r0 = 1
            int[] r1 = new int[r0]
            java.nio.IntBuffer r2 = java.nio.IntBuffer.wrap(r1)
            android.opengl.GLES20.glGenTextures(r0, r2)
            r0 = 0
            r2 = r1[r0]
            r3 = 36197(0x8d65, float:5.0723E-41)
            android.opengl.GLES20.glBindTexture(r3, r2)
            r2 = 10241(0x2801, float:1.435E-41)
            r4 = 9729(0x2601, float:1.3633E-41)
            android.opengl.GLES20.glTexParameteri(r3, r2, r4)
            r2 = 10240(0x2800, float:1.4349E-41)
            android.opengl.GLES20.glTexParameteri(r3, r2, r4)
            r2 = 10242(0x2802, float:1.4352E-41)
            r4 = 33071(0x812f, float:4.6342E-41)
            android.opengl.GLES20.glTexParameteri(r3, r2, r4)
            r2 = 10243(0x2803, float:1.4354E-41)
            android.opengl.GLES20.glTexParameteri(r3, r2, r4)
            checkGlError()
            r0 = r1[r0]
            return r0
    }

    public static com.google.android.exoplayer2.util.GlUtil.Attribute[] getAttributes(int r5) {
            r0 = 1
            int[] r0 = new int[r0]
            r1 = 35721(0x8b89, float:5.0056E-41)
            r2 = 0
            android.opengl.GLES20.glGetProgramiv(r5, r1, r0, r2)
            r1 = r0[r2]
            r3 = 2
            if (r1 != r3) goto L21
            com.google.android.exoplayer2.util.GlUtil$Attribute[] r1 = new com.google.android.exoplayer2.util.GlUtil.Attribute[r1]
            r3 = r2
        L12:
            r4 = r0[r2]
            if (r3 >= r4) goto L20
            com.google.android.exoplayer2.util.GlUtil$Attribute r4 = new com.google.android.exoplayer2.util.GlUtil$Attribute
            r4.<init>(r5, r3)
            r1[r3] = r4
            int r3 = r3 + 1
            goto L12
        L20:
            return r1
        L21:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "expected two attributes"
            r5.<init>(r0)
            throw r5
    }

    public static com.google.android.exoplayer2.util.GlUtil.Uniform[] getUniforms(int r5) {
            r0 = 1
            int[] r0 = new int[r0]
            r1 = 35718(0x8b86, float:5.0052E-41)
            r2 = 0
            android.opengl.GLES20.glGetProgramiv(r5, r1, r0, r2)
            r1 = r0[r2]
            com.google.android.exoplayer2.util.GlUtil$Uniform[] r1 = new com.google.android.exoplayer2.util.GlUtil.Uniform[r1]
            r3 = r2
        Lf:
            r4 = r0[r2]
            if (r3 >= r4) goto L1d
            com.google.android.exoplayer2.util.GlUtil$Uniform r4 = new com.google.android.exoplayer2.util.GlUtil$Uniform
            r4.<init>(r5, r3)
            r1[r3] = r4
            int r3 = r3 + 1
            goto Lf
        L1d:
            return r1
    }

    @android.annotation.TargetApi(24)
    public static boolean isProtectedContentExtensionSupported(android.content.Context r5) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 24
            r2 = 0
            if (r0 >= r1) goto L8
            return r2
        L8:
            r1 = 26
            if (r0 >= r1) goto L21
            java.lang.String r3 = "samsung"
            java.lang.String r4 = com.google.android.exoplayer2.util.Util.MANUFACTURER
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L20
            java.lang.String r3 = "XT1650"
            java.lang.String r4 = com.google.android.exoplayer2.util.Util.MODEL
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L21
        L20:
            return r2
        L21:
            if (r0 >= r1) goto L30
            android.content.pm.PackageManager r5 = r5.getPackageManager()
            java.lang.String r0 = "android.hardware.vr.high_performance"
            boolean r5 = r5.hasSystemFeature(r0)
            if (r5 != 0) goto L30
            return r2
        L30:
            android.opengl.EGLDisplay r5 = android.opengl.EGL14.eglGetDisplay(r2)
            r0 = 12373(0x3055, float:1.7338E-41)
            java.lang.String r5 = android.opengl.EGL14.eglQueryString(r5, r0)
            if (r5 == 0) goto L46
            java.lang.String r0 = "EGL_EXT_protected_content"
            boolean r5 = r5.contains(r0)
            if (r5 == 0) goto L46
            r5 = 1
            return r5
        L46:
            return r2
    }

    @android.annotation.TargetApi(17)
    public static boolean isSurfacelessContextExtensionSupported() {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 17
            r2 = 0
            if (r0 >= r1) goto L8
            return r2
        L8:
            android.opengl.EGLDisplay r0 = android.opengl.EGL14.eglGetDisplay(r2)
            r1 = 12373(0x3055, float:1.7338E-41)
            java.lang.String r0 = android.opengl.EGL14.eglQueryString(r0, r1)
            if (r0 == 0) goto L1e
            java.lang.String r1 = "EGL_KHR_surfaceless_context"
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L1e
            r0 = 1
            return r0
        L1e:
            return r2
    }

    private static int strlen(byte[] r2) {
            r0 = 0
        L1:
            int r1 = r2.length
            if (r0 >= r1) goto Lc
            r1 = r2[r0]
            if (r1 != 0) goto L9
            return r0
        L9:
            int r0 = r0 + 1
            goto L1
        Lc:
            int r2 = r2.length
            return r2
    }

    private static void throwGlError(java.lang.String r1) {
            java.lang.String r0 = "GlUtil"
            com.google.android.exoplayer2.util.Log.e(r0, r1)
            return
    }
}
