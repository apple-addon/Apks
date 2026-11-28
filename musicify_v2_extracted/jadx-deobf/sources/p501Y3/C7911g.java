package p501Y3;

import android.opengl.GLES20;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import p047C3.C0544r;
import p047C3.C0545s;
import p047C3.C0550x;

/* JADX INFO: renamed from: Y3.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7911g {

    /* JADX INFO: renamed from: i */
    public static final float[] f26989i = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: j */
    public static final float[] f26990j = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k */
    public static final float[] f26991k = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a */
    public int f26992a;

    /* JADX INFO: renamed from: b */
    public a f26993b;

    /* JADX INFO: renamed from: c */
    public C0544r f26994c;

    /* JADX INFO: renamed from: d */
    public int f26995d;

    /* JADX INFO: renamed from: e */
    public int f26996e;

    /* JADX INFO: renamed from: f */
    public int f26997f;

    /* JADX INFO: renamed from: g */
    public int f26998g;

    /* JADX INFO: renamed from: h */
    public int f26999h;

    /* JADX INFO: renamed from: Y3.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f27000a;

        /* JADX INFO: renamed from: b */
        public final FloatBuffer f27001b;

        /* JADX INFO: renamed from: c */
        public final FloatBuffer f27002c;

        /* JADX INFO: renamed from: d */
        public final int f27003d;

        public a(C7909e.b bVar) {
            float[] fArr = bVar.f26987c;
            this.f27000a = fArr.length / 3;
            this.f27001b = (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
            float[] fArr2 = bVar.f26988d;
            this.f27002c = (FloatBuffer) ByteBuffer.allocateDirect(fArr2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr2).flip();
            int i10 = bVar.f26986b;
            if (i10 == 1) {
                this.f27003d = 5;
            } else if (i10 != 2) {
                this.f27003d = 4;
            } else {
                this.f27003d = 6;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m10373b(C7909e c7909e) {
        C7909e.b[] bVarArr = c7909e.f26980a.f26984a;
        if (bVarArr.length == 1 && bVarArr[0].f26985a == 0) {
            C7909e.b[] bVarArr2 = c7909e.f26981b.f26984a;
            if (bVarArr2.length == 1 && bVarArr2[0].f26985a == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m10374a() {
        try {
            C0544r c0544r = new C0544r();
            this.f26994c = c0544r;
            this.f26995d = GLES20.glGetUniformLocation(c0544r.f1803a, "uMvpMatrix");
            this.f26996e = GLES20.glGetUniformLocation(this.f26994c.f1803a, "uTexMatrix");
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f26994c.f1803a, "aPosition");
            GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
            C0545s.m1047a();
            this.f26997f = iGlGetAttribLocation;
            int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f26994c.f1803a, "aTexCoords");
            GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
            C0545s.m1047a();
            this.f26998g = iGlGetAttribLocation2;
            this.f26999h = GLES20.glGetUniformLocation(this.f26994c.f1803a, "uTexture");
        } catch (C0545s.a e10) {
            C0550x.m1060e("Failed to initialize the program", e10);
        }
    }
}
