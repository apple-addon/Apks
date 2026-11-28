package p419U0;

import ni.InterfaceC20884b;
import p134G4.C1516L;

/* JADX INFO: renamed from: U0.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C6546f {

    /* JADX INFO: renamed from: a */
    public final long f22033a;

    public /* synthetic */ C6546f(long j10) {
        this.f22033a = j10;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m8832a(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: b */
    public static final float m8833b(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: c */
    public static final float m8834c(long j10) {
        return Math.min(Float.intBitsToFloat((int) ((j10 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j10 & 2147483647L)));
    }

    /* JADX INFO: renamed from: d */
    public static final float m8835d(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m8836e(long j10) {
        return (j10 == 9205357640488583168L) | (Float.intBitsToFloat((int) (j10 >> 32)) <= 0.0f) | (Float.intBitsToFloat((int) (j10 & 4294967295L)) <= 0.0f);
    }

    /* JADX INFO: renamed from: f */
    public static final long m8837f(long j10, float f10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) * f10;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) * f10;
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: g */
    public static String m8838g(long j10) {
        if (j10 == 9205357640488583168L) {
            return "Size.Unspecified";
        }
        return "Size(" + C1516L.m2617f(Float.intBitsToFloat((int) (j10 >> 32))) + ", " + C1516L.m2617f(Float.intBitsToFloat((int) (j10 & 4294967295L))) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6546f) {
            return this.f22033a == ((C6546f) obj).f22033a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f22033a);
    }

    public final String toString() {
        return m8838g(this.f22033a);
    }
}
