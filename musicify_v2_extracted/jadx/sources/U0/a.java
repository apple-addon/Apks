package U0;

import G4.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class a {
    public static final boolean a(long j10, long j11) {
        return j10 == j11;
    }

    public static String b(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i10) == Float.intBitsToFloat(i11)) {
            return "CornerRadius.circular(" + L.f(Float.intBitsToFloat(i10)) + ')';
        }
        return "CornerRadius.elliptical(" + L.f(Float.intBitsToFloat(i10)) + ", " + L.f(Float.intBitsToFloat(i11)) + ')';
    }
}
