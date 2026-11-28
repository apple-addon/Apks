package p295O1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: O1.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C4302p {

    /* JADX INFO: renamed from: b */
    public static final C4304r[] f14591b = {new C4304r(0), new C4304r(4294967296L), new C4304r(8589934592L)};

    /* JADX INFO: renamed from: c */
    public static final long f14592c = C4303q.m6517p(0, Float.NaN);

    /* JADX INFO: renamed from: a */
    public final long f14593a;

    /* JADX INFO: renamed from: a */
    public static final boolean m6498a(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: b */
    public static final long m6499b(long j10) {
        return f14591b[(int) ((j10 & 1095216660480L) >>> 32)].f14595a;
    }

    /* JADX INFO: renamed from: c */
    public static final float m6500c(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m6501d(long j10) {
        return (j10 & 1095216660480L) == 4294967296L;
    }

    /* JADX INFO: renamed from: e */
    public static String m6502e(long j10) {
        long jM6499b = m6499b(j10);
        if (C4304r.m6523a(jM6499b, 0L)) {
            return "Unspecified";
        }
        if (C4304r.m6523a(jM6499b, 4294967296L)) {
            return m6500c(j10) + ".sp";
        }
        if (!C4304r.m6523a(jM6499b, 8589934592L)) {
            return "Invalid";
        }
        return m6500c(j10) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4302p) {
            return this.f14593a == ((C4302p) obj).f14593a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f14593a);
    }

    public final String toString() {
        return m6502e(this.f14593a);
    }
}
