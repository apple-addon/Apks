package Y3;

import C3.C1000s;
import C3.C1005x;
import C3.r;
import android.opengl.GLES20;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float[] f26631i = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f26632j = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float[] f26633k = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f26635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f26636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f26640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f26641h;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final FloatBuffer f26643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final FloatBuffer f26644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f26645d;

        public a(e.b bVar) {
            float[] fArr = bVar.f26629c;
            this.f26642a = fArr.length / 3;
            this.f26643b = (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
            float[] fArr2 = bVar.f26630d;
            this.f26644c = (FloatBuffer) ByteBuffer.allocateDirect(fArr2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr2).flip();
            int i10 = bVar.f26628b;
            if (i10 == 1) {
                this.f26645d = 5;
            } else if (i10 != 2) {
                this.f26645d = 4;
            } else {
                this.f26645d = 6;
            }
        }
    }

    public static boolean b(e eVar) {
        e.b[] bVarArr = eVar.f26622a.f26626a;
        if (bVarArr.length == 1 && bVarArr[0].f26627a == 0) {
            e.b[] bVarArr2 = eVar.f26623b.f26626a;
            if (bVarArr2.length == 1 && bVarArr2[0].f26627a == 0) {
                return true;
            }
        }
        return false;
    }

    public final void a() {
        try {
            r rVar = new r();
            this.f26636c = rVar;
            this.f26637d = GLES20.glGetUniformLocation(rVar.f1809a, "uMvpMatrix");
            this.f26638e = GLES20.glGetUniformLocation(this.f26636c.f1809a, "uTexMatrix");
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f26636c.f1809a, "aPosition");
            GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
            C1000s.a();
            this.f26639f = iGlGetAttribLocation;
            int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f26636c.f1809a, "aTexCoords");
            GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
            C1000s.a();
            this.f26640g = iGlGetAttribLocation2;
            this.f26641h = GLES20.glGetUniformLocation(this.f26636c.f1809a, "uTexture");
        } catch (C1000s.a e10) {
            C1005x.e("Failed to initialize the program", e10);
        }
    }
}
