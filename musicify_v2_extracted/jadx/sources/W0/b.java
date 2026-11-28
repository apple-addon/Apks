package W0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f24654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f24655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f24656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f24657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f24658e = 0;

    static {
        long j10 = 3;
        long j11 = j10 << 32;
        f24654a = (((long) 0) & 4294967295L) | j11;
        f24655b = (((long) 1) & 4294967295L) | j11;
        f24656c = j11 | (((long) 2) & 4294967295L);
        f24657d = (j10 & 4294967295L) | (((long) 4) << 32);
    }

    public static final boolean a(long j10, long j11) {
        return j10 == j11;
    }

    public static String b(long j10) {
        if (a(j10, f24654a)) {
            return "Rgb";
        }
        if (a(j10, f24655b)) {
            return "Xyz";
        }
        if (a(j10, f24656c)) {
            return "Lab";
        }
        return a(j10, f24657d) ? "Cmyk" : "Unknown";
    }
}
