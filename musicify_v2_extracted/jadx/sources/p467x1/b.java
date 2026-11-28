package p467x1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f82746a = (((long) 1023) << 50) ^ (-1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f82747b = (-1) ^ (((long) 33554431) << 25);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f82748c;

    static {
        long j10 = 33554431;
        f82748c = j10 | (((long) Math.min(0, 1023)) << 50) | (j10 << 25);
    }
}
