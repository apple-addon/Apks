package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f6799a = new int[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f6800b = new float[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1266u f6801c = new C1266u(new int[2], new float[2], new float[][]{new float[2], new float[2]});

    public static final long a(n1<?> n1Var, long j10) {
        long jE = j10 - ((long) n1Var.e());
        long jG = n1Var.g();
        if (jE < 0) {
            jE = 0;
        }
        return jE > jG ? jG : jE;
    }
}
