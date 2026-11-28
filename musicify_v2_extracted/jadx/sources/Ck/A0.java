package Ck;

import O.D0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A0 {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2199a;

        static {
            int[] iArr = new int[D0.values().length];
            try {
                iArr[D0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[D0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2199a = iArr;
        }
    }

    public static final long a(D0 orientation, int i10) {
        kotlin.jvm.internal.l.g(orientation, "orientation");
        int i11 = a.f2199a[orientation.ordinal()];
        if (i11 == 1) {
            return (((long) i10) & 4294967295L) | (((long) 0) << 32);
        }
        if (i11 == 2) {
            return (((long) i10) << 32) | (((long) 0) & 4294967295L);
        }
        throw new p020ai.n();
    }

    public static final float b(long j10, D0 orientation) {
        kotlin.jvm.internal.l.g(orientation, "orientation");
        int i10 = a.f2199a[orientation.ordinal()];
        if (i10 == 1) {
            return Float.intBitsToFloat((int) (j10 & 4294967295L));
        }
        if (i10 == 2) {
            return Float.intBitsToFloat((int) (j10 >> 32));
        }
        throw new p020ai.n();
    }

    public static final long c(long j10, long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat((int) (j10 >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat((int) (j10 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public static final long d(long j10, D0 orientation) {
        long jFloatToRawIntBits;
        int iFloatToRawIntBits;
        kotlin.jvm.internal.l.g(orientation, "orientation");
        int i10 = a.f2199a[orientation.ordinal()];
        if (i10 == 1) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
            float f10 = -Float.intBitsToFloat((int) (j10 & 4294967295L));
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
            iFloatToRawIntBits = Float.floatToRawIntBits(f10);
        } else {
            if (i10 != 2) {
                throw new p020ai.n();
            }
            float f11 = -Float.intBitsToFloat((int) (j10 >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
            jFloatToRawIntBits = Float.floatToRawIntBits(f11);
            iFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat2);
        }
        return (jFloatToRawIntBits << 32) | (((long) iFloatToRawIntBits) & 4294967295L);
    }
}
