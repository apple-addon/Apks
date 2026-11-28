package p295O1;

import com.google.android.exoplayer2.util.Log;
import p106Ei.C1151k0;
import p316P1.C4574b;
import p316P1.InterfaceC4573a;

/* JADX INFO: renamed from: O1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4289c {
    /* JADX INFO: renamed from: A1 */
    default float mo6312A1(float f10) {
        return getDensity() * f10;
    }

    /* JADX INFO: renamed from: B */
    default long mo6313B(float f10) {
        float[] fArr = C4574b.f15467a;
        if (!(mo6325y1() >= 1.03f)) {
            return C4303q.m6517p(4294967296L, f10 / mo6325y1());
        }
        InterfaceC4573a interfaceC4573aM6882a = C4574b.m6882a(mo6325y1());
        return C4303q.m6517p(4294967296L, interfaceC4573aM6882a != null ? interfaceC4573aM6882a.mo6496a(f10) : f10 / mo6325y1());
    }

    /* JADX INFO: renamed from: C */
    default long mo6314C(long j10) {
        if (j10 != 9205357640488583168L) {
            return C1151k0.m1879b(mo6323r1(Float.intBitsToFloat((int) (j10 >> 32))), mo6323r1(Float.intBitsToFloat((int) (j10 & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    /* JADX INFO: renamed from: H0 */
    default float mo6315H0(long j10) {
        if (!C4304r.m6523a(C4302p.m6499b(j10), 4294967296L)) {
            C4295i.m6480b("Only Sp can convert to Px");
        }
        return mo6312A1(mo6316K(j10));
    }

    /* JADX INFO: renamed from: K */
    default float mo6316K(long j10) {
        if (!C4304r.m6523a(C4302p.m6499b(j10), 4294967296L)) {
            C4295i.m6480b("Only Sp can convert to Px");
        }
        float[] fArr = C4574b.f15467a;
        if (mo6325y1() < 1.03f) {
            return mo6325y1() * C4302p.m6500c(j10);
        }
        InterfaceC4573a interfaceC4573aM6882a = C4574b.m6882a(mo6325y1());
        if (interfaceC4573aM6882a != null) {
            return interfaceC4573aM6882a.mo6497b(C4302p.m6500c(j10));
        }
        return mo6325y1() * C4302p.m6500c(j10);
    }

    /* JADX INFO: renamed from: U */
    default long mo6317U(float f10) {
        return mo6313B(mo6323r1(f10));
    }

    /* JADX INFO: renamed from: U1 */
    default long mo6318U1(long j10) {
        if (j10 == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fMo6312A1 = mo6312A1(C4294h.m6477c(j10));
        float fMo6312A2 = mo6312A1(C4294h.m6476b(j10));
        return (((long) Float.floatToRawIntBits(fMo6312A1)) << 32) | (((long) Float.floatToRawIntBits(fMo6312A2)) & 4294967295L);
    }

    float getDensity();

    /* JADX INFO: renamed from: q1 */
    default float mo6322q1(int i10) {
        return i10 / getDensity();
    }

    /* JADX INFO: renamed from: r1 */
    default float mo6323r1(float f10) {
        return f10 / getDensity();
    }

    /* JADX INFO: renamed from: x0 */
    default int mo6324x0(float f10) {
        float fMo6312A1 = mo6312A1(f10);
        return Float.isInfinite(fMo6312A1) ? Log.LOG_LEVEL_OFF : Math.round(fMo6312A1);
    }

    /* JADX INFO: renamed from: y1 */
    float mo6325y1();
}
