package p419U0;

import ni.InterfaceC20884b;
import p134G4.C1516L;

/* JADX INFO: renamed from: U0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C6541a {
    /* JADX INFO: renamed from: a */
    public static final boolean m8806a(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: b */
    public static String m8807b(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i10) == Float.intBitsToFloat(i11)) {
            return "CornerRadius.circular(" + C1516L.m2617f(Float.intBitsToFloat(i10)) + ')';
        }
        return "CornerRadius.elliptical(" + C1516L.m2617f(Float.intBitsToFloat(i10)) + ", " + C1516L.m2617f(Float.intBitsToFloat(i11)) + ')';
    }
}
