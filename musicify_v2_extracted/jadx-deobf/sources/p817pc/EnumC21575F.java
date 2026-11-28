package p817pc;

import com.apple.android.music.playback.C13449BR;
import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: pc.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC21575F {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC21575F[] $VALUES;
    public static final a Companion;
    public static final EnumC21575F Row;
    public static final EnumC21575F RowNoText;
    public static final EnumC21575F RowSmaller;
    public static final EnumC21575F RowSmallerNoText;
    public static final EnumC21575F RowSmallest;
    public static final EnumC21575F ScrollingGrid;
    public static final EnumC21575F ScrollingGridSmaller;
    public static final EnumC21575F ScrollingList;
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

    /* JADX INFO: renamed from: pc.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        EnumC21575F enumC21575F = new EnumC21575F("Row", 0);
        Row = enumC21575F;
        EnumC21575F enumC21575F2 = new EnumC21575F("RowNoText", 1);
        RowNoText = enumC21575F2;
        EnumC21575F enumC21575F3 = new EnumC21575F("RowSmaller", 2);
        RowSmaller = enumC21575F3;
        EnumC21575F enumC21575F4 = new EnumC21575F("RowSmallerNoText", 3);
        RowSmallerNoText = enumC21575F4;
        EnumC21575F enumC21575F5 = new EnumC21575F("RowSmallest", 4);
        RowSmallest = enumC21575F5;
        EnumC21575F enumC21575F6 = new EnumC21575F("ScrollingGrid", 5);
        ScrollingGrid = enumC21575F6;
        EnumC21575F enumC21575F7 = new EnumC21575F("ScrollingGridSmaller", 6);
        ScrollingGridSmaller = enumC21575F7;
        EnumC21575F enumC21575F8 = new EnumC21575F("ScrollingList", 7);
        ScrollingList = enumC21575F8;
        EnumC21575F[] enumC21575FArr = {enumC21575F, enumC21575F2, enumC21575F3, enumC21575F4, enumC21575F5, enumC21575F6, enumC21575F7, enumC21575F8};
        $VALUES = enumC21575FArr;
        $ENTRIES = C17167h0.m21477e(enumC21575FArr);
        Companion = new a();
        minWidthRow = 656;
        float f10 = C13449BR.hasVariation;
        minHeightRow = f10;
        minHeightRowWithText = C13449BR.includedLayoutMargins;
        minWidthRowSmaller = 512;
        float f11 = C13449BR.explanation;
        minHeightRowSmaller = f11;
        minHeightRowSmallerWithText = 172;
        minWidthRowSmallest = 356;
        minHeightRowSmallest = 110;
        minWidthGrid = 126;
        minHeightGrid = f10;
        minWidthGridSmaller = 102;
        minHeightSmaller = f11;
    }

    public EnumC21575F() {
        throw null;
    }

    public static EnumC21575F valueOf(String str) {
        return (EnumC21575F) Enum.valueOf(EnumC21575F.class, str);
    }

    public static EnumC21575F[] values() {
        return (EnumC21575F[]) $VALUES.clone();
    }
}
