package vc;

import com.apple.android.music.playback.C13449BR;
import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: vc.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC23733l {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC23733l[] $VALUES;
    public static final a Companion;
    public static final EnumC23733l Grid;
    public static final EnumC23733l ScrollingList;
    private static final float scrollListMinHeight;
    private static final float scrollListMinWidth;

    /* JADX INFO: renamed from: vc.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        EnumC23733l enumC23733l = new EnumC23733l("ScrollingList", 0);
        ScrollingList = enumC23733l;
        EnumC23733l enumC23733l2 = new EnumC23733l("Grid", 1);
        Grid = enumC23733l2;
        EnumC23733l[] enumC23733lArr = {enumC23733l, enumC23733l2};
        $VALUES = enumC23733lArr;
        $ENTRIES = C17167h0.m21477e(enumC23733lArr);
        Companion = new a();
        scrollListMinWidth = C13449BR.horizontalMargin;
        scrollListMinHeight = 144;
    }

    public EnumC23733l() {
        throw null;
    }

    public static EnumC23733l valueOf(String str) {
        return (EnumC23733l) Enum.valueOf(EnumC23733l.class, str);
    }

    public static EnumC23733l[] values() {
        return (EnumC23733l[]) $VALUES.clone();
    }
}
