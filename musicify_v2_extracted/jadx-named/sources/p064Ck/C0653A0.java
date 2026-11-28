package p064Ck;

import ai.C8537n;
import kotlin.jvm.internal.C19981l;
import p293O.EnumC4150D0;

/* JADX INFO: renamed from: Ck.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0653A0 {

    /* JADX INFO: renamed from: Ck.A0$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2197a;

        static {
            int[] iArr = new int[EnumC4150D0.values().length];
            try {
                iArr[EnumC4150D0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4150D0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2197a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final long m1249a(EnumC4150D0 orientation, int i10) {
        C19981l.m26525g(orientation, "orientation");
        int i11 = a.f2197a[orientation.ordinal()];
        if (i11 == 1) {
            return (((long) i10) & 4294967295L) | (((long) 0) << 32);
        }
        if (i11 == 2) {
            return (((long) i10) << 32) | (((long) 0) & 4294967295L);
        }
        throw new C8537n();
    }

    /* JADX INFO: renamed from: b */
    public static final float m1250b(long j10, EnumC4150D0 orientation) {
        C19981l.m26525g(orientation, "orientation");
        int i10 = a.f2197a[orientation.ordinal()];
        if (i10 == 1) {
            return Float.intBitsToFloat((int) (j10 & 4294967295L));
        }
        if (i10 == 2) {
            return Float.intBitsToFloat((int) (j10 >> 32));
        }
        throw new C8537n();
    }

    /* JADX INFO: renamed from: c */
    public static final long m1251c(long j10, long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat((int) (j10 >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat((int) (j10 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    /* JADX INFO: renamed from: d */
    public static final long m1252d(long j10, EnumC4150D0 orientation) {
        long jFloatToRawIntBits;
        int iFloatToRawIntBits;
        C19981l.m26525g(orientation, "orientation");
        int i10 = a.f2197a[orientation.ordinal()];
        if (i10 == 1) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
            float f10 = -Float.intBitsToFloat((int) (j10 & 4294967295L));
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
            iFloatToRawIntBits = Float.floatToRawIntBits(f10);
        } else {
            if (i10 != 2) {
                throw new C8537n();
            }
            float f11 = -Float.intBitsToFloat((int) (j10 >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
            jFloatToRawIntBits = Float.floatToRawIntBits(f11);
            iFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat2);
        }
        return (jFloatToRawIntBits << 32) | (((long) iFloatToRawIntBits) & 4294967295L);
    }
}
