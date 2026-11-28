package p047C3;

import android.opengl.GLES20;
import java.util.HashMap;

/* JADX INFO: renamed from: C3.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0544r {

    /* JADX INFO: renamed from: a */
    public final int f1803a;

    /* JADX INFO: renamed from: b */
    public final a[] f1804b;

    /* JADX INFO: renamed from: c */
    public final b[] f1805c;

    /* JADX INFO: renamed from: d */
    public final HashMap f1806d;

    /* JADX INFO: renamed from: e */
    public final HashMap f1807e;

    /* JADX INFO: renamed from: C3.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: renamed from: C3.r$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    public C0544r() throws C0545s.a {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f1803a = iGlCreateProgram;
        C0545s.m1047a();
        m1046a(iGlCreateProgram, 35633, "uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n");
        m1046a(iGlCreateProgram, 35632, "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        C0545s.m1048b("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram), iArr[0] == 1);
        GLES20.glUseProgram(iGlCreateProgram);
        this.f1806d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f1804b = new a[iArr2[0]];
        for (int i10 = 0; i10 < iArr2[0]; i10++) {
            int i11 = this.f1803a;
            int[] iArr3 = new int[1];
            GLES20.glGetProgramiv(i11, 35722, iArr3, 0);
            int i12 = iArr3[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveAttrib(i11, i10, i12, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            for (int i13 = 0; i13 < i12; i13++) {
                if (bArr[i13] == 0) {
                    i12 = i13;
                    break;
                }
            }
            String str = new String(bArr, 0, i12);
            GLES20.glGetAttribLocation(i11, str);
            a aVar = new a();
            this.f1804b[i10] = aVar;
            this.f1806d.put(str, aVar);
        }
        this.f1807e = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.f1803a, 35718, iArr4, 0);
        this.f1805c = new b[iArr4[0]];
        for (int i14 = 0; i14 < iArr4[0]; i14++) {
            int i15 = this.f1803a;
            int[] iArr5 = new int[1];
            GLES20.glGetProgramiv(i15, 35719, iArr5, 0);
            int i16 = iArr5[0];
            byte[] bArr2 = new byte[i16];
            GLES20.glGetActiveUniform(i15, i14, i16, new int[1], 0, new int[1], 0, new int[1], 0, bArr2, 0);
            for (int i17 = 0; i17 < i16; i17++) {
                if (bArr2[i17] == 0) {
                    i16 = i17;
                    break;
                }
            }
            String str2 = new String(bArr2, 0, i16);
            GLES20.glGetUniformLocation(i15, str2);
            b bVar = new b();
            this.f1805c[i14] = bVar;
            this.f1807e.put(str2, bVar);
        }
        C0545s.m1047a();
    }

    /* JADX INFO: renamed from: a */
    public static void m1046a(int i10, int i11, String str) throws C0545s.a {
        int iGlCreateShader = GLES20.glCreateShader(i11);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        C0545s.m1048b(GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str, iArr[0] == 1);
        GLES20.glAttachShader(i10, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        C0545s.m1047a();
    }
}
