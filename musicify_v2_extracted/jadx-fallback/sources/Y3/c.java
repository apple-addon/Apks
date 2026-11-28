package Y3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f26611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f26612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.T<float[]> f26613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f26614d;

    public c() {
            r2 = this;
            r2.<init>()
            r0 = 16
            float[] r1 = new float[r0]
            r2.f26611a = r1
            float[] r0 = new float[r0]
            r2.f26612b = r0
            C3.T r0 = new C3.T
            r0.<init>()
            r2.f26613c = r0
            return
    }

    public static void a(float[] r6, float[] r7) {
            r0 = 0
            android.opengl.Matrix.setIdentityM(r6, r0)
            r1 = 10
            r2 = r7[r1]
            float r2 = r2 * r2
            r3 = 8
            r4 = r7[r3]
            float r4 = r4 * r4
            float r4 = r4 + r2
            double r4 = (double) r4
            double r4 = java.lang.Math.sqrt(r4)
            float r2 = (float) r4
            r4 = r7[r1]
            float r4 = r4 / r2
            r6[r0] = r4
            r7 = r7[r3]
            float r0 = r7 / r2
            r5 = 2
            r6[r5] = r0
            float r7 = -r7
            float r7 = r7 / r2
            r6[r3] = r7
            r6[r1] = r4
            return
    }
}
