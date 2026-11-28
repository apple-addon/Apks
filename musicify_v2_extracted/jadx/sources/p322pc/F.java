package p322pc;

import com.apple.android.music.playback.BR;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ F[] $VALUES;
    public static final a Companion;
    public static final F Row;
    public static final F RowNoText;
    public static final F RowSmaller;
    public static final F RowSmallerNoText;
    public static final F RowSmallest;
    public static final F ScrollingGrid;
    public static final F ScrollingGridSmaller;
    public static final F ScrollingList;
    private static final float minHeightGrid;
    private static final float minHeightRow;
    private static final float minHeightRowSmaller;
    private static final float minHeightRowSmallerWithText;
    private static final float minHeightRowSmallest;
    private static final float minHeightRowWithText;
    private static final float minHeightSmaller;
    private static final float minWidthGrid;
    private static final float minWidthGridSmaller;
    private static final float minWidthRow;
    private static final float minWidthRowSmaller;
    private static final float minWidthRowSmallest;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        F f10 = new F("Row", 0);
        Row = f10;
        F f11 = new F("RowNoText", 1);
        RowNoText = f11;
        F f12 = new F("RowSmaller", 2);
        RowSmaller = f12;
        F f13 = new F("RowSmallerNoText", 3);
        RowSmallerNoText = f13;
        F f14 = new F("RowSmallest", 4);
        RowSmallest = f14;
        F f15 = new F("ScrollingGrid", 5);
        ScrollingGrid = f15;
        F f16 = new F("ScrollingGridSmaller", 6);
        ScrollingGridSmaller = f16;
        F f17 = new F("ScrollingList", 7);
        ScrollingList = f17;
        F[] fArr = {f10, f11, f12, f13, f14, f15, f16, f17};
        $VALUES = fArr;
        $ENTRIES = C4609h0.e(fArr);
        Companion = new a();
        minWidthRow = 656;
        float f18 = BR.hasVariation;
        minHeightRow = f18;
        minHeightRowWithText = BR.includedLayoutMargins;
        minWidthRowSmaller = 512;
        float f19 = BR.explanation;
        minHeightRowSmaller = f19;
        minHeightRowSmallerWithText = 172;
        minWidthRowSmallest = 356;
        minHeightRowSmallest = 110;
        minWidthGrid = 126;
        minHeightGrid = f18;
        minWidthGridSmaller = 102;
        minHeightSmaller = f19;
    }

    public F() {
        throw null;
    }

    public static F valueOf(String str) {
        return (F) Enum.valueOf(F.class, str);
    }

    public static F[] values() {
        return (F[]) $VALUES.clone();
    }
}
