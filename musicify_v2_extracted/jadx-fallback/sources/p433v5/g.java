package p433v5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements android.animation.TypeEvaluator<float[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f77307a;

    @Override // android.animation.TypeEvaluator
    public final float[] evaluate(float r4, float[] r5, float[] r6) {
            r3 = this;
            float[] r5 = (float[]) r5
            float[] r6 = (float[]) r6
            float[] r3 = r3.f77307a
            if (r3 != 0) goto Lb
            int r3 = r5.length
            float[] r3 = new float[r3]
        Lb:
            r0 = 0
        Lc:
            int r1 = r3.length
            if (r0 >= r1) goto L1c
            r1 = r5[r0]
            r2 = r6[r0]
            float r1 = I6.P.a(r2, r1, r4, r1)
            r3[r0] = r1
            int r0 = r0 + 1
            goto Lc
        L1c:
            return r3
    }
}
