package p421uc;

import com.apple.android.music.playback.BR;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class H {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ H[] $VALUES;
    public static final a Companion;
    public static final H HORIZONTAL;
    public static final H VERTICAL;
    private static final float maxHeightHorizontal;
    private static final float minHeightHorizontal;
    private static final float minHeightVertical;
    private static final float minWidthHorizontal;
    private static final float minWidthVertical;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        H h3 = new H("HORIZONTAL", 0);
        HORIZONTAL = h3;
        H h10 = new H("VERTICAL", 1);
        VERTICAL = h10;
        H[] hArr = {h3, h10};
        $VALUES = hArr;
        $ENTRIES = C4609h0.e(hArr);
        Companion = new a();
        minWidthVertical = BR.isEnabled;
        minHeightVertical = 224;
        minWidthHorizontal = BR.videoAssetUrl;
        minHeightHorizontal = BR.networkBadgeVisible;
        maxHeightHorizontal = BR.sidePadding;
    }

    public H() {
        throw null;
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) $VALUES.clone();
    }
}
