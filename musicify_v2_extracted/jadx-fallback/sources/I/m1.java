package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f6799a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f6800b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I.C1266u f6801c = null;

    static {
            r0 = 0
            int[] r1 = new int[r0]
            I.m1.f6799a = r1
            float[] r0 = new float[r0]
            I.m1.f6800b = r0
            I.u r0 = new I.u
            r1 = 2
            int[] r2 = new int[r1]
            float[] r3 = new float[r1]
            float[] r4 = new float[r1]
            float[] r1 = new float[r1]
            float[][] r1 = new float[][]{r4, r1}
            r0.<init>(r2, r3, r1)
            I.m1.f6801c = r0
            return
    }

    public static final long a(I.n1<?> r4, long r5) {
            int r0 = r4.e()
            long r0 = (long) r0
            long r5 = r5 - r0
            int r4 = r4.g()
            long r0 = (long) r4
            r2 = 0
            int r4 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r4 >= 0) goto L12
            r5 = r2
        L12:
            int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r4 <= 0) goto L17
            return r0
        L17:
            return r5
    }
}
