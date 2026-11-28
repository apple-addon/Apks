package p473Wf;

import java.math.RoundingMode;
import ni.C20883a;
import p112F3.C1255m;
import p228Kf.C3300f;

/* JADX INFO: renamed from: Wf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7478a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f25393a = 0;

    /* JADX INFO: renamed from: Wf.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f25394a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f25394a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25394a[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25394a[RoundingMode.CEILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25394a[RoundingMode.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25394a[RoundingMode.UP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25394a[RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25394a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f25394a[RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    static {
        Math.log(2.0d);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m9895a(double d10) {
        if (C3300f.m5182i(d10)) {
            return d10 == 0.0d || 52 - Long.numberOfTrailingZeros(C3300f.m5181h(d10)) <= Math.getExponent(d10);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m9896b(double d10) {
        if (d10 > 0.0d && C3300f.m5182i(d10)) {
            long jM5181h = C3300f.m5181h(d10);
            if ((jM5181h & (jM5181h - 1)) == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static int m9897c(double d10) {
        boolean zM9896b;
        RoundingMode roundingMode = RoundingMode.CEILING;
        boolean z10 = false;
        C1255m.m2199m("x must be positive and finite", d10 > 0.0d && C3300f.m5182i(d10));
        int exponent = Math.getExponent(d10);
        if (Math.getExponent(d10) < -1022) {
            return m9897c(d10 * 4.503599627370496E15d) - 52;
        }
        switch (a.f25394a[roundingMode.ordinal()]) {
            case 1:
                C20883a.m27446c(m9896b(d10));
                if (z10) {
                    return exponent + 1;
                }
                return exponent;
            case 2:
                if (z10) {
                    return exponent + 1;
                }
                return exponent;
            case 3:
                z10 = !m9896b(d10);
                if (z10) {
                    return exponent + 1;
                }
                return exponent;
            case 4:
                z10 = exponent < 0;
                zM9896b = m9896b(d10);
                z10 &= !zM9896b;
                if (z10) {
                    return exponent + 1;
                }
                return exponent;
            case 5:
                z10 = exponent >= 0;
                zM9896b = m9896b(d10);
                z10 &= !zM9896b;
                if (z10) {
                    return exponent + 1;
                }
                return exponent;
            case 6:
            case 7:
            case 8:
                double dLongBitsToDouble = Double.longBitsToDouble((Double.doubleToRawLongBits(d10) & 4503599627370495L) | 4607182418800017408L);
                if (dLongBitsToDouble * dLongBitsToDouble > 2.0d) {
                    z10 = true;
                }
                if (z10) {
                    return exponent + 1;
                }
                return exponent;
            default:
                throw new AssertionError();
        }
    }
}
