package p458W0;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: W0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C7367b {

    /* JADX INFO: renamed from: a */
    public static final long f24976a;

    /* JADX INFO: renamed from: b */
    public static final long f24977b;

    /* JADX INFO: renamed from: c */
    public static final long f24978c;

    /* JADX INFO: renamed from: d */
    public static final long f24979d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f24980e = 0;

    static {
        long j10 = 3;
        long j11 = j10 << 32;
        f24976a = (((long) 0) & 4294967295L) | j11;
        f24977b = (((long) 1) & 4294967295L) | j11;
        f24978c = j11 | (((long) 2) & 4294967295L);
        f24979d = (j10 & 4294967295L) | (((long) 4) << 32);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m9808a(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: b */
    public static String m9809b(long j10) {
        if (m9808a(j10, f24976a)) {
            return "Rgb";
        }
        if (m9808a(j10, f24977b)) {
            return "Xyz";
        }
        if (m9808a(j10, f24978c)) {
            return "Lab";
        }
        return m9808a(j10, f24979d) ? "Cmyk" : "Unknown";
    }
}
