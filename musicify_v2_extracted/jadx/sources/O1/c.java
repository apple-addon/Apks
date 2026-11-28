package O1;

import Ei.k0;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface c {
    default float A1(float f10) {
        return getDensity() * f10;
    }

    default long B(float f10) {
        float[] fArr = P1.b.f15278a;
        if (!(y1() >= 1.03f)) {
            return q.p(4294967296L, f10 / y1());
        }
        P1.a aVarA = P1.b.a(y1());
        return q.p(4294967296L, aVarA != null ? aVarA.a(f10) : f10 / y1());
    }

    default long C(long j10) {
        if (j10 != 9205357640488583168L) {
            return k0.b(r1(Float.intBitsToFloat((int) (j10 >> 32))), r1(Float.intBitsToFloat((int) (j10 & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    default float H0(long j10) {
        if (!r.a(p.b(j10), 4294967296L)) {
            i.b("Only Sp can convert to Px");
        }
        return A1(K(j10));
    }

    default float K(long j10) {
        if (!r.a(p.b(j10), 4294967296L)) {
            i.b("Only Sp can convert to Px");
        }
        float[] fArr = P1.b.f15278a;
        if (y1() < 1.03f) {
            return y1() * p.c(j10);
        }
        P1.a aVarA = P1.b.a(y1());
        if (aVarA != null) {
            return aVarA.b(p.c(j10));
        }
        return y1() * p.c(j10);
    }

    default long U(float f10) {
        return B(r1(f10));
    }

    default long U1(long j10) {
        if (j10 == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fA1 = A1(h.c(j10));
        float fA2 = A1(h.b(j10));
        return (((long) Float.floatToRawIntBits(fA1)) << 32) | (((long) Float.floatToRawIntBits(fA2)) & 4294967295L);
    }

    float getDensity();

    default float q1(int i10) {
        return i10 / getDensity();
    }

    default float r1(float f10) {
        return f10 / getDensity();
    }

    default int x0(float f10) {
        float fA1 = A1(f10);
        return Float.isInfinite(fA1) ? Log.LOG_LEVEL_OFF : Math.round(fA1);
    }

    float y1();
}
