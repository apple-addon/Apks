package p295O1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: O1.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C4294h {

    /* JADX INFO: renamed from: a */
    public final long f14582a;

    /* JADX INFO: renamed from: a */
    public static long m6475a(float f10, float f11, int i10, long j10) {
        if ((i10 & 1) != 0) {
            f10 = m6477c(j10);
        }
        if ((i10 & 2) != 0) {
            f11 = m6476b(j10);
        }
        return (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    /* JADX INFO: renamed from: b */
    public static final float m6476b(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: c */
    public static final float m6477c(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    /* JADX INFO: renamed from: d */
    public static String m6478d(long j10) {
        if (j10 == 9205357640488583168L) {
            return "DpSize.Unspecified";
        }
        return ((Object) C4292f.m6473g(m6477c(j10))) + " x " + ((Object) C4292f.m6473g(m6476b(j10)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4294h) {
            return this.f14582a == ((C4294h) obj).f14582a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f14582a);
    }

    public final String toString() {
        return m6478d(this.f14582a);
    }
}
