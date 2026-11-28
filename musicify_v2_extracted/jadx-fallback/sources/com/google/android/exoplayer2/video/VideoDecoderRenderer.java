package com.google.android.exoplayer2.video;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class VideoDecoderRenderer implements android.opengl.GLSurfaceView.Renderer, com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer {
    private static final java.lang.String FRAGMENT_SHADER = "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n";
    private static final java.lang.String[] TEXTURE_UNIFORMS = null;
    private static final java.nio.FloatBuffer TEXTURE_VERTICES = null;
    private static final java.lang.String VERTEX_SHADER = "varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n";
    private static final float[] kColorConversion2020 = null;
    private static final float[] kColorConversion601 = null;
    private static final float[] kColorConversion709 = null;
    private int colorMatrixLocation;
    private final java.util.concurrent.atomic.AtomicReference<com.google.android.exoplayer2.video.VideoDecoderOutputBuffer> pendingOutputBufferReference;
    private int[] previousStrides;
    private int[] previousWidths;
    private int program;
    private com.google.android.exoplayer2.video.VideoDecoderOutputBuffer renderedOutputBuffer;
    private final android.opengl.GLSurfaceView surfaceView;
    private int[] texLocations;
    private java.nio.FloatBuffer[] textureCoords;
    private final int[] yuvTextures;

    static {
            r0 = 9
            float[] r1 = new float[r0]
            r1 = {x0032: FILL_ARRAY_DATA , data: [1066728948, 1066728948, 1066728948, 0, -1094142919, 1073813127, 1070352826, -1085267771, 0} // fill-array
            com.google.android.exoplayer2.video.VideoDecoderRenderer.kColorConversion601 = r1
            float[] r1 = new float[r0]
            r1 = {x0048: FILL_ARRAY_DATA , data: [1066728948, 1066728948, 1066728948, 0, -1101390676, 1074211586, 1072005382, -1089965392, 0} // fill-array
            com.google.android.exoplayer2.video.VideoDecoderRenderer.kColorConversion709 = r1
            float[] r0 = new float[r0]
            r0 = {x005e: FILL_ARRAY_DATA , data: [1066762502, 1066762502, 1066762502, 0, -1103068398, 1074362581, 1071082635, -1087968903, 0} // fill-array
            com.google.android.exoplayer2.video.VideoDecoderRenderer.kColorConversion2020 = r0
            java.lang.String r0 = "u_tex"
            java.lang.String r1 = "v_tex"
            java.lang.String r2 = "y_tex"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            com.google.android.exoplayer2.video.VideoDecoderRenderer.TEXTURE_UNIFORMS = r0
            r0 = 8
            float[] r0 = new float[r0]
            r0 = {x0074: FILL_ARRAY_DATA , data: [-1082130432, 1065353216, -1082130432, -1082130432, 1065353216, 1065353216, 1065353216, -1082130432} // fill-array
            java.nio.FloatBuffer r0 = com.google.android.exoplayer2.util.GlUtil.createBuffer(r0)
            com.google.android.exoplayer2.video.VideoDecoderRenderer.TEXTURE_VERTICES = r0
            return
    }

    public VideoDecoderRenderer(android.opengl.GLSurfaceView r5) {
            r4 = this;
            r4.<init>()
            r0 = 3
            int[] r1 = new int[r0]
            r4.yuvTextures = r1
            r4.surfaceView = r5
            java.util.concurrent.atomic.AtomicReference r5 = new java.util.concurrent.atomic.AtomicReference
            r5.<init>()
            r4.pendingOutputBufferReference = r5
            java.nio.FloatBuffer[] r5 = new java.nio.FloatBuffer[r0]
            r4.textureCoords = r5
            int[] r5 = new int[r0]
            r4.texLocations = r5
            int[] r5 = new int[r0]
            r4.previousWidths = r5
            int[] r5 = new int[r0]
            r4.previousStrides = r5
            r5 = 0
        L22:
            if (r5 >= r0) goto L30
            int[] r1 = r4.previousWidths
            int[] r2 = r4.previousStrides
            r3 = -1
            r2[r5] = r3
            r1[r5] = r3
            int r5 = r5 + 1
            goto L22
        L30:
            return
    }

    private void setupTextures() {
            r5 = this;
            int[] r0 = r5.yuvTextures
            r1 = 3
            r2 = 0
            android.opengl.GLES20.glGenTextures(r1, r0, r2)
        L7:
            if (r2 >= r1) goto L43
            int r0 = r5.program
            java.lang.String[] r3 = com.google.android.exoplayer2.video.VideoDecoderRenderer.TEXTURE_UNIFORMS
            r3 = r3[r2]
            int r0 = android.opengl.GLES20.glGetUniformLocation(r0, r3)
            android.opengl.GLES20.glUniform1i(r0, r2)
            r0 = 33984(0x84c0, float:4.7622E-41)
            int r0 = r0 + r2
            android.opengl.GLES20.glActiveTexture(r0)
            int[] r0 = r5.yuvTextures
            r0 = r0[r2]
            r3 = 3553(0xde1, float:4.979E-42)
            android.opengl.GLES20.glBindTexture(r3, r0)
            r0 = 10241(0x2801, float:1.435E-41)
            r4 = 1175979008(0x46180400, float:9729.0)
            android.opengl.GLES20.glTexParameterf(r3, r0, r4)
            r0 = 10240(0x2800, float:1.4349E-41)
            android.opengl.GLES20.glTexParameterf(r3, r0, r4)
            r0 = 10242(0x2802, float:1.4352E-41)
            r4 = 1191259904(0x47012f00, float:33071.0)
            android.opengl.GLES20.glTexParameterf(r3, r0, r4)
            r0 = 10243(0x2803, float:1.4354E-41)
            android.opengl.GLES20.glTexParameterf(r3, r0, r4)
            int r2 = r2 + 1
            goto L7
        L43:
            com.google.android.exoplayer2.util.GlUtil.checkGlError()
            return
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(javax.microedition.khronos.opengles.GL10 r22) {
            r21 = this;
            r0 = r21
            r1 = 5
            r2 = 4
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 2
            r5 = 0
            r6 = 3
            r7 = 0
            r8 = 1
            java.util.concurrent.atomic.AtomicReference<com.google.android.exoplayer2.video.VideoDecoderOutputBuffer> r9 = r0.pendingOutputBufferReference
            r10 = 0
            java.lang.Object r9 = r9.getAndSet(r10)
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r9 = (com.google.android.exoplayer2.video.VideoDecoderOutputBuffer) r9
            if (r9 != 0) goto L1b
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r10 = r0.renderedOutputBuffer
            if (r10 != 0) goto L1b
            return
        L1b:
            if (r9 == 0) goto L26
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r10 = r0.renderedOutputBuffer
            if (r10 == 0) goto L24
            r10.release()
        L24:
            r0.renderedOutputBuffer = r9
        L26:
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r9 = r0.renderedOutputBuffer
            float[] r10 = com.google.android.exoplayer2.video.VideoDecoderRenderer.kColorConversion709
            int r11 = r9.colorspace
            if (r11 == r8) goto L34
            if (r11 == r6) goto L31
            goto L36
        L31:
            float[] r10 = com.google.android.exoplayer2.video.VideoDecoderRenderer.kColorConversion2020
            goto L36
        L34:
            float[] r10 = com.google.android.exoplayer2.video.VideoDecoderRenderer.kColorConversion601
        L36:
            int r11 = r0.colorMatrixLocation
            android.opengl.GLES20.glUniformMatrix3fv(r11, r8, r5, r10, r5)
            r10 = r5
        L3c:
            if (r10 >= r6) goto L73
            int r11 = r9.height
            if (r10 != 0) goto L45
        L42:
            r16 = r11
            goto L48
        L45:
            int r11 = r11 + r8
            int r11 = r11 / r4
            goto L42
        L48:
            r11 = 33984(0x84c0, float:4.7622E-41)
            int r11 = r11 + r10
            android.opengl.GLES20.glActiveTexture(r11)
            int[] r11 = r0.yuvTextures
            r11 = r11[r10]
            r12 = 3553(0xde1, float:4.979E-42)
            android.opengl.GLES20.glBindTexture(r12, r11)
            r11 = 3317(0xcf5, float:4.648E-42)
            android.opengl.GLES20.glPixelStorei(r11, r8)
            int[] r11 = r9.yuvStrides
            r15 = r11[r10]
            java.nio.ByteBuffer[] r11 = r9.yuvPlanes
            r20 = r11[r10]
            r13 = 0
            r14 = 6409(0x1909, float:8.981E-42)
            r17 = 0
            r18 = 6409(0x1909, float:8.981E-42)
            r19 = 5121(0x1401, float:7.176E-42)
            android.opengl.GLES20.glTexImage2D(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            int r10 = r10 + r8
            goto L3c
        L73:
            int[] r10 = new int[r6]
            int r11 = r9.width
            r10[r5] = r11
            int r11 = r11 + r8
            int r11 = r11 / r4
            r10[r4] = r11
            r10[r8] = r11
            r11 = r5
        L80:
            if (r11 >= r6) goto Le9
            int[] r12 = r0.previousWidths
            r12 = r12[r11]
            r13 = r10[r11]
            if (r12 != r13) goto L94
            int[] r12 = r0.previousStrides
            r12 = r12[r11]
            int[] r13 = r9.yuvStrides
            r13 = r13[r11]
            if (r12 == r13) goto Le7
        L94:
            int[] r12 = r9.yuvStrides
            r12 = r12[r11]
            if (r12 == 0) goto L9c
            r12 = r8
            goto L9d
        L9c:
            r12 = r5
        L9d:
            com.google.android.exoplayer2.util.Assertions.checkState(r12)
            r12 = r10[r11]
            float r12 = (float) r12
            int[] r13 = r9.yuvStrides
            r13 = r13[r11]
            float r13 = (float) r13
            float r12 = r12 / r13
            java.nio.FloatBuffer[] r13 = r0.textureCoords
            r14 = 8
            float[] r14 = new float[r14]
            r14[r5] = r7
            r14[r8] = r7
            r14[r4] = r7
            r14[r6] = r3
            r14[r2] = r12
            r14[r1] = r7
            r15 = 6
            r14[r15] = r12
            r12 = 7
            r14[r12] = r3
            java.nio.FloatBuffer r12 = com.google.android.exoplayer2.util.GlUtil.createBuffer(r14)
            r13[r11] = r12
            int[] r12 = r0.texLocations
            r13 = r12[r11]
            java.nio.FloatBuffer[] r12 = r0.textureCoords
            r18 = r12[r11]
            r14 = 2
            r15 = 5126(0x1406, float:7.183E-42)
            r16 = 0
            r17 = 0
            android.opengl.GLES20.glVertexAttribPointer(r13, r14, r15, r16, r17, r18)
            int[] r12 = r0.previousWidths
            r13 = r10[r11]
            r12[r11] = r13
            int[] r12 = r0.previousStrides
            int[] r13 = r9.yuvStrides
            r13 = r13[r11]
            r12[r11] = r13
        Le7:
            int r11 = r11 + r8
            goto L80
        Le9:
            r0 = 16384(0x4000, float:2.2959E-41)
            android.opengl.GLES20.glClear(r0)
            android.opengl.GLES20.glDrawArrays(r1, r5, r2)
            com.google.android.exoplayer2.util.GlUtil.checkGlError()
            return
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(javax.microedition.khronos.opengles.GL10 r1, int r2, int r3) {
            r0 = this;
            r0 = 0
            android.opengl.GLES20.glViewport(r0, r0, r2, r3)
            return
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(javax.microedition.khronos.opengles.GL10 r7, javax.microedition.khronos.egl.EGLConfig r8) {
            r6 = this;
            java.lang.String r7 = "varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n"
            java.lang.String r8 = "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n"
            int r7 = com.google.android.exoplayer2.util.GlUtil.compileProgram(r7, r8)
            r6.program = r7
            android.opengl.GLES20.glUseProgram(r7)
            int r7 = r6.program
            java.lang.String r8 = "in_pos"
            int r0 = android.opengl.GLES20.glGetAttribLocation(r7, r8)
            android.opengl.GLES20.glEnableVertexAttribArray(r0)
            r4 = 0
            java.nio.FloatBuffer r5 = com.google.android.exoplayer2.video.VideoDecoderRenderer.TEXTURE_VERTICES
            r1 = 2
            r2 = 5126(0x1406, float:7.183E-42)
            r3 = 0
            android.opengl.GLES20.glVertexAttribPointer(r0, r1, r2, r3, r4, r5)
            int[] r7 = r6.texLocations
            int r8 = r6.program
            java.lang.String r0 = "in_tc_y"
            int r8 = android.opengl.GLES20.glGetAttribLocation(r8, r0)
            r0 = 0
            r7[r0] = r8
            int[] r7 = r6.texLocations
            r7 = r7[r0]
            android.opengl.GLES20.glEnableVertexAttribArray(r7)
            int[] r7 = r6.texLocations
            int r8 = r6.program
            java.lang.String r0 = "in_tc_u"
            int r8 = android.opengl.GLES20.glGetAttribLocation(r8, r0)
            r0 = 1
            r7[r0] = r8
            int[] r7 = r6.texLocations
            r7 = r7[r0]
            android.opengl.GLES20.glEnableVertexAttribArray(r7)
            int[] r7 = r6.texLocations
            int r8 = r6.program
            java.lang.String r0 = "in_tc_v"
            int r8 = android.opengl.GLES20.glGetAttribLocation(r8, r0)
            r0 = 2
            r7[r0] = r8
            int[] r7 = r6.texLocations
            r7 = r7[r0]
            android.opengl.GLES20.glEnableVertexAttribArray(r7)
            com.google.android.exoplayer2.util.GlUtil.checkGlError()
            int r7 = r6.program
            java.lang.String r8 = "mColorConversion"
            int r7 = android.opengl.GLES20.glGetUniformLocation(r7, r8)
            r6.colorMatrixLocation = r7
            com.google.android.exoplayer2.util.GlUtil.checkGlError()
            r6.setupTextures()
            com.google.android.exoplayer2.util.GlUtil.checkGlError()
            return
    }

    @Override // com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer
    public void setOutputBuffer(com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r2) {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<com.google.android.exoplayer2.video.VideoDecoderOutputBuffer> r0 = r1.pendingOutputBufferReference
            java.lang.Object r2 = r0.getAndSet(r2)
            com.google.android.exoplayer2.video.VideoDecoderOutputBuffer r2 = (com.google.android.exoplayer2.video.VideoDecoderOutputBuffer) r2
            if (r2 == 0) goto Ld
            r2.release()
        Ld:
            android.opengl.GLSurfaceView r1 = r1.surfaceView
            r1.requestRender()
            return
    }
}
