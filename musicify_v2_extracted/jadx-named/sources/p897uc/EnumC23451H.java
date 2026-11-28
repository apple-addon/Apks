package p897uc;

import com.apple.android.music.playback.C13449BR;
import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: uc.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC23451H {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC23451H[] $VALUES;
    public static final a Companion;
    public static final EnumC23451H HORIZONTAL;
    public static final EnumC23451H VERTICAL;
    private static final float maxHeightHorizontal;
    private static final float minHeightHorizontal;
    private static final float minHeightVertical;
    private static final float minWidthHorizontal;
    private static final float minWidthVertical;

    /* JADX INFO: renamed from: uc.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        EnumC23451H enumC23451H = new EnumC23451H("HORIZONTAL", 0);
        HORIZONTAL = enumC23451H;
        EnumC23451H enumC23451H2 = new EnumC23451H("VERTICAL", 1);
        VERTICAL = enumC23451H2;
        EnumC23451H[] enumC23451HArr = {enumC23451H, enumC23451H2};
        $VALUES = enumC23451HArr;
        $ENTRIES = C17167h0.m21477e(enumC23451HArr);
        Companion = new a();
        minWidthVertical = C13449BR.isEnabled;
        minHeightVertical = 224;
        minWidthHorizontal = C13449BR.videoAssetUrl;
        minHeightHorizontal = C13449BR.networkBadgeVisible;
        maxHeightHorizontal = C13449BR.sidePadding;
    }

    public EnumC23451H() {
        throw null;
    }

    public static EnumC23451H valueOf(String str) {
        return (EnumC23451H) Enum.valueOf(EnumC23451H.class, str);
    }

    public static EnumC23451H[] values() {
        return (EnumC23451H[]) $VALUES.clone();
    }
}
