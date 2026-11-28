package p486y0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ J[] $VALUES;
    public static final J CornerExtraExtraLarge;
    public static final J CornerExtraLarge;
    public static final J CornerExtraLargeIncreased;
    public static final J CornerExtraLargeTop;
    public static final J CornerExtraSmall;
    public static final J CornerExtraSmallTop;
    public static final J CornerFull;
    public static final J CornerLarge;
    public static final J CornerLargeEnd;
    public static final J CornerLargeIncreased;
    public static final J CornerLargeStart;
    public static final J CornerLargeTop;
    public static final J CornerMedium;
    public static final J CornerNone;
    public static final J CornerSmall;

    static {
        J j10 = new J("CornerExtraExtraLarge", 0);
        CornerExtraExtraLarge = j10;
        J j11 = new J("CornerExtraLarge", 1);
        CornerExtraLarge = j11;
        J j12 = new J("CornerExtraLargeIncreased", 2);
        CornerExtraLargeIncreased = j12;
        J j13 = new J("CornerExtraLargeTop", 3);
        CornerExtraLargeTop = j13;
        J j14 = new J("CornerExtraSmall", 4);
        CornerExtraSmall = j14;
        J j15 = new J("CornerExtraSmallTop", 5);
        CornerExtraSmallTop = j15;
        J j16 = new J("CornerFull", 6);
        CornerFull = j16;
        J j17 = new J("CornerLarge", 7);
        CornerLarge = j17;
        J j18 = new J("CornerLargeEnd", 8);
        CornerLargeEnd = j18;
        J j19 = new J("CornerLargeIncreased", 9);
        CornerLargeIncreased = j19;
        J j20 = new J("CornerLargeStart", 10);
        CornerLargeStart = j20;
        J j21 = new J("CornerLargeTop", 11);
        CornerLargeTop = j21;
        J j22 = new J("CornerMedium", 12);
        CornerMedium = j22;
        J j23 = new J("CornerNone", 13);
        CornerNone = j23;
        J j24 = new J("CornerSmall", 14);
        CornerSmall = j24;
        J[] jArr = {j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24};
        $VALUES = jArr;
        $ENTRIES = C4609h0.e(jArr);
    }

    public J() {
        throw null;
    }

    public static J valueOf(String str) {
        return (J) Enum.valueOf(J.class, str);
    }

    public static J[] values() {
        return (J[]) $VALUES.clone();
    }
}
